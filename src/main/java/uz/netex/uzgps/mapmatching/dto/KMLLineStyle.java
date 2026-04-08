package uz.netex.uzgps.mapmatching.dto;

public class KMLLineStyle {
    private String color;
    private Integer width;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        String r = color.substring(1, 3);
        String g = color.substring(3, 5);
        String b = color.substring(5, 7);
        this.color = "ff" + b + g + r;
    }

    public Integer getWidth() {
        return width;
    }

    public void setWidth(Integer width) {
        this.width = width;
    }
}
