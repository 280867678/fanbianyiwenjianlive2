package com.bytedance.sdk.openadsdk;

/* loaded from: classes7.dex */
public class TTLocation implements LocationProvider {

    /* renamed from: a  reason: collision with root package name */
    private double f1054a;

    /* renamed from: b  reason: collision with root package name */
    private double f1055b;

    public TTLocation(double d, double d2) {
        this.f1054a = 0.0d;
        this.f1055b = 0.0d;
        this.f1054a = d;
        this.f1055b = d2;
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLatitude() {
        return this.f1054a;
    }

    public void setLatitude(double d) {
        this.f1054a = d;
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLongitude() {
        return this.f1055b;
    }

    public void setLongitude(double d) {
        this.f1055b = d;
    }
}
