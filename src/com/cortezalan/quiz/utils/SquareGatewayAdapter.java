package com.cortezalan.quiz.utils;

public class SquareGatewayAdapter implements PaymentGateway {
    private SquareGateway paymentMethod;

    public SquareGatewayAdapter(SquareGateway paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String processPayment() {
        return "Processed $" + this.paymentMethod.getPaymentAmount() + " via Square @ " + this.paymentMethod.getLocationID();
    }
}
