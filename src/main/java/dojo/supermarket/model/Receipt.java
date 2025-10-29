package dojo.supermarket.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a receipt for a transaction.
 */
public final class Receipt {

    /**
     * The list of items on the receipt.
     */
    private final List<ReceiptItem> items = new ArrayList<>();
    /**
     * The list of discounts on the receipt.
     */
    private final List<Discount> discounts = new ArrayList<>();

    /**
     * Calculates the total price of the receipt.
     *
     * @return the total price
     */
    public double getTotalPrice() {
        double total = 0.0;
        for (final ReceiptItem item : this.items) {
            total += item.getTotalPrice();
        }
        for (final Discount discount : this.discounts) {
            total -= discount.getDiscountAmount();
        }
        return total;
    }

    /**
     * Adds a product to the receipt.
     *
     * @param p          the product to add
     * @param quantity   the quantity of the product
     * @param price      the unit price of the product
     * @param totalPrice the total price of the product
     */
    public void addProduct(
            final Product p,
            final double quantity,
            final double price,
            final double totalPrice) {
        this.items.add(new ReceiptItem(p, quantity, price, totalPrice));
    }

    /**
     * Returns the list of items on the receipt.
     *
     * @return the list of items
     */
    public List<ReceiptItem> getItems() {
        return Collections.unmodifiableList(this.items);
    }

    /**
     * Adds a discount to the receipt.
     *
     * @param discount the discount to add
     */
    public void addDiscount(final Discount discount) {
        this.discounts.add(discount);
    }

    /**
     * Returns the list of discounts on the receipt.
     *
     * @return the list of discounts
     */
    public List<Discount> getDiscounts() {
        return Collections.unmodifiableList(this.discounts);
    }
}
