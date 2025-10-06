package com.example.order_api.service;

import com.example.order_api.exception.OrderNotFoundExcpetion;
import com.example.order_api.model.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {


    @Override
    public Order getOrderDetails(Long OrderId) {

        Order order=null;

        if(OrderId==1) {
             order = new Order();
            order.setOrder_id(1L);
            order.setOrder_name("Amazon");
            order.setOrder_desc("online order");

        }else {
            log.error("order not found for the order id{}",OrderId);
            throw new OrderNotFoundExcpetion("order not found for the order id "+OrderId);
        }
        return order;
    }
}
