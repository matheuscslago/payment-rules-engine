package com.github.matheuscslago.paymentengine.domain;

import com.github.matheuscslago.paymentengine.enums.Status;
import com.github.matheuscslago.paymentengine.interfaces.PaymentProcessor;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class TransactionRecord {
    private int id;
    private final LocalDateTime date = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
    private final double value;
    private static int counter = 1;
    private final String method;
    private final Status status;
    private final String reason;

    public TransactionRecord(double value, PaymentProcessor paymentProcessor, Status status, String reason) {
        if (value < 0) {
            throw new IllegalArgumentException("Value must be a positive number");
        }
        if (paymentProcessor == null) {
            throw new IllegalArgumentException("PaymentProcessor must not be null");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status must not be null");
        }
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Reason must not be null or empty");
        }
        this.value = value;
        this.id = counter++;
        this.method = paymentProcessor instanceof CreditCardPayment ? "Credit Card" : "Pix";
        this.status = status;
        this.reason = reason;
    }

    @Override
    public String toString() {
        return "[" +
                "ID = " + id +
                " | Date = " + date +
                " | Value = R$ " + value +
                " | Method = " + method +
                " | Status = " + status +
                " | Reason = " + reason +
                ']';
    }

    public int getId() {
        return id;
    }

    public String getDate() {
        return date.toString();
    }

    public double getValue() {
        return value;
    }

    public String getMethod() {
        return method;
    }

    public Status getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }
}
