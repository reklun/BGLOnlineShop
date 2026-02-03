/**
 * OrderItem.java
 * <p>
 * POJO for an Order Item.
 */

package com.bgl.online.shop.bgl.dataObjects;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Order Items representing multiple items in a single order.
 */
public class OrderItem {

    @NotNull(message = "Product code must not be null")
    @Size(min = 1, message = "Name must not be empty")
    private String productCode;

    @NotNull(message = "Quantity must not be null")
    @Size(min = 1, message = "Quantity must not be empty")
    private int quantity;

    /**
     * Gets a product code.
     *
     * @return String a product code (not null)
     */
    public String getProductCode() {
        return productCode;
    }

    /**
     * Sets a product code.
     *
     * @param productCode a product code (not null)
     */
    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    /**
     * Gets a quantity required for a product.
     *
     * @return int a quantity required for a product (not null)
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets a quantity required for a product.
     *
     * @param quantity a quantity required for a product (not null)
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "productCode='" + productCode + '\'' +
                ", quantity=" + quantity +
                "}";
    }
}

