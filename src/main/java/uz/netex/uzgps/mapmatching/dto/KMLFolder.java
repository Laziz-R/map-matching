package uz.netex.uzgps.mapmatching.dto;

import java.util.ArrayList;
import java.util.List;

public class KMLFolder {
    private List<KMLPlacemark> kmlPlacemarkList;

    public KMLFolder() {
        kmlPlacemarkList = new ArrayList<>();
    }

    public List<KMLPlacemark> getKmlPlacemarkList() {
        return kmlPlacemarkList;
    }

    public void setKmlPlacemarkList(List<KMLPlacemark> kmlPlacemarkList) {
        this.kmlPlacemarkList = kmlPlacemarkList;
    }

    public boolean add(KMLPlacemark kmlPlacemark) {
        return kmlPlacemarkList.add(kmlPlacemark);
    }
}
