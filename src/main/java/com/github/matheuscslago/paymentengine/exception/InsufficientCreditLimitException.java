package com.github.matheuscslago.paymentengine.exception;

public class InsufficientCreditLimitException extends PaymentException {
    public InsufficientCreditLimitException(String shortReason, String fullReason) {
        super(shortReason, fullReason);
    }

}
