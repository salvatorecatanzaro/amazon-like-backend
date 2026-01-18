package com.amazon.amazon_like.common;

public class ProductNotCreatedException extends Exception{
    public ProductNotCreatedException(String message){
        super("The product was not created: " + message);
    }
}
