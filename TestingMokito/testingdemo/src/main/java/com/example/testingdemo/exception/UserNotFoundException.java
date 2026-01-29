package com.example.testingdemo.exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String mess){
        super(mess);
    }
}
