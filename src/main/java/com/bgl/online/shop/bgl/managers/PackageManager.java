/**
 * PackageManager.java
 * <p>
 * A singleton for managing packaging.
 */

package com.bgl.online.shop.bgl.managers;

import com.bgl.online.shop.bgl.dataLoaders.PackagingOption;
import com.bgl.online.shop.bgl.dataObjects.Order;
import com.bgl.online.shop.bgl.dataObjects.OrderDetail;
import com.bgl.online.shop.bgl.dataObjects.OrderItem;
import com.bgl.online.shop.bgl.dataObjects.OrderSummary;
import com.bgl.online.shop.bgl.dataObjects.PackageDetail;
import com.bgl.online.shop.bgl.utils.MathUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Service class - managing packaging
 */
@Service
public class PackageManager {
    private static final Logger logger = LoggerFactory.getLogger(PackageManager.class);

    /**
     * Builds the package and returns the breakdown.
     *
     * @param order an order (can be null)
     * @return OrderSummary an order summary with breakdown and total (not null)
     */
    public OrderSummary buildPackage(Order order) {
        logger.info("Starting to break down for packaging");
        if (order == null || order.getItems().isEmpty()) {
            logger.info("Nothing to do for empty order");
            return null;
        }

        List<OrderDetail> details = new ArrayList<>();
        double total = 0.0;
        for (OrderItem item : order.getItems()) {
            String productCode = item.getProductCode();
            PackagingOption option = PackagingOption.fromCode(productCode);
            if (option == null) {
                logger.info("Unknown product code = {}", productCode);
                continue;
            }
            int quantity = item.getQuantity();
            List<PackageDetail> packageDetails = findOptimalPackageCombination(option, quantity);
            logger.info("Code {} Combination {}", productCode, packageDetails);
            double totalPrice = MathUtils.roundToTwoDecimalPlaces(packageDetails.stream()
                    .mapToDouble(pd -> pd.getCount() * pd.getPackagePrice()).sum());
            total += totalPrice;
            OrderDetail orderDetail =
                    new OrderDetail.Builder().productCode(productCode).quantity(quantity).totalPrice(totalPrice)
                            .addPackages(packageDetails).build();
            details.add(orderDetail);
        }
        return new OrderSummary.Builder().setDetails(details).setTotalAmount(total).build();
    }

    private List<PackageDetail> findOptimalPackageCombination(PackagingOption option, int quantity) {
        Map<Integer, Double> quantityPrice = option.getQuantityPriceMap();
        List<Integer> packageSizes =
                option.getQuantityPriceMap().keySet().stream().sorted((a, b) -> b - a).toList();
        List<PackageDetail> packageCombination = new ArrayList<>();
        for (int size : packageSizes) {
            int count = quantity / size;
            if (count > 0) {
                PackageDetail packageDetail = new PackageDetail();
                packageDetail.setCount(count);
                packageDetail.setPackageQuantity(size);
                packageDetail.setPackagePrice(quantityPrice.get(size));
                packageCombination.add(packageDetail);
                quantity %= size;
            }
        }
        return packageCombination;
    }
}
