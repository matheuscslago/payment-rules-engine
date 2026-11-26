package com.github.matheuscslago.paymentengine.domain;

import com.github.matheuscslago.paymentengine.exception.InsufficientDebitLimitException;
import com.github.matheuscslago.paymentengine.exception.InvalidPixKeyException;
import com.github.matheuscslago.paymentengine.interfaces.PaymentProcessor;

public class PixPayment implements PaymentProcessor {
    private final int pixKey;
    private double debitLimit;

    public PixPayment(int pixKey, double debitLimit) {
        if (debitLimit < 0) {
            throw new IllegalArgumentException("[Error] Debit Limit must be positive!");
        }
        this.pixKey = pixKey;
        this.debitLimit = debitLimit;
    }

    @Override
    public boolean processPayment(double amount) {
        if (pixKey < 0) {
            throw new InvalidPixKeyException(
                    "Invalid Pix Key",
                    "[Error] Invalid Pix Key!");
        }
        if (amount <= 0){
            throw new IllegalArgumentException("[Error] Amount must be positive!");
        }
        if (amount > debitLimit) {
            throw new InsufficientDebitLimitException(
                    "Insufficient Debit Limit",
                    "[Error] Insufficient Debit Limit! Attempt Value: R$" + amount + " | Debit Limit: R$" + debitLimit);
        }

        deductDebitLimit(amount);
        System.out.println("[Pix] Payment of R$" + amount + " instantly approved! Remaining Limit: R$" + this.debitLimit);
        return true;

    }

    public int getPixKey() {
        return pixKey;
    }

    public double getDebitLimit() {
        return debitLimit;
    }

    private void deductDebitLimit(double value) {
        this.debitLimit -= value;
    }

    private void depositDebitLimit(double value) {
        this.debitLimit += value;
    }
}
