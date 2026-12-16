package com.montpay.api.User.Exceptions;

public class UniqueKeyAlreadyExistsException extends RuntimeException {

    public UniqueKeyAlreadyExistsException(String message) {
        super(message);
    }
}
