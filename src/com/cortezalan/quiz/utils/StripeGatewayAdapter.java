package com.cortezalan.quiz.utils;

import java.util.Date;

public class StripeGatewayAdapter implements PaymentGateway {

    private StripeGateway paymentMethod;

    public StripeGatewayAdapter(StripeGateway paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String processPayment() {
        return "Processed $" + this.paymentMethod.getPaymentAmount() + " via Stripe.\n" +
                "Card Details" + "\n" +
                "Card Name: " + this.paymentMethod.getCardholderName() + "\n" +
                "Card Number: " + this.paymentMethod.getCardNumber() + "\n" +
                "Card Expiration Date: " + this.paymentMethod.getExpirationDate() + "\n";
    }
}
