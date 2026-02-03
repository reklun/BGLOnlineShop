/**
 * APIController.java
 * <p>
 * API Mapper.
 */

package com.bgl.online.shop.bgl.controllers;

import com.bgl.online.shop.bgl.dataObjects.Order;
import com.bgl.online.shop.bgl.dataObjects.OrderSummary;
import com.bgl.online.shop.bgl.managers.PackageManager;
import com.bgl.online.shop.bgl.managers.ProductManager;
import io.micrometer.common.util.StringUtils;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * RestController - mapping of URI to resources.
 */
@RestController
@RequestMapping("/api")
public class APIController {

    private static final Logger logger = LoggerFactory.getLogger(APIController.class);

    private final ProductManager productManager;
    private final PackageManager packageManager;

    /**
     * Constructs an instance of API Controller.
     *
     * @param productManager a project manager
     */
    @Autowired
    public APIController(ProductManager productManager, PackageManager packageManager) {
        this.productManager = productManager;
        this.packageManager = packageManager;
    }

    /**
     * Gets a product of by incoming code.
     *
     * @param code a product code (not null)
     * @return JSON of a single product by product code (not null)
     */
    @GetMapping("/getProduct")
    public ResponseEntity<?> getProduct(@RequestParam(required = true) String code) {
        logger.info("Incoming request on getProduct parameter code = {}", code);
        if (StringUtils.isBlank(code)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: 'code' parameter cannot be an empty string.");
        }
        return ResponseEntity.ok(productManager.getProductByCode(code));
    }

    /**
     * Place an order and return the breakdown and total.
     *
     * @param order an incoming order with payload of required quantity and product code (not null)
     * @return JSON of order summary (not null)
     */
    @PostMapping("/orders")
    public ResponseEntity<?> placeOrder(@Valid @RequestBody Order order) {
        logger.info("Incoming request on placeOrder parameter order = {}", order);
        if (order == null || order.getItems().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: 'order' cannot be an empty ");
        }
        OrderSummary orderSummary = packageManager.buildPackage(order);
        logger.info("Returning a response of order = {}", orderSummary);
        return new ResponseEntity<>(orderSummary, HttpStatus.CREATED);
    }
}
