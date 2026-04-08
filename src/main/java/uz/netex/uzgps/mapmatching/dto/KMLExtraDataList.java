package uz.netex.uzgps.mapmatching.dto;

import java.util.ArrayList;
import java.util.List;

public class KMLExtraDataList {
    private List<KMLExtraData> kmlExtraDataList;

    public KMLExtraDataList() {
        kmlExtraDataList = new ArrayList<>();
    }

    public List<KMLExtraData> getKmlExtraDataList() {
        return kmlExtraDataList;
    }

    public void setKmlExtraDataList(List<KMLExtraData> kmlExtraDataList) {
        this.kmlExtraDataList = kmlExtraDataList;
    }

    public boolean add(KMLExtraData kmlExtraData) {
        return kmlExtraDataList.add(kmlExtraData);
    }

    public int size() {
        return kmlExtraDataList.size();
    }

    public KMLExtraData get(int index) {
        return kmlExtraDataList.get(index);
    }
}
