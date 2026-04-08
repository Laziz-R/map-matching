package uz.netex.uzgps.mapmatching.dto;

import java.util.ArrayList;
import java.util.List;

public class KMLExtraDataEventList {
    private List<KMLExtraDataEvent> kmlExtraDataEventList;

    public KMLExtraDataEventList() {
        kmlExtraDataEventList = new ArrayList<>();
    }

    public List<KMLExtraDataEvent> getKmlExtraDataEventList() {
        return kmlExtraDataEventList;
    }

    public void setKmlExtraDataEventList(List<KMLExtraDataEvent> kmlExtraDataEventList) {
        this.kmlExtraDataEventList = kmlExtraDataEventList;
    }

    public boolean add(KMLExtraDataEvent kmlExtraDataEvent) {
        return kmlExtraDataEventList.add(kmlExtraDataEvent);
    }

    public int size() {
        return kmlExtraDataEventList.size();
    }

    public KMLExtraDataEvent get(int index) {
        return kmlExtraDataEventList.get(index);
    }
}
