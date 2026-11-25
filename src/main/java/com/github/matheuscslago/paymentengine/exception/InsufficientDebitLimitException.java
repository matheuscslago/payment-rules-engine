package com.github.matheuscslago.paymentengine.exception;

public class InsufficientDebitLimitException extends PaymentException {
    public InsufficientDebitLimitException(String shortReason, String fullReason) {
        super(shortReason, fullReason);

    }
}
