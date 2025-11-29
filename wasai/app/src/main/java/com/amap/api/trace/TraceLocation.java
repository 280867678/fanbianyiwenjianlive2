package com.amap.api.trace;

/* loaded from: classes.dex */
public class TraceLocation {

    /* renamed from: a */
    private double f12331a;

    /* renamed from: b */
    private double f12332b;

    /* renamed from: c */
    private float f12333c;

    /* renamed from: d */
    private float f12334d;

    /* renamed from: e */
    private long f12335e;

    public TraceLocation(double d, double d2, float f, float f2, long j) {
        this.f12331a = m12654a(d);
        this.f12332b = m12654a(d2);
        this.f12333c = (int) ((f * 3600.0f) / 1000.0f);
        this.f12334d = (int) f2;
        this.f12335e = j;
    }

    public TraceLocation() {
    }

    public double getLatitude() {
        return this.f12331a;
    }

    public void setLatitude(double d) {
        this.f12331a = m12654a(d);
    }

    public double getLongitude() {
        return this.f12332b;
    }

    public void setLongitude(double d) {
        this.f12332b = m12654a(d);
    }

    public float getSpeed() {
        return this.f12333c;
    }

    public void setSpeed(float f) {
        this.f12333c = (int) ((f * 3600.0f) / 1000.0f);
    }

    public float getBearing() {
        return this.f12334d;
    }

    public void setBearing(float f) {
        this.f12334d = (int) f;
    }

    public long getTime() {
        return this.f12335e;
    }

    public void setTime(long j) {
        this.f12335e = j;
    }

    /* renamed from: a */
    private static double m12654a(double d) {
        return Math.round(d * 1000000.0d) / 1000000.0d;
    }

    public TraceLocation copy() {
        TraceLocation traceLocation = new TraceLocation();
        traceLocation.f12334d = this.f12334d;
        traceLocation.f12331a = this.f12331a;
        traceLocation.f12332b = this.f12332b;
        traceLocation.f12333c = this.f12333c;
        traceLocation.f12335e = this.f12335e;
        return traceLocation;
    }

    public String toString() {
        return this.f12331a + ",longtitude " + this.f12332b + ",speed " + this.f12333c + ",bearing " + this.f12334d + ",time " + this.f12335e;
    }
}
