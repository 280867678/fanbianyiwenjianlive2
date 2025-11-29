package com.airbnb.lottie.utils;

public class MeanCalculator {

    /* renamed from: n */
    private int f756n;
    private float sum;

    public void add(float f) {
        this.sum += f;
        this.f756n++;
        int i = this.f756n;
        if (i == Integer.MAX_VALUE) {
            this.sum /= 2.0f;
            this.f756n = i / 2;
        }
    }
}
