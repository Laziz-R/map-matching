package uz.netex.uzgps.mapmatching.configuration;

import com.graphhopper.GraphHopper;
import com.graphhopper.config.LMProfile;
import com.graphhopper.config.Profile;
import com.graphhopper.matching.MapMatching;
import com.graphhopper.util.GHUtility;
import com.graphhopper.util.PMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;

@Configuration
public class GraphHopperConfig {

    @Bean
    public GraphHopper graphHopper(GraphHopperProperties props) {
        GraphHopper hopper = new GraphHopper();

        hopper.setOSMFile(props.getDir() + "/map.osm.pbf");
        hopper.setGraphHopperLocation(props.getDir() + "/graphhopper");

        // Stable encoded values that don't cause crashes
        hopper.setEncodedValuesString("car_access,car_average_speed,road_access");
        hopper.getLMPreparationHandler().setLMProfiles(new LMProfile("car"));

        Profile carProfile = new Profile("car")
                .setCustomModel(GHUtility.loadCustomModelFromJar("car.json"));

        hopper.setProfiles(carProfile);

        hopper.importOrLoad();
        return hopper;
        }
    @Bean
    public MapMatching mapMatching(GraphHopper graphHopper, GraphHopperProperties props) {
        PMap hints = new PMap()
                .putObject("profile", props.getProfile())
                .putObject("max_visited_nodes", props.getMaxVisitedNodes());

        MapMatching mapMatching = MapMatching.fromGraphHopper(graphHopper, hints);
        mapMatching.setMeasurementErrorSigma(props.getMeasurementErrorSigma());
        mapMatching.setTransitionProbabilityBeta(props.getTransitionProbabilityBeta());
        
        return mapMatching;
    }

}