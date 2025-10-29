package dojo.supermarket.model;

/**
 * Represents a catalog of products available in the supermarket.
 */
public interface SupermarketCatalog {

    /**
     * Adds a product to the catalog.
     *
     * @param product the product to add
     * @param price   the price of the product
     */
    void addProduct(Product product, double price);

    /**
     * Returns the unit price of a product.
     *
     * @param product the product to get the price for
     * @return the unit price of the product
     */
    double getUnitPrice(Product product);
}
