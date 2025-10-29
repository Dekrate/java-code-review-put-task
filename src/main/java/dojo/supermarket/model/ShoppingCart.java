package dojo.supermarket.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a shopping cart with products.
 */
public final class ShoppingCart {

    /**
     * The list of items in the cart.
     */
    private final List<ProductQuantity> items = new ArrayList<>();
    /**
     * A map of products and their quantities.
     */
    private final Map<Product, Double> productQuantities = new HashMap<>();

    /**
     * Returns the list of items in the cart.
     *
     * @return the list of items
     */
    List<ProductQuantity> getItems() {
        return Collections.unmodifiableList(this.items);
    }

    /**
     * Adds a product to the cart with a quantity of 1.
     *
     * @param product the product to add
     */
    void addItem(final Product product) {
        this.addItemQuantity(product, 1.0);
    }

    /**
     * Returns a map of products and their quantities.
     *
     * @return a map of products and their quantities
     */
    Map<Product, Double> productQuantities() {
        return Collections.unmodifiableMap(this.productQuantities);
    }

    /**
     * Adds a product to the cart with a specific quantity.
     *
     * @param product  the product to add
     * @param quantity the quantity of the product
     */
    public void addItemQuantity(final Product product, final double quantity) {
        this.items.add(new ProductQuantity(product, quantity));
        this.productQuantities.merge(product, quantity, Double::sum);
    }
}
