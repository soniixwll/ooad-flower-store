package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator. Keeps the wrapped item; subclasses add their own
 * price and description (see the diagram in the README).
 */
public abstract class ItemDecorator implements Item {
    protected final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Decorated item cannot be null");
        }
        this.item = item;
    }
}
