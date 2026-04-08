package uz.netex.uzgps.mapmatching.dto;

import java.util.List;

public class KMLObjectTrack {

    private KMLExtraDataList kmlExtraDataList;
    private List<KMLStyle> kmlStyleList;
    private KMLFolder kmlFolder;
    private List<KMLExtraDataEvent> kmlExtraDataEvents;

    public KMLObjectTrack() {
    }

    public KMLExtraDataList getKmlExtraDataList() {
        return kmlExtraDataList;
    }

    public void setKmlExtraDataList(KMLExtraDataList kmlExtraDataList) {
        this.kmlExtraDataList = kmlExtraDataList;
    }

    public List<KMLStyle> getKmlStyleList() {
        return kmlStyleList;
    }

    public void setKmlStyleList(List<KMLStyle> kmlStyleList) {
        this.kmlStyleList = kmlStyleList;
    }

    public KMLFolder getKmlFolder() {
        return kmlFolder;
    }

    public void setKmlFolder(KMLFolder kmlFolder) {
        this.kmlFolder = kmlFolder;
    }

    public List<KMLExtraDataEvent> getKmlExtraDataEvents() {
        return kmlExtraDataEvents;
    }

    public void setKmlExtraDataEvents(List<KMLExtraDataEvent> kmlExtraDataEvents) {
        this.kmlExtraDataEvents = kmlExtraDataEvents;
    }
}
