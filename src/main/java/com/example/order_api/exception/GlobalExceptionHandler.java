package com.example.order_api.exception;


import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(OrderNotFoundExcpetion.class)
    public ResponseEntity<String> handleOrderNotFound(OrderNotFoundExcpetion exception)
    {
    log.error("Exception:  {}", exception.getMessage());
   String error=exception.getMessage();
   return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

    }


}
