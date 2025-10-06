package com.example.order_api.exception;

public class OrderNotFoundExcpetion extends RuntimeException{
    public OrderNotFoundExcpetion(String s) {
        super(s);
    }
}
