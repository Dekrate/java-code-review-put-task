package dojo.supermarket.model;

import java.util.Objects;

/**
 * Represents an item on a receipt.
 */
public final class ReceiptItem {

    /**
     * The product.
     */
    private final Product product;
    /**
     * The unit price of the product.
     */
    private final double price;
    /**
     * The total price for this item.
     */
    private final double totalPrice;
    /**
     * The quantity of the product.
     */
    private final double quantity;

    /**
     * Creates a new ReceiptItem.
     *
     * @param p          the product
     * @param theQuantity   the quantity of the product
     * @param thePrice      the unit price of the product
     * @param theTotalPrice the total price for this item
     */
    ReceiptItem(
            final Product p,
            final double theQuantity,
            final double thePrice,
            final double theTotalPrice) {
        this.product = p;
        this.quantity = theQuantity;
        this.price = thePrice;
        this.totalPrice = theTotalPrice;
    }

    /**
     * Returns the unit price of the product.
     *
     * @return the unit price
     */
    public double getPrice() {
        return this.price;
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

    /**
     * Returns the total price for this item.
     *
     * @return the total price
     */
    public double getTotalPrice() {
        return this.totalPrice;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReceiptItem)) {
            return false;
        }
        final ReceiptItem that = (ReceiptItem) o;
        return Double.compare(that.price, this.price) == 0
                && Double.compare(that.totalPrice, this.totalPrice) == 0
                && Double.compare(that.quantity, this.quantity) == 0
                && Objects.equals(this.product, that.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                this.product, this.price, this.totalPrice, this.quantity);
    }
}
