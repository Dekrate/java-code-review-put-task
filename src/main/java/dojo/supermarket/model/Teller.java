package dojo.supermarket.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a teller who can check out articles from a shopping cart.
 */
public final class Teller {

    /**
     * The supermarket catalog.
     */
    private final SupermarketCatalog catalog;
    /**
     * A map of products and their special offers.
     */
    private final Map<Product, Offer> offers = new HashMap<>();

    /**
     * Creates a new Teller.
     *
     * @param theCatalog the supermarket catalog
     */
    public Teller(final SupermarketCatalog theCatalog) {
        this.catalog = theCatalog;
    }

    /**
     * Adds a special offer for a product.
     *
     * @param offerType the type of the offer
     * @param product   the product the offer is for
     * @param argument  the argument for the offer
     */
    public void addSpecialOffer(
            final SpecialOfferType offerType,
            final Product product,
            final double argument) {
        this.offers.put(product, new Offer(offerType, product, argument));
    }

    /**
     * Checks out articles from a shopping cart and returns a receipt.
     *
     * @param theCart the shopping cart to check out
     * @return the receipt for the transaction
     */
    public Receipt checksOutArticlesFrom(final ShoppingCart theCart) {
        final Receipt receipt = new Receipt();
        final List<ProductQuantity> productQuantities = theCart.getItems();
        for (final ProductQuantity pq : productQuantities) {
            final Product p = pq.getProduct();
            final double quantity = pq.getQuantity();
            final double unitPrice = this.catalog.getUnitPrice(p);
            final double price = quantity * unitPrice;
            receipt.addProduct(p, quantity, unitPrice, price);
        }
        this.handleOffers(receipt, theCart);

        return receipt;
    }

    private void handleOffers(final Receipt receipt, final ShoppingCart cart) {
        for (final Product p : cart.productQuantities().keySet()) {
            if (this.offers.containsKey(p)) {
                final Offer offer = this.offers.get(p);
                final OfferStrategy strategy = OfferStrategyFactory
                        .createOfferStrategy(
                                offer.getOfferType(), offer.getArgument());
                final Discount discount = strategy.calculateDiscount(
                        p, cart.productQuantities().get(p),
                        this.catalog.getUnitPrice(p));
                if (discount != null) {
                    receipt.addDiscount(discount);
                }
            }
        }
    }
}
