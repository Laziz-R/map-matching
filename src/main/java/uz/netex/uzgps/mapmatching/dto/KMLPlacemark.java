package uz.netex.uzgps.mapmatching.dto;

public class KMLPlacemark {
    private String name;
    private String styleUrl;
    private KMLTrack kmlTrack;

    public KMLPlacemark() {
        styleUrl = "";
        kmlTrack = new KMLTrack();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStyleUrl() {
        return styleUrl;
    }

    public void setStyleUrl(String styleUrl) {
        this.styleUrl = "#" + styleUrl;
    }

    public KMLTrack getKmlTrack() {
        return kmlTrack;
    }

    public void setKmlTrack(KMLTrack kmlTrack) {
        this.kmlTrack = kmlTrack;
    }
}
