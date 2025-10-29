package dojo.supermarket.model;

/**
 * Represents a product and its quantity.
 */
public final class ProductQuantity {

    /**
     * The product.
     */
    private final Product product;
    /**
     * The quantity of the product.
     */
    private final double quantity;

    /**
     * Creates a new ProductQuantity.
     *
     * @param theProduct the product
     * @param theQuantity the quantity of the product
     */
    public ProductQuantity(final Product theProduct, final double theQuantity) {
        this.product = theProduct;
        this.quantity = theQuantity;
    }

    /**
     * Returns the product.
     *
     * @return the product
     */
    public Product getProduct() {
        return this.product;
    }

    /**
     * Returns the quantity of the product.
     *
     * @return the quantity
     */
    public double getQuantity() {
        return this.quantity;
    }
}
