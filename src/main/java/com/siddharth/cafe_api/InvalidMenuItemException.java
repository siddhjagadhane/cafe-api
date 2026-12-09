package com.siddharth.cafe_api;

public class InvalidMenuItemException extends RuntimeException {
    public InvalidMenuItemException(String message){
        super(message);
    }
}
