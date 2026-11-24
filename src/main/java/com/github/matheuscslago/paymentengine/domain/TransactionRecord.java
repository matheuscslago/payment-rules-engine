package com.github.matheuscslago.paymentengine.domain;

import com.github.matheuscslago.paymentengine.enums.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class TransactionRecord {
    private int id;
    private final String date;
    private final double value;
    private static int counter = 1;
    private final String method;

    public TransactionRecord(double value) {
        if (value < 0) {
            throw new IllegalArgumentException("Value must be a positive number");
        }
        this.value = value;
        this.date = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES).toString();
        this.id = counter++;
        this.method =
    }

    public int getId() {
        return id;
    }

    public String getDate() {
        return date;
    }

    public double getValue() {
        return value;
    }
}
