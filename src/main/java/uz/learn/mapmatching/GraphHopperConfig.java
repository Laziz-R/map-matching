package uz.learn.mapmatching;

import com.graphhopper.GraphHopper;
import com.graphhopper.matching.MapMatching;
import com.graphhopper.reader.osm.GraphHopperOSM;
import com.graphhopper.routing.AlgorithmOptions;
import com.graphhopper.routing.util.CarFlagEncoder;
import com.graphhopper.routing.util.EncodingManager;
import com.graphhopper.routing.weighting.FastestWeighting;
import com.graphhopper.routing.weighting.Weighting;
import com.graphhopper.util.Parameters;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GraphHopperConfig {

    @Bean
    public MapMatching mapMatching() {
        CarFlagEncoder carFlagEncoder = new CarFlagEncoder();

        GraphHopper hopper = new GraphHopperOSM();
        hopper.setDataReaderFile("data/map.osm.pbf");
        hopper.setGraphHopperLocation("data/mapmatching");
        hopper.setEncodingManager(new EncodingManager(carFlagEncoder));
        hopper.getCHFactoryDecorator().setEnabled(false);
        hopper.importOrLoad();

        String algorithm = Parameters.Algorithms.DIJKSTRA_BI;
        Weighting weighting = new FastestWeighting(carFlagEncoder);
        AlgorithmOptions algoOptions = new AlgorithmOptions(algorithm, weighting);
        return new MapMatching(hopper, algoOptions);
    }

}