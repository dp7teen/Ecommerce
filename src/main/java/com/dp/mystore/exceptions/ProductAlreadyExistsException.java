package com.dp.mystore.exceptions;

public class ProductAlreadyExistsException extends  Exception {
    public ProductAlreadyExistsException(String message) {
        super(message);
    }
}
