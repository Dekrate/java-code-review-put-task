package dojo.supermarket.model;

/**
 * Represents a special offer for a product.
 */
public final class Offer {

    /**
     * The type of the offer.
     */
    private final SpecialOfferType offerType;
    /**
     * The product the offer is for.
     */
    private final Product product;
    /**
     * The argument for the offer (e.g., percentage or amount).
     */
    private final double argument;

    /**
     * Creates a new Offer.
     *
     * @param theOfferType the type of the offer
     * @param theProduct   the product the offer is for
     * @param theArgument  the argument for the offer
     */
    public Offer(
            final SpecialOfferType theOfferType,
            final Product theProduct,
            final double theArgument) {
        this.offerType = theOfferType;
        this.product = theProduct;
        this.argument = theArgument;
    }

    /**
     * Returns the type of the offer.
     *
     * @return the type of the offer
     */
    public SpecialOfferType getOfferType() {
        return this.offerType;
    }

    /**
     * Returns the product the offer is for.
     *
     * @return the product the offer is for
     */
    public Product getProduct() {
        return this.product;
    }

    /**
     * Returns the argument for the offer.
     *
     * @return the argument for the offer
     */
    public double getArgument() {
        return this.argument;
    }
}
