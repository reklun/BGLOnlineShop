/**
 * OrderSummary.java
 * <p>
 * POJO for a OrderSummary, holding the breakdown of an order
 */

package com.bgl.online.shop.bgl.dataObjects;

import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Order summary POJO
 */
public class OrderSummary {
    @NonNull
    private List<OrderDetail> details = new ArrayList<>();
    private double totalAmount;

    private OrderSummary(Builder builder) {
        this.details = builder.details;
        this.totalAmount = builder.totalAmount;
    }

    public @NonNull List<OrderDetail> getDetails() {
        return details;
    }

    public void setDetails(@NonNull List<OrderDetail> details) {
        this.details = details;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public static class Builder {
        private List<OrderDetail> details = new ArrayList<>();
        private double totalAmount;

        public Builder setDetails(List<OrderDetail> details) {
            this.details = details;
            return this;
        }

        public Builder addDetail(OrderDetail detail) {
            this.details.add(detail);
            return this;
        }

        public Builder setTotalAmount(double totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public OrderSummary build() {
            return new OrderSummary(this);
        }
    }

    @Override
    public String toString() {
        return "OrderSummary{" +
                "details=" + details +
                ", totalAmount=" + totalAmount +
                "}";
    }
}