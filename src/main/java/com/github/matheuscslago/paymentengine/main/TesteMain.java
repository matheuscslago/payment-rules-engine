package com.github.matheuscslago.paymentengine.main;

import com.github.matheuscslago.paymentengine.domain.CreditCardPayment;
import com.github.matheuscslago.paymentengine.domain.PixPayment;
import com.github.matheuscslago.paymentengine.interfaces.PaymentProcessor;
import com.github.matheuscslago.paymentengine.service.ExecutePayment;

public class TesteMain {
    static void main(String[] args) {
        ExecutePayment engine = new ExecutePayment();

        System.out.println("=== FINTECH PAYMENT CORE - MÓDULO DE AUDITORIA & LEDGER ===");
        System.out.println("\n--- [EXECUÇÃO DE TRANSAÇÕES] ---");
        try {
            PaymentProcessor creditPayment = new CreditCardPayment("01923", 5000.0);
            engine.executePayment(creditPayment, 2400.0);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

            System.out.println("============");

        try{
            PaymentProcessor pixPayment = new PixPayment(01312, 1000.0);
            engine.executePayment(pixPayment, 150.0);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

            System.out.println("============");

        try{
            PaymentProcessor creditPayment2 = new CreditCardPayment("", 10000.0);
            engine.executePayment(creditPayment2, 6402.0);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

            System.out.println("============");

        try{
            PaymentProcessor pixPayment2 = new PixPayment(-10, 1000.0);
            engine.executePayment(pixPayment2, 330.0);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n--- RELATÓRIO DE AUDITORIA (HISTÓRICO COMPLETO) ---");
        engine.showRecords();

        System.out.println("\n--- APENAS TRANSAÇÕES RECUSADAS ---");
        engine.showRefusedRecords();

    }
}
