package ua.edu.ucu.apps.flowerstore.flower;

public class Flower {
    private double sepalLength;
    private FlowerColor color = FlowerColor.RED;
    private double price;
    private final FlowerType flowerType;

    public Flower() { this(FlowerType.ROSE); }
    public Flower(FlowerType flowerType) { this.flowerType = flowerType; }
    public Flower(Flower other) {
        this.flowerType = other.flowerType;
        this.sepalLength = other.sepalLength;
        this.color = other.color;
        this.price = other.price;
    }
    public double getSepalLength() { return sepalLength; }
    public void setSepalLength(double sepalLength) {
        if (sepalLength < 0) throw new IllegalArgumentException("Negative length");
        this.sepalLength = sepalLength;
    }
    public String getColor() { return color.toString(); }
    public void setColor(FlowerColor color) {
        if (color == null) throw new IllegalArgumentException("Color is required");
        this.color = color;
    }
    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Negative price");
        this.price = price;
    }
    public FlowerType getFlowerType() { return flowerType; }
}
