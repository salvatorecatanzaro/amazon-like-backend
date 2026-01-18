package com.amazon.amazon_like.common;

public class ProductNotDeletedException extends Exception{
    public ProductNotDeletedException(String message){
        super("Product was not deleted: " + message);
    }
}
