package com.amap.api.maps.model;

import com.amap.api.p213a.p214a.C2044en;
import com.autonavi.amap.mapcore.DPoint;

/* loaded from: classes.dex */
public class WeightedLatLng {
    public static final double DEFAULT_INTENSITY = 1.0d;

    /* renamed from: a */
    private DPoint f12200a;
    public final double intensity;
    public final LatLng latLng;

    public WeightedLatLng(LatLng latLng, double d) {
        if (latLng != null) {
            this.latLng = latLng;
            this.f12200a = C2044en.m15422a(latLng);
            if (d >= 0.0d) {
                this.intensity = d;
            } else {
                this.intensity = 1.0d;
            }
        } else {
            throw new IllegalArgumentException("latLng can not null");
        }
    }

    public WeightedLatLng(LatLng latLng) {
        this(latLng, 1.0d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DPoint getPoint() {
        return this.f12200a;
    }
}
