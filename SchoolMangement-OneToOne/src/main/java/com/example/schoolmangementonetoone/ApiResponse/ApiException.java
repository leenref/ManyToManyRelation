package com.example.schoolmangementonetoone.ApiResponse;

public class ApiException extends RuntimeException{
    public ApiException(String message){
        super(message);
    }
}
