package uz.netex.uzgps.mapmatching.dto;

public class KMLStyle {

    private String id;
    private KMLLineStyle kmlLineStyle;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public KMLLineStyle getKmlLineStyle() {
        return kmlLineStyle;
    }

    public void setKmlLineStyle(KMLLineStyle kmlLineStyle) {
        this.kmlLineStyle = kmlLineStyle;
    }
}
