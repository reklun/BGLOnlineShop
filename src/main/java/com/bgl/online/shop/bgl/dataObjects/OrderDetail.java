/**
 * OrderDetail.java
 * <p>
 * POJO for an OrderDetail, containing order for each product code and sub-total.
 */

package com.bgl.online.shop.bgl.dataObjects;

import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Order detail POJO
 */
public class OrderDetail {
    @NonNull
    private String productCode;
    private int quantity;
    private double totalPrice;
    @NonNull
    private List<PackageDetail> packages = new ArrayList<>();

    private OrderDetail(Builder builder) {
        this.productCode = builder.productCode;
        this.quantity = builder.quantity;
        this.totalPrice = builder.totalPrice;
        this.packages = builder.packages;
    }

    public @NonNull String getProductCode() {
        return productCode;
    }

    public void setProductCode(@NonNull String productCode) {
        this.productCode = productCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public @NonNull List<PackageDetail> getPackages() {
        return packages;
    }

    public void setPackages(@NonNull List<PackageDetail> packages) {
        this.packages = packages;
    }

    public static class Builder {
        private String productCode;
        private int quantity;
        private double totalPrice;
        private final List<PackageDetail> packages = new ArrayList<>();

        public Builder productCode(String productCode) {
            this.productCode = productCode;
            return this;
        }

        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder totalPrice(double totalPrice) {
            this.totalPrice = totalPrice;
            return this;
        }

        public Builder addPackage(PackageDetail packageDetail) {
            this.packages.add(packageDetail);
            return this;
        }

        public Builder addPackages(List<PackageDetail> packageDetails) {
            this.packages.addAll(packageDetails);
            return this;
        }

        public OrderDetail build() {
            return new OrderDetail(this);
        }
    }

    @Override
    public String toString() {
        return "OrderDetail{" +
                "productCode='" + productCode + '\'' +
                ", quantity=" + quantity +
                ", totalPrice=" + totalPrice +
                ", packages=" + packages +
                "}";
    }
}
