package uz.netex.uzgps.mapmatching.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "map-matching.graph-hopper")
public class GraphHopperProperties {

    private String dir = "data";
    private String profile = "car";
    private double gpsAccuracy = 25;
    private double transitionProbabilityBeta = 6.0;
    private double measurementErrorSigma = 10;
    private int maxVisitedNodes = 1000;
    private int headingPenalty = 120;

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public double getGpsAccuracy() {
        return gpsAccuracy;
    }

    public void setGpsAccuracy(double gpsAccuracy) {
        this.gpsAccuracy = gpsAccuracy;
    }

    public double getTransitionProbabilityBeta() {
        return transitionProbabilityBeta;
    }

    public void setTransitionProbabilityBeta(double transitionProbabilityBeta) {
        this.transitionProbabilityBeta = transitionProbabilityBeta;
    }

    public double getMeasurementErrorSigma() {
        return measurementErrorSigma;
    }

    public void setMeasurementErrorSigma(double measurementErrorSigma) {
        this.measurementErrorSigma = measurementErrorSigma;
    }

    public int getMaxVisitedNodes() {
        return maxVisitedNodes;
    }

    public void setMaxVisitedNodes(int maxVisitedNodes) {
        this.maxVisitedNodes = maxVisitedNodes;
    }

    public int getHeadingPenalty() {
        return headingPenalty;
    }

    public void setHeadingPenalty(int headingPenalty) {
        this.headingPenalty = headingPenalty;
    }
}