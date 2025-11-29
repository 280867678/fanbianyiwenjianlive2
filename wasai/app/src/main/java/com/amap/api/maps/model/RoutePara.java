package com.amap.api.maps.model;

/* loaded from: classes.dex */
public class RoutePara {

    /* renamed from: a */
    private int f12165a = 0;

    /* renamed from: b */
    private int f12166b = 0;

    /* renamed from: c */
    private LatLng f12167c;

    /* renamed from: d */
    private LatLng f12168d;

    /* renamed from: e */
    private String f12169e;

    /* renamed from: f */
    private String f12170f;

    public int getDrivingRouteStyle() {
        return this.f12165a;
    }

    public void setDrivingRouteStyle(int i) {
        if (i >= 0 && i < 9) {
            this.f12165a = i;
        }
    }

    public int getTransitRouteStyle() {
        return this.f12166b;
    }

    public void setTransitRouteStyle(int i) {
        if (i >= 0 && i < 6) {
            this.f12166b = i;
        }
    }

    public LatLng getStartPoint() {
        return this.f12167c;
    }

    public void setStartPoint(LatLng latLng) {
        this.f12167c = latLng;
    }

    public LatLng getEndPoint() {
        return this.f12168d;
    }

    public void setEndPoint(LatLng latLng) {
        this.f12168d = latLng;
    }

    public String getEndName() {
        return this.f12170f;
    }

    public void setEndName(String str) {
        this.f12170f = str;
    }

    public String getStartName() {
        return this.f12169e;
    }

    public void setStartName(String str) {
        this.f12169e = str;
    }
}
