package com.amazon.amazon_like.common;

public class ProductNotFoundException extends Exception{
    public ProductNotFoundException(){
        super("Product does not exist");
    }
}
