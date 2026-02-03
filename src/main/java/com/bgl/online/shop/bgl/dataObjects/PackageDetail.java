/**
 * PackageDetail.java
 * <p>
 * POJO for a PackageDetail, holding the number of packages and the content of each package
 */

package com.bgl.online.shop.bgl.dataObjects;

/**
 * Package detail POJO class.
 */
public class PackageDetail {
    private int count;
    private int packageQuantity;
    private double packagePrice;

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getPackageQuantity() {
        return packageQuantity;
    }

    public void setPackageQuantity(int packageQuantity) {
        this.packageQuantity = packageQuantity;
    }

    public double getPackagePrice() {
        return packagePrice;
    }

    public void setPackagePrice(double packagePrice) {
        this.packagePrice = packagePrice;
    }

    @Override
    public String toString() {
        return "PackageDetail{" +
                "count=" + count +
                ", packageQuantity=" + packageQuantity +
                ", packagePrice=" + packagePrice +
                "}";
    }
}

