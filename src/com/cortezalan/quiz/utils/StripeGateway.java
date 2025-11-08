package com.cortezalan.quiz.utils;

import java.util.Date;

public class StripeGateway {
    private double paymentAmount;
    private String cardholderName;
    private int cardNumber;
    private Date expirationDate;

    public StripeGateway(double paymentAmount, String cardholderName, int cardNumber, Date expirationDate) {
        this.paymentAmount = paymentAmount;
        this.cardholderName = cardholderName;
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
    }

    public double getPaymentAmount() {
        return this.paymentAmount;
    }

    public String getCardholderName() {
        return this.cardholderName;
    }

    public int getCardNumber() {
        return this.cardNumber;
    }

    public Date getExpirationDate() {
        return this.expirationDate;
    }
}
