/**
 * MathUtils.java
 * <p>
 * For handling maths operation.
 */

package com.bgl.online.shop.bgl.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Math utils class for math operations.
 */
public class MathUtils {
    /**
     * Round up the double value to 2 decimal places.
     *
     * @param aDouble a double value
     * @return double rounded double value
     */
    public static double roundToTwoDecimalPlaces(double aDouble) {
        BigDecimal bd = new BigDecimal(aDouble);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}
