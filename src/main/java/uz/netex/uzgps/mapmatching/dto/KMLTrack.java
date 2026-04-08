package uz.netex.uzgps.mapmatching.dto;

import java.util.ArrayList;
import java.util.List;

public class KMLTrack {

    private List<String> kmlCoordList;
    private List<Short> kmlAngelsList;
    private List<Integer> kmlSpeedList;

    public KMLTrack() {
        kmlCoordList = new ArrayList<>();
        kmlAngelsList = new ArrayList<>();
        kmlSpeedList = new ArrayList<>();
    }

    public List<String> getKmlCoordList() {
        return kmlCoordList;
    }

    public void setKmlCoordList(List<String> kmlCoordList) {
        this.kmlCoordList = kmlCoordList;
    }

    public List<Short> getKmlAngelsList() {
        return kmlAngelsList;
    }

    public void setKmlAngelsList(List<Short> kmlAngelsList) {
        this.kmlAngelsList = kmlAngelsList;
    }

    public List<Integer> getKmlSpeedList() {
        return kmlSpeedList;
    }

    public void setKmlSpeedList(List<Integer> kmlSpeedList) {
        this.kmlSpeedList = kmlSpeedList;
    }

}
