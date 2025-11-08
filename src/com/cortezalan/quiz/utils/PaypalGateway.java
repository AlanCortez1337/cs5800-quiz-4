package com.cortezalan.quiz.utils;

public class PaypalGateway implements PaymentGateway {

    private double paymentAmount;
    private String userEmail;

    public PaypalGateway(double paymentAmount, String userEmail) {
        this.paymentAmount = paymentAmount;
        this.userEmail = userEmail;
    }

    @Override
    public String processPayment() {
        return this.userEmail + " processed $" + this.paymentAmount + " via Paypal";
    }
}
