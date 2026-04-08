package uz.learn.mapmatching;

import com.graphhopper.matching.MapMatching;
import com.graphhopper.util.GPXEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class MapMatchingController {

    private final MapMatching mapMatching;

    public MapMatchingController(MapMatching mapMatching) {
        this.mapMatching = mapMatching;
    }

    @PostMapping("/snap")
    public List<double[]> snapPoints(@RequestBody List<double[]> points) {
        List<GPXEntry> gpxEntries = points.stream()
                .map(p -> new GPXEntry(p[0], p[1], 0))
                .collect(Collectors.toList());

        var matchResult = mapMatching.doWork(gpxEntries);

        List<double[]> fullPath = new ArrayList<>();

        // Iterate through each matched road segment (EdgeMatch)
        for (var edgeMatch : matchResult.getEdgeMatches()) {
            // fetchWayGeometry(3) gets the full shape of the road including all curves
            var geometry = edgeMatch.getEdgeState().fetchWayGeometry(3);

            for (int i = 0; i < geometry.size(); i++) {
                // Avoid adding the exact same point twice if it's the end of one edge
                // and the start of the next
                if (fullPath.isEmpty() ||
                        fullPath.get(fullPath.size() - 1)[0] != geometry.getLat(i)) {
                    fullPath.add(new double[]{geometry.getLat(i), geometry.getLon(i)});
                }
            }
        }

        return fullPath;
    }

}
