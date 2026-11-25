package com.github.matheuscslago.paymentengine.exception;

public class InvalidPixKeyException extends RuntimeException {
    private final String shortReason;

    public InvalidPixKeyException(String shortReason, String fullReason) {
        super(fullReason);
        this.shortReason = shortReason;
    }

    public String getShortReason() {
        return shortReason;
    }
}
