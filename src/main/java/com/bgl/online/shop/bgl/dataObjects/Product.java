/**
 * Product.java
 * <p>
 * POJO for a product
 */

package com.bgl.online.shop.bgl.dataObjects;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Object for a product.
 */
public class Product {
    private final String code;
    private final String name;
    private final Map<Integer, Double> quantityPriceMap;

    private Product(Builder builder) {
        this.code = builder.code;
        this.name = builder.name;
        this.quantityPriceMap = builder.quantityPriceMap;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Map<Integer, Double> getQuantityPriceMap() {
        return quantityPriceMap;
    }

    public static class Builder {
        private String code;
        private String name;
        private final Map<Integer, Double> quantityPriceMap = new LinkedHashMap<>();

        public Builder setCode(String code) {
            this.code = code;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Product.Builder setQuantityPrice(Map<Integer, Double> quantityPriceMap) {
            this.quantityPriceMap.putAll(quantityPriceMap);
            return this;
        }

        public Product.Builder addQuantityPrice(int quantity, double price) {
            this.quantityPriceMap.put(quantity, price);
            return this;
        }

        public Product build() {
            return new Product(this);
        }
    }
}