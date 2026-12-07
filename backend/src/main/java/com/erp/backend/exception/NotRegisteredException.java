package com.erp.backend.exception;

// thrown when someone logs in with Google but their email is not in the ERP
public class NotRegisteredException extends RuntimeException {

    public NotRegisteredException(String message) {
        super(message);
    }
}
