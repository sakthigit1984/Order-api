package com.example.order_api.service;

import com.example.order_api.model.Order;
import org.springframework.stereotype.Service;



public interface OrderService {

    public Order getOrderDetails(Long orderId);
}
