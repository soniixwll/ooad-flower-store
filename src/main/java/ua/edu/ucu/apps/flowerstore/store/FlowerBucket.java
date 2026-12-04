package ua.edu.ucu.apps.flowerstore.store;

import java.util.List;
import java.util.ArrayList;

/**
 * A bucket of packs. How should getPrice() get the price of each pack
 * without breaking the Law of Demeter?
 */
public class FlowerBucket implements Item {
    private final List<FlowerPack> packs = new ArrayList<>();

    public void add(FlowerPack pack) {
        if (pack == null) {
            throw new IllegalArgumentException("Pack cannot be null");
        }
        packs.add(pack);
    }

    public List<FlowerPack> getPacks() {
        return List.copyOf(packs);
    }

    @Override
    public double getPrice() {
        return packs.stream().mapToDouble(FlowerPack::getPrice).sum();
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
