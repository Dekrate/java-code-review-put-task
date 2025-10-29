package dojo.supermarket.model;

import java.util.Objects;

/**
 * Represents a product sold in the supermarket.
 */
public final class Product {

    /**
     * The name of the product.
     */
    private final String name;
    /**
     * The unit of the product.
     */
    private final ProductUnit unit;

    /**
     * Creates a new Product.
     *
     * @param theName the name of the product
     * @param theUnit the unit of the product
     */
    public Product(final String theName, final ProductUnit theUnit) {
        this.name = theName;
        this.unit = theUnit;
    }

    /**
     * Returns the name of the product.
     *
     * @return the name of the product
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the unit of the product.
     *
     * @return the unit of the product
     */
    public ProductUnit getUnit() {
        return this.unit;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Product)) {
            return false;
        }
        final Product product = (Product) o;
        return Objects.equals(this.name, product.name)
                && this.unit == product.unit;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.unit);
    }
}
