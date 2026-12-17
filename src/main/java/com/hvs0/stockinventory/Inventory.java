package com.hvs0.stockinventory;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tracks the quantity of each product and reports products that need reordering.
 */
public class Inventory {

    /** One product with its current stock and reorder threshold. */
    public static final class Item {
        private final String name;
        private final int reorderLevel;
        private int quantity;

        Item(String name, int quantity, int reorderLevel) {
            this.name = name;
            this.quantity = quantity;
            this.reorderLevel = reorderLevel;
        }

        public String getName() {
            return name;
        }

        public int getQuantity() {
            return quantity;
        }

        public int getReorderLevel() {
            return reorderLevel;
        }

        /** True when the quantity is at or below the reorder level. */
        public boolean needsReorder() {
            return quantity <= reorderLevel;
        }
    }

    private final Map<String, Item> items = new LinkedHashMap<>();

    /**
     * Adds a new product, or raises the quantity of an existing one.
     *
     * @param name         product name, used as the key
     * @param quantity     units to add (must be positive)
     * @param reorderLevel threshold used when the product is first added
     */
    public void addStock(String name, int quantity, int reorderLevel) {
        requirePositive(quantity);
        Item item = items.get(name);
        if (item == null) {
            items.put(name, new Item(name, quantity, reorderLevel));
        } else {
            item.quantity += quantity;
        }
    }

    /**
     * Removes units of a product.
     *
     * @throws IllegalArgumentException if the product is unknown or stock is too low
     */
    public void removeStock(String name, int quantity) {
        requirePositive(quantity);
        Item item = find(name);
        if (quantity > item.quantity) {
            throw new IllegalArgumentException("Only " + item.quantity + " " + name + " in stock");
        }
        item.quantity -= quantity;
    }

    /** Returns the item with the given name. */
    public Item find(String name) {
        Item item = items.get(name);
        if (item == null) {
            throw new IllegalArgumentException("Unknown product: " + name);
        }
        return item;
    }

    /** Returns all items in the order they were first added. */
    public Iterable<Item> all() {
        return items.values();
    }

    private static void requirePositive(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }
}
