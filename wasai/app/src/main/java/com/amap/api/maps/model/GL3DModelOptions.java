package com.amap.api.maps.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class GL3DModelOptions {

    /* renamed from: a */
    private float f12020a;

    /* renamed from: b */
    private LatLng f12021b;

    /* renamed from: c */
    private List<Float> f12022c = new ArrayList();

    /* renamed from: d */
    private List<Float> f12023d = new ArrayList();

    /* renamed from: e */
    private BitmapDescriptor f12024e;

    /* renamed from: f */
    private int f12025f;

    public GL3DModelOptions textureDrawable(BitmapDescriptor bitmapDescriptor) {
        this.f12024e = bitmapDescriptor;
        return this;
    }

    public GL3DModelOptions vertexData(List<Float> list, List<Float> list2) {
        this.f12022c = list;
        this.f12023d = list2;
        return this;
    }

    public GL3DModelOptions position(LatLng latLng) {
        this.f12021b = latLng;
        return this;
    }

    public GL3DModelOptions angle(float f) {
        this.f12020a = f;
        return this;
    }

    public List<Float> getVertext() {
        return this.f12022c;
    }

    public List<Float> getTextrue() {
        return this.f12023d;
    }

    public float getAngle() {
        return this.f12020a;
    }

    public LatLng getLatLng() {
        return this.f12021b;
    }

    public BitmapDescriptor getBitmapDescriptor() {
        return this.f12024e;
    }

    public GL3DModelOptions setModelFixedLength(int i) {
        this.f12025f = i;
        return this;
    }

    public int getModelFixedLength() {
        return this.f12025f;
    }
}
