package uz.netex.uzgps.mapmatching.service;

import uz.netex.uzgps.mapmatching.dto.KMLObjectTrack;

import java.util.List;

public interface MapMatchingService {

    List<double[]> match(List<double[]> points);

    List<double[]> match(List<double[]> points, List<Double> headings);

    KMLObjectTrack match(KMLObjectTrack kmlData);

}
