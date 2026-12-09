package ua.edu.ucu.apps.flowerstore.store;

import ua.edu.ucu.apps.flowerstore.flower.Flower;
import ua.edu.ucu.apps.flowerstore.flower.FlowerColor;
import ua.edu.ucu.apps.flowerstore.flower.FlowerType;

public record FlowerSpec(FlowerType type, FlowerColor color, Double maxPrice) {
    public boolean matches(Flower flower) {
        return (type == null || type == flower.getFlowerType())
                && (color == null || color.toString().equals(flower.getColor()))
                && (maxPrice == null || flower.getPrice() <= maxPrice);
    }
}
