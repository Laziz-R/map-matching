package uz.netex.uzgps.mapmatching.controller;

import org.springframework.web.bind.annotation.*;
import uz.netex.uzgps.mapmatching.dto.KMLObjectTrack;
import uz.netex.uzgps.mapmatching.service.MapMatchingService;

import java.util.List;

@RestController
public class MapMatchingController {

    private final MapMatchingService mapMatchingService;

    public MapMatchingController(MapMatchingService mapMatchingService) {
        this.mapMatchingService = mapMatchingService;
    }

    @PostMapping("/snap")
    public List<double[]> snap(@RequestBody List<double[]> points) {
        return mapMatchingService.match(points);
    }

    @PostMapping("/snap-kml")
    public KMLObjectTrack snapKmlData(@RequestBody KMLObjectTrack kmlData) {
        return mapMatchingService.match(kmlData);
    }

}