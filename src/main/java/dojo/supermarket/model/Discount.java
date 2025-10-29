package dojo.supermarket.model;

/**
 * Represents a discount that can be applied to a product in a receipt.
 */
public final class Discount {

    /**
     * The description of the discount.
     */
    private final String description;
    /**
     * The amount of the discount.
     */
    private final double discountAmount;
    /**
     * The product the discount is applied to.
     */
    private final Product product;

    /**
     * Creates a new Discount.
     *
     * @param theProduct        the product the discount is applied to
     * @param theDescription    a description of the discount
     * @param theDiscountAmount the amount of the discount
     */
    public Discount(
            final Product theProduct,
            final String theDescription,
            final double theDiscountAmount) {
        this.product = theProduct;
        this.description = theDescription;
        this.discountAmount = Math.abs(theDiscountAmount);
    }

    /**
     * Returns the description of the discount.
     *
     * @return the description of the discount
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Returns the amount of the discount.
     *
     * @return the amount of the discount
     */
    public double getDiscountAmount() {
        return this.discountAmount;
    }

    /**
     * Returns the product the discount is applied to.
     *
     * @return the product the discount is applied to
     */
    public Product getProduct() {
        return this.product;
    }
}
