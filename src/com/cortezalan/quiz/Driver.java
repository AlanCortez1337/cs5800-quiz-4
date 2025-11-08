package com.cortezalan.quiz;

import com.cortezalan.quiz.utils.*;

import java.util.Date;

public class Driver {
    public static void printProcessedPayment(PaymentGateway paymentMethod) {
        System.out.println(paymentMethod.processPayment());
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~");
    }

    public static void main(String[] args) {

        PaymentGateway paypalGateway = new PaypalGateway(320.54, "superSilly@email.com");
        printProcessedPayment(paypalGateway);

        StripeGateway stripeGateway = new StripeGateway(320.54, "alan cortez", 1232323232, new Date());
        PaymentGateway stripeAdapter = new StripeGatewayAdapter(stripeGateway);
        printProcessedPayment(stripeAdapter);

        SquareGateway squareGateway = new SquareGateway(320.54, "New Zealand");
        PaymentGateway squareAdapter = new SquareGatewayAdapter(squareGateway);
        printProcessedPayment(squareAdapter);
    }
}
