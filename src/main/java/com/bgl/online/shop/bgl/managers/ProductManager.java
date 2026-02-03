/**
 * ProductManager.java
 * <p>
 * A singleton for managing products.
 */

package com.bgl.online.shop.bgl.managers;

import com.bgl.online.shop.bgl.dataLoaders.PackagingOption;
import com.bgl.online.shop.bgl.dataObjects.Product;
import org.springframework.stereotype.Service;

/**
 * Service class - managing product codes and prices
 */
@Service
public class ProductManager {
    /**
     * Gets a product by code.
     *
     * @param productCode a product code (can be null)
     * @return String a product ENUM (can be null)
     */
    public Product getProductByCode(String productCode) {
        PackagingOption packagingOption = PackagingOption.fromCode(productCode);
        return packagingOption != null ? new Product.Builder().setCode(packagingOption.name())
                .setName(packagingOption.getProductName())
                .setQuantityPrice(packagingOption.getQuantityPriceMap()).build() : null;
    }
}
