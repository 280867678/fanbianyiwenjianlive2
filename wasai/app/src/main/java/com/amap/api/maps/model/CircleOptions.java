package com.amap.api.maps.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class CircleOptions implements Parcelable {
    public static final CircleOptionsCreator CREATOR = new CircleOptionsCreator();

    /* renamed from: a */
    String f12006a;

    /* renamed from: b */
    private LatLng f12007b = null;

    /* renamed from: c */
    private double f12008c = 0.0d;

    /* renamed from: d */
    private float f12009d = 10.0f;

    /* renamed from: e */
    private int f12010e = -16777216;

    /* renamed from: f */
    private int f12011f = 0;

    /* renamed from: g */
    private float f12012g = 0.0f;

    /* renamed from: h */
    private boolean f12013h = true;

    /* renamed from: j */
    private int f12015j = -1;

    /* renamed from: i */
    private List<BaseHoleOptions> f12014i = new ArrayList();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        LatLng latLng = this.f12007b;
        if (latLng != null) {
            bundle.putDouble("lat", latLng.latitude);
            bundle.putDouble("lng", this.f12007b.longitude);
        }
        parcel.writeBundle(bundle);
        parcel.writeDouble(this.f12008c);
        parcel.writeFloat(this.f12009d);
        parcel.writeInt(this.f12010e);
        parcel.writeInt(this.f12011f);
        parcel.writeFloat(this.f12012g);
        parcel.writeByte(this.f12013h ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f12006a);
        parcel.writeList(this.f12014i);
        parcel.writeInt(this.f12015j);
    }

    public CircleOptions center(LatLng latLng) {
        this.f12007b = latLng;
        return this;
    }

    public CircleOptions radius(double d) {
        this.f12008c = d;
        return this;
    }

    public CircleOptions strokeWidth(float f) {
        this.f12009d = f;
        return this;
    }

    public CircleOptions strokeColor(int i) {
        this.f12010e = i;
        return this;
    }

    public CircleOptions fillColor(int i) {
        this.f12011f = i;
        return this;
    }

    public CircleOptions zIndex(float f) {
        this.f12012g = f;
        return this;
    }

    public CircleOptions visible(boolean z) {
        this.f12013h = z;
        return this;
    }

    public LatLng getCenter() {
        return this.f12007b;
    }

    public double getRadius() {
        return this.f12008c;
    }

    public float getStrokeWidth() {
        return this.f12009d;
    }

    public int getStrokeColor() {
        return this.f12010e;
    }

    public int getFillColor() {
        return this.f12011f;
    }

    public float getZIndex() {
        return this.f12012g;
    }

    public boolean isVisible() {
        return this.f12013h;
    }

    public CircleOptions addHoles(BaseHoleOptions... baseHoleOptionsArr) {
        try {
            this.f12014i.addAll(Arrays.asList(baseHoleOptionsArr));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    public CircleOptions addHoles(Iterable<BaseHoleOptions> iterable) {
        try {
            for (BaseHoleOptions baseHoleOptions : iterable) {
                this.f12014i.add(baseHoleOptions);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    public List<BaseHoleOptions> getHoleOptions() {
        return this.f12014i;
    }

    public CircleOptions setStrokeDottedLineType(int i) {
        this.f12015j = i;
        return this;
    }

    public int getStrokeDottedLineType() {
        return this.f12015j;
    }
}
