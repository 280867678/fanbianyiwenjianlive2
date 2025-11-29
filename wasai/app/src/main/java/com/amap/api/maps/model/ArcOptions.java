package com.amap.api.maps.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class ArcOptions implements Parcelable {
    public static final ArcOptionsCreator CREATOR = new ArcOptionsCreator();

    /* renamed from: a */
    String f11980a;

    /* renamed from: b */
    private LatLng f11981b;

    /* renamed from: c */
    private LatLng f11982c;

    /* renamed from: d */
    private LatLng f11983d;

    /* renamed from: e */
    private float f11984e = 10.0f;

    /* renamed from: f */
    private int f11985f = -16777216;

    /* renamed from: g */
    private float f11986g = 0.0f;

    /* renamed from: h */
    private boolean f11987h = true;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        LatLng latLng = this.f11981b;
        if (latLng != null) {
            bundle.putDouble("startlat", latLng.latitude);
            bundle.putDouble("startlng", this.f11981b.longitude);
        }
        LatLng latLng2 = this.f11982c;
        if (latLng2 != null) {
            bundle.putDouble("passedlat", latLng2.latitude);
            bundle.putDouble("passedlng", this.f11982c.longitude);
        }
        LatLng latLng3 = this.f11983d;
        if (latLng3 != null) {
            bundle.putDouble("endlat", latLng3.latitude);
            bundle.putDouble("endlng", this.f11983d.longitude);
        }
        parcel.writeBundle(bundle);
        parcel.writeFloat(this.f11984e);
        parcel.writeInt(this.f11985f);
        parcel.writeFloat(this.f11986g);
        parcel.writeByte(this.f11987h ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f11980a);
    }

    public ArcOptions point(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        this.f11981b = latLng;
        this.f11982c = latLng2;
        this.f11983d = latLng3;
        return this;
    }

    public ArcOptions strokeWidth(float f) {
        this.f11984e = f;
        return this;
    }

    public ArcOptions strokeColor(int i) {
        this.f11985f = i;
        return this;
    }

    public ArcOptions zIndex(float f) {
        this.f11986g = f;
        return this;
    }

    public ArcOptions visible(boolean z) {
        this.f11987h = z;
        return this;
    }

    public float getStrokeWidth() {
        return this.f11984e;
    }

    public int getStrokeColor() {
        return this.f11985f;
    }

    public float getZIndex() {
        return this.f11986g;
    }

    public boolean isVisible() {
        return this.f11987h;
    }

    public LatLng getStart() {
        return this.f11981b;
    }

    public LatLng getPassed() {
        return this.f11982c;
    }

    public LatLng getEnd() {
        return this.f11983d;
    }
}
