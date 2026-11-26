package com.github.matheuscslago.paymentengine.service;

import com.github.matheuscslago.paymentengine.domain.TransactionRecord;
import com.github.matheuscslago.paymentengine.enums.Status;
import com.github.matheuscslago.paymentengine.exception.InvalidPixKeyException;
import com.github.matheuscslago.paymentengine.exception.PaymentException;
import com.github.matheuscslago.paymentengine.interfaces.PaymentProcessor;
import java.util.LinkedList;
import java.util.List;

public class ExecutePayment {
    List<TransactionRecord> transactionRecordList = new LinkedList<>();
    public void executePayment(PaymentProcessor payment, double value) {
        Status status;
        String reason;
        try {
            payment.processPayment(value);
            status = Status.APPROVED;
            reason = "Approved";
            System.out.println("Status: ["+ status + "] Payment Made!");
        }catch (PaymentException e){
            status = Status.REFUSED;
            reason = e.getShortReason();
            System.out.println(e.getMessage());
            System.out.println("Status: [" + status + "] Insufficient Limit.");
        }catch (InvalidPixKeyException e){
            status = Status.REFUSED;
            reason = e.getShortReason();
            System.out.println(e.getMessage());
            System.out.println("Status: [" + status + "] Invalid Pix Key.");
        }catch (IllegalArgumentException e){
            status = Status.REFUSED;
            reason = "Invalid Data";
            System.out.println(e.getMessage());
            System.out.println("Status: [" + status + "] Invalid Data.");
        }

        TransactionRecord transactionRecord = new TransactionRecord(value, payment, status, reason);
        transactionRecordList.add(transactionRecord);
    }

    public void showRecords(){
        for(TransactionRecord record : transactionRecordList){
            System.out.println(record);
        }
    }

    public void showRefusedRecords(){
        for(TransactionRecord record : transactionRecordList){
            if(record.getStatus() == Status.REFUSED){
                System.out.println(record);
            }
        }
    }
}
