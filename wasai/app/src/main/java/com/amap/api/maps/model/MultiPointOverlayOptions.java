package com.amap.api.maps.model;

/* loaded from: classes.dex */
public class MultiPointOverlayOptions {

    /* renamed from: a */
    private BitmapDescriptor f12096a;

    /* renamed from: b */
    private float f12097b = 0.5f;

    /* renamed from: c */
    private float f12098c = 0.5f;

    public MultiPointOverlayOptions anchor(float f, float f2) {
        this.f12097b = f;
        this.f12098c = f2;
        return this;
    }

    public float getAnchorU() {
        return this.f12097b;
    }

    public float getAnchorV() {
        return this.f12098c;
    }

    public MultiPointOverlayOptions icon(BitmapDescriptor bitmapDescriptor) {
        this.f12096a = bitmapDescriptor;
        return this;
    }

    public BitmapDescriptor getIcon() {
        return this.f12096a;
    }
}
