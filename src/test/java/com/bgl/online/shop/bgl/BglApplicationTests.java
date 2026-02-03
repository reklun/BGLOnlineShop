/**
 * BglApplicationTests.java
 *
 * Perform integration testing.
 */

package com.bgl.online.shop.bgl;

import com.bgl.online.shop.bgl.controllers.APIController;
import com.bgl.online.shop.bgl.dataObjects.Order;
import com.bgl.online.shop.bgl.dataObjects.OrderItem;
import com.bgl.online.shop.bgl.dataObjects.OrderSummary;
import com.bgl.online.shop.bgl.dataObjects.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Integration testing.
 */
@SpringBootTest
class BglApplicationTests {

    @Autowired
    private APIController apiController;

    @Test
    void testGetProductsOKCodeCE() {
        String code = "CE";
        ResponseEntity<?> response = apiController.getProduct(code);
        assert response.getStatusCode() == HttpStatus.OK;
    }

    @Test
    void testGetProductsBadRequestEmpty() {
        String code = "";
        ResponseEntity<?> response = apiController.getProduct(code);
        assert response.getStatusCode() == HttpStatus.BAD_REQUEST;
    }

    @Test
    void testGetProductsCodeCE() {
        String code = "CE";
        ResponseEntity<?> response = apiController.getProduct(code);
        assert response.getBody() instanceof Product;
        Product product = (Product) response.getBody();
        assert product != null;
        assert product.getCode().equalsIgnoreCase(code);
    }

    @Test
    void testPostOrderBadRequestNullOrder() {
        Order order = null;
        ResponseEntity<?> response = apiController.placeOrder(order);
        assert response.getStatusCode() == HttpStatus.BAD_REQUEST;
    }

    @Test
    void testPostOrderBadRequestEmptyOrder() {
        Order order = new Order();
        order.setItems(new ArrayList<>());
        ResponseEntity<?> response = apiController.placeOrder(order);
        assert response.getStatusCode() == HttpStatus.BAD_REQUEST;
    }

    @Test
    void testPostOrderMissingProductCode() {
        Order order = new Order();
        List<OrderItem> items = new ArrayList<>();
        order.setItems(items);
        ResponseEntity<?> response = apiController.placeOrder(order);
        assert response.getStatusCode() == HttpStatus.BAD_REQUEST;
    }

    @Test
    void testPostOrderOKOrder() {
        double expected = 156.6d;
        Order order = new Order();
        List<OrderItem> items = new ArrayList<>();
        items.add(buildItem(10, "CE"));
        items.add(buildItem(14, "HM"));
        items.add(buildItem(3, "SS"));
        order.setItems(items);
        ResponseEntity<?> response = apiController.placeOrder(order);
        assert response.getBody() instanceof OrderSummary;
        OrderSummary orderSummary = (OrderSummary) response.getBody();
        assert orderSummary.getTotalAmount() == expected;
    }

    private OrderItem buildItem(int quantity, String productCode) {
        OrderItem orderItem = new OrderItem();
        orderItem.setQuantity(quantity);
        orderItem.setProductCode(productCode);
        return orderItem;
    }
}
