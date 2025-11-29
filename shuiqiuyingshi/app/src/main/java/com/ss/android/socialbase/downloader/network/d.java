package com.ss.android.socialbase.downloader.network;

/* compiled from: ExponentialGeometricAverage.java */
/* loaded from: classes6.dex */
class d {

    /* renamed from: a  reason: collision with root package name */
    private final double f4866a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4867b;
    private double c = -1.0d;
    private int d;

    public d(double d) {
        this.f4866a = d;
        this.f4867b = d == 0.0d ? Integer.MAX_VALUE : (int) Math.ceil(1.0d / d);
    }

    public void a(double d) {
        double d2 = 1.0d - this.f4866a;
        int i = this.d;
        if (i > this.f4867b) {
            this.c = Math.exp((d2 * Math.log(this.c)) + (this.f4866a * Math.log(d)));
        } else if (i > 0) {
            double d3 = (d2 * i) / (i + 1.0d);
            this.c = Math.exp((d3 * Math.log(this.c)) + ((1.0d - d3) * Math.log(d)));
        } else {
            this.c = d;
        }
        this.d++;
    }

    public double a() {
        return this.c;
    }
}
