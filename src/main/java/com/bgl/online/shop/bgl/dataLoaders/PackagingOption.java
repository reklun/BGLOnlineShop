/**
 * PackagingOption.java
 * <p>
 * Enum with packaging data. Ideally should be implemented as CSV or JSON loader.
 */

package com.bgl.online.shop.bgl.dataLoaders;

import io.micrometer.common.util.StringUtils;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * PackagingOption ENUM - Defined with product code, name and price map.
 */
public enum PackagingOption {
    CE("Cheese", new LinkedHashMap<>() {{
        put(1, 5.95);
        put(3, 14.95);
        put(5, 20.95);
    }}),
    HM("Ham", new LinkedHashMap<>() {{
        put(1, 7.95);
        put(2, 13.95);
        put(5, 29.95);
        put(8, 40.95);
    }}),
    SS("Soy Sauce", new LinkedHashMap<>() {{
        put(1, 11.95);
    }});

    private final Map<Integer, Double> quantityPriceMap;
    private final String productName;

    /**
     * Constructs an instance of packaging option.
     *
     * @param productName a product name (not null)
     * @param quantityPriceMap quantity and price as a map (not null)
     */
    PackagingOption(String productName, Map<Integer, Double> quantityPriceMap) {
        this.productName = productName;
        this.quantityPriceMap = quantityPriceMap;
    }

    /**
     * Gets a map of quantities and prices.
     *
     * @return Map<Integer, Double> a map of quantities and prices (not null)
     */
    public Map<Integer, Double> getQuantityPriceMap() {
        return quantityPriceMap;
    }

    /**
     * Gets a product name.
     *
     * @return String a product name (not null)
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Gets a package option enum by string code.
     *
     * @param code a code (can be null)
     * @return PackagingOption a food item enum (can be null)
     */
    public static PackagingOption fromCode(String code) {
        if (StringUtils.isBlank(code)) {
            return null;
        }
        for (PackagingOption packageOption : PackagingOption.values()) {
            if (packageOption.name().equalsIgnoreCase(code)) {
                return packageOption;
            }
        }
        return null;
    }
}

