package uz.netex.uzgps.mapmatching.dto;

public class KMLExtraDataEvent {
    private int eType;
    private Long eObjectId;
    private String eObjectName;

    private Long eFromDate;
    private Long eToDate;

    private String eFromDateFullFmt;
    private String eFromDateShortFmt;

    private String eToDateFullFmt;
    private String eToDateShortFmt;

    private Double eLat;
    private Double eLon;
    private Long eTpRegDate;
//    private Long timestamp;

    private Integer eFromPoint;
    private Integer eToPoint;
    private Integer eKmlPointCount;
    private String eKmlDistance;

    private Long eDurationSec;

    private Double eTripDistDouble;

    private String eTripDist;

    private Double distance;

    public KMLExtraDataEvent() {
    }

    public int geteType() {
        return eType;
    }

    public void seteType(int eType) {
        this.eType = eType;
    }

    public Long geteObjectId() {
        return eObjectId;
    }

    public void seteObjectId(Long eObjectId) {
        this.eObjectId = eObjectId;
    }

    public String geteObjectName() {
        return eObjectName;
    }

    public void seteObjectName(String eObjectName) {
        this.eObjectName = eObjectName;
    }

    public Long geteFromDate() {
        return eFromDate;
    }

    public void seteFromDate(Long eFromDate) {
        this.eFromDate = eFromDate;
    }

    public Long geteToDate() {
        return eToDate;
    }

    public void seteToDate(Long eToDate) {
        this.eToDate = eToDate;
    }

    public String geteFromDateFullFmt() {
        return eFromDateFullFmt;
    }

    public void seteFromDateFullFmt(String eFromDateFullFmt) {
        this.eFromDateFullFmt = eFromDateFullFmt;
    }

    public String geteFromDateShortFmt() {
        return eFromDateShortFmt;
    }

    public void seteFromDateShortFmt(String eFromDateShortFmt) {
        this.eFromDateShortFmt = eFromDateShortFmt;
    }

    public String geteToDateFullFmt() {
        return eToDateFullFmt;
    }

    public void seteToDateFullFmt(String eToDateFullFmt) {
        this.eToDateFullFmt = eToDateFullFmt;
    }

    public String geteToDateShortFmt() {
        return eToDateShortFmt;
    }

    public void seteToDateShortFmt(String eToDateShortFmt) {
        this.eToDateShortFmt = eToDateShortFmt;
    }

    public Double geteLat() {
        return eLat;
    }

    public void seteLat(Double eLat) {
        this.eLat = eLat;
    }

    public Double geteLon() {
        return eLon;
    }

    public void seteLon(Double eLon) {
        this.eLon = eLon;
    }

    public Long geteTpRegDate() {
        return eTpRegDate;
    }

    public void seteTpRegDate(Long eTpRegDate) {
        this.eTpRegDate = eTpRegDate;
    }

    public Integer geteFromPoint() {
        return eFromPoint;
    }

    public void seteFromPoint(Integer eFromPoint) {
        this.eFromPoint = eFromPoint;
    }

    public Integer geteToPoint() {
        return eToPoint;
    }

    public void seteToPoint(Integer eToPoint) {
        this.eToPoint = eToPoint;
    }

    public Integer geteKmlPointCount() {
        return eKmlPointCount;
    }

    public void seteKmlPointCount(Integer eKmlPointCount) {
        this.eKmlPointCount = eKmlPointCount;
    }

    public String geteKmlDistance() {
        return eKmlDistance;
    }

    public void seteKmlDistance(String eKmlDistance) {
        this.eKmlDistance = eKmlDistance;
    }

    public Long geteDurationSec() {
        return eDurationSec;
    }

    public void seteDurationSec(Long eDurationSec) {
        this.eDurationSec = eDurationSec;
    }

    public Double geteTripDistDouble() {
        return eTripDistDouble;
    }

    public void seteTripDistDouble(Double eTripDistDouble) {
        this.eTripDistDouble = eTripDistDouble;
    }

    public String geteTripDist() {
        return eTripDist;
    }

    public void seteTripDist(String eTripDist) {
        this.eTripDist = eTripDist;
    }

    public Double getDistance() {
        return distance;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }
}
