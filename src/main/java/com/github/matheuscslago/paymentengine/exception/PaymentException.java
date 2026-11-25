package com.github.matheuscslago.paymentengine.exception;

public class PaymentException extends RuntimeException {
    private final String shortReason;

    public PaymentException(String shortReason, String fullMessage) {
        super(fullMessage);
        this.shortReason = shortReason;
    }

    public String getShortReason() {
        return shortReason;
    }
}
