package com.airbnb.lottie.utils;

/* loaded from: classes.dex */
public class MeanCalculator {

    /* renamed from: n */
    private int f85n;
    private float sum;

    public void add(float f) {
        this.sum += f;
        this.f85n++;
        int i = this.f85n;
        if (i == Integer.MAX_VALUE) {
            this.sum /= 2.0f;
            this.f85n = i / 2;
        }
    }

    public float getMean() {
        int i = this.f85n;
        if (i == 0) {
            return 0.0f;
        }
        return this.sum / i;
    }
}
