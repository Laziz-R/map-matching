package uz.netex.uzgps.mapmatching.service.impl;

import com.graphhopper.matching.MapMatching;
import com.graphhopper.matching.Observation;
import com.graphhopper.util.FetchMode;
import com.graphhopper.util.shapes.GHPoint;
import org.springframework.stereotype.Service;
import uz.netex.uzgps.mapmatching.dto.KMLFolder;
import uz.netex.uzgps.mapmatching.dto.KMLObjectTrack;
import uz.netex.uzgps.mapmatching.dto.KMLPlacemark;
import uz.netex.uzgps.mapmatching.dto.KMLTrack;
import uz.netex.uzgps.mapmatching.service.MapMatchingService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GraphHopperService implements MapMatchingService {

    private final MapMatching mapMatching;

    public GraphHopperService(MapMatching mapMatching) {
        this.mapMatching = mapMatching;
    }

    @Override
    public List<double[]> match(List<double[]> points) {
        return match(points, null);
    }

    @Override
    public List<double[]> match(List<double[]> points, List<Double> headings) {
        if (points == null || points.isEmpty()) return new ArrayList<>();

        List<Observation> observations = new ArrayList<>();
        
        // Minimal filtering: only remove exact coordinate duplicates
        double[] lastP = null;
        for (double[] p : points) {
            if (lastP == null || lastP[0] != p[0] || lastP[1] != p[1]) {
                observations.add(new Observation(new GHPoint(p[0], p[1])));
                lastP = p;
            }
        }

        if (observations.size() < 2) return points;

        try {
            var matchResult = mapMatching.match(observations);
            
            // Using matchResult.getMergedPath() often provides a cleaner, pre-processed line
            var pointsList = matchResult.getMergedPath().calcPoints();
            List<double[]> matchedPoints = new ArrayList<>();
            
            for (int i = 0; i < pointsList.size(); i++) {
                matchedPoints.add(new double[]{pointsList.getLat(i), pointsList.getLon(i)});
            }

            return applySophisticatedSmoothing(matchedPoints);
        } catch (Exception e) {
            return points;
        }
    }

    private List<double[]> applySophisticatedSmoothing(List<double[]> points) {
        if (points == null || points.size() < 5) return points;
        
        List<double[]> smoothed = new ArrayList<>();
        smoothed.add(points.get(0));
        smoothed.add(points.get(1));

        for (int i = 2; i < points.size() - 2; i++) {
            double[] p1 = points.get(i - 2);
            double[] p2 = points.get(i - 1);
            double[] p3 = points.get(i);
            double[] p4 = points.get(i + 1);
            double[] p5 = points.get(i + 2);

            // 5-point weighted average (0.1, 0.2, 0.4, 0.2, 0.1) for professional smoothness
            double lat = p1[0] * 0.1 + p2[0] * 0.2 + p3[0] * 0.4 + p4[0] * 0.2 + p5[0] * 0.1;
            double lon = p1[1] * 0.1 + p2[1] * 0.2 + p3[1] * 0.4 + p4[1] * 0.2 + p5[1] * 0.1;
            smoothed.add(new double[]{lat, lon});
        }

        smoothed.add(points.get(points.size() - 2));
        smoothed.add(points.get(points.size() - 1));
        return smoothed;
    }

    @Override
    public KMLObjectTrack match(KMLObjectTrack kmlData) {
        List<KMLPlacemark> placemarkList = Optional.ofNullable(kmlData)
                .map(KMLObjectTrack::getKmlFolder)
                .map(KMLFolder::getKmlPlacemarkList)
                .orElse(null);

        if (placemarkList != null) {
            for (KMLPlacemark placemark : placemarkList) {
                List<String> coordList = Optional.ofNullable(placemark)
                        .map(KMLPlacemark::getKmlTrack)
                        .map(KMLTrack::getKmlCoordList)
                        .orElse(null);

                if (coordList != null) {
                    List<double[]> pointList = coordList.stream()
                            .map(coords -> {
                                String[] pair = coords.split(" ");
                                return new double[]{Double.parseDouble(pair[1]), Double.parseDouble(pair[0])};
                            })
                            .toList();

                    List<Double> angles = Optional.ofNullable(placemark.getKmlTrack())
                            .map(KMLTrack::getKmlAngelsList)
                            .map(list -> list.stream().map(Short::doubleValue).toList())
                            .orElse(null);

                    List<double[]> matchedPointList = match(pointList, angles);
                    if (matchedPointList != null) {
                        coordList = matchedPointList.stream()
                                 .map(p -> p[1] + " " + p[0])
                                 .toList();

                        placemark.getKmlTrack().setKmlCoordList(coordList);
                    }

                }
            }
        }

        return kmlData;
    }

    private List<double[]> smooth(List<double[]> points) {
        if (points == null || points.size() < 3) return points;
        List<double[]> result = new ArrayList<>();
        result.add(points.get(0));

        for (int i = 1; i < points.size() - 1; i++) {
            double lat = (points.get(i - 1)[0] + points.get(i)[0] + points.get(i + 1)[0]) / 3;
            double lon = (points.get(i - 1)[1] + points.get(i)[1] + points.get(i + 1)[1]) / 3;

            result.add(new double[]{lat, lon});
        }
        result.add(points.get(points.size() - 1));

        return result;
    }

    private double distance(double[] p1, double[] p2) {
        double R = 6371000; // Earth radius (meters)

        double lat1 = Math.toRadians(p1[0]);
        double lat2 = Math.toRadians(p2[0]);
        double dLat = lat2 - lat1;
        double dLon = Math.toRadians(p2[1] - p1[1]);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(lat1) * Math.cos(lat2) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);

        return 2 * R * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }

}
