package com.example.order_api.controller;


import com.example.order_api.exception.OrderNotFoundExcpetion;
import com.example.order_api.model.Order;
import com.example.order_api.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@Slf4j
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderDetails(HttpServletRequest httpServletRequest,@PathVariable Long orderId)

    {



        log.info("request to fetch Order Details  for the order ID {}",orderId);


        Order order1=orderService.
                getOrderDetails(orderId);

        log.info("Fetched order details successfully for order ID: {}", orderId);

        return ResponseEntity.status(HttpStatus.OK).body(order1);
    }


}
