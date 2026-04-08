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
        List<Observation> observations = points.stream()
                .map(p -> new Observation(new GHPoint(p[0], p[1])))
                .collect(Collectors.toList());

        var matchResult = mapMatching.match(observations);

        List<double[]> fullPath = new ArrayList<>();

        for (var edgeMatch : matchResult.getEdgeMatches()) {
            var geometry = edgeMatch.getEdgeState().fetchWayGeometry(FetchMode.ALL);

            for (int i = 0; i < geometry.size(); i++) {
                if (fullPath.isEmpty() ||
                        fullPath.get(fullPath.size() - 1)[0] != geometry.getLat(i)) {
                    fullPath.add(new double[]{geometry.getLat(i), geometry.getLon(i)});
                }
            }
        }

        return fullPath;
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

                    List<double[]> matchedPointList = match(pointList);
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

}
