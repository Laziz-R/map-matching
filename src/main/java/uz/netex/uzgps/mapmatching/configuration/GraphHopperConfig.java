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
    public GraphHopper graphHopper() {
        GraphHopper hopper = new GraphHopper();

        String dataDir = new File("data/").getAbsolutePath();
        hopper.setOSMFile(dataDir + "/map.osm.pbf");
        hopper.setGraphHopperLocation(dataDir + "/graphhopper");

        hopper.setEncodedValuesString("car_access,car_average_speed");
        hopper.getLMPreparationHandler().setLMProfiles(new LMProfile("car"));
        hopper.setProfiles(
                new Profile("car")
                        .setCustomModel(GHUtility.loadCustomModelFromJar("car.json"))
        );

        hopper.importOrLoad();
        return hopper;
    }

    @Bean
    public MapMatching mapMatching(GraphHopper graphHopper, GraphHopperProperties props) {
        PMap hints = new PMap()
                .putObject("profile", props.getProfile())
                .putObject("gps_accuracy", props.getGpsAccuracy())
                .putObject("transition_probability_beta", props.getTransitionProbabilityBeta())
                .putObject("measurement_error_sigma", props.getMeasurementErrorSigma())
                .putObject("max_visited_nodes", props.getMaxVisitedNodes())
                .putObject("heading_penalty", props.getHeadingPenalty());

        return MapMatching.fromGraphHopper(graphHopper, hints);
    }

}