package com.amap.api.maps.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CircleHoleOptions extends BaseHoleOptions implements Parcelable {
    public static final Parcelable.Creator<CircleHoleOptions> CREATOR = new Parcelable.Creator<CircleHoleOptions>() { // from class: com.amap.api.maps.model.CircleHoleOptions.1
        /* renamed from: a */
        public CircleHoleOptions createFromParcel(Parcel parcel) {
            return new CircleHoleOptions(parcel);
        }

        /* renamed from: a */
        public CircleHoleOptions[] newArray(int i) {
            return new CircleHoleOptions[i];
        }
    };

    /* renamed from: a */
    private LatLng f12004a;

    /* renamed from: b */
    private double f12005b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CircleHoleOptions() {
        this.f12004a = null;
        this.f12005b = 0.0d;
    }

    public CircleHoleOptions center(LatLng latLng) {
        this.f12004a = latLng;
        return this;
    }

    public CircleHoleOptions radius(double d) {
        this.f12005b = d;
        return this;
    }

    public LatLng getCenter() {
        return this.f12004a;
    }

    public double getRadius() {
        return this.f12005b;
    }

    protected CircleHoleOptions(Parcel parcel) {
        this.f12004a = null;
        this.f12005b = 0.0d;
        Bundle readBundle = parcel.readBundle();
        this.f12004a = new LatLng(readBundle.getDouble("lat"), readBundle.getDouble("lng"));
        this.f12005b = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        LatLng latLng = this.f12004a;
        if (latLng != null) {
            bundle.putDouble("lat", latLng.latitude);
            bundle.putDouble("lng", this.f12004a.longitude);
        }
        parcel.writeBundle(bundle);
        parcel.writeDouble(this.f12005b);
    }
}
