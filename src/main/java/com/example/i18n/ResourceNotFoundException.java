package com.example.i18n;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException() {
        super();
    }

    public ResourceNotFoundException(String messageKey) {
        super(messageKey);
    }
}
