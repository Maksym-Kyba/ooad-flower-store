package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.List;

public class FlowerBucket implements Item {
    private final List<FlowerPack> packs = new ArrayList<>();
    public void add(FlowerPack pack) { packs.add(pack); }
    public List<FlowerPack> getPacks() { return List.copyOf(packs); }
    @Override
    public double getPrice() { return packs.stream().mapToDouble(FlowerPack::getPrice).sum(); }
    @Override
    public String getDescription() { return "Flower bucket"; }
}
