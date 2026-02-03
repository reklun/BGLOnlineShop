/**
 * Order.java
 * <p>
 * POJO for an Order.
 */
package com.bgl.online.shop.bgl.dataObjects;

import jakarta.validation.constraints.Size;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Order containing multiple items in a single order.
 */
public class Order {
    @NonNull
    @Size(min = 1, message = "Order must not be empty")
    private List<OrderItem> items = new ArrayList<>();

    /**
     * Gets a list of items.
     *
     * @return List<OrderItem> a list of items (not null)
     */
    public @NonNull List<OrderItem> getItems() {
        return items;
    }

    /**
     * Sets a list of items.
     *
     * @param items a list of items (not null)
     */
    public void setItems(@NonNull List<OrderItem> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        return "Order{" + "items=" + items + "}";
    }
}

