package com.cortezalan.quiz.utils;

import java.util.Date;

public class SquareGateway {
    private double paymentAmount;
    private String locationID;

    public SquareGateway(double paymentAmount, String locationID) {
        this.paymentAmount = paymentAmount;
        this.locationID = locationID;
    }

    public double getPaymentAmount() {
        return this.paymentAmount;
    }

    public String getLocationID() {
        return this.locationID;
    }
}
