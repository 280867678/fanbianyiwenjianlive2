package com.amap.api.p215b.p219d;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.d.b */
/* loaded from: classes.dex */
public class LatLonPoint implements Parcelable {
    public static final Parcelable.Creator<LatLonPoint> CREATOR = new Parcelable.Creator<LatLonPoint>() { // from class: com.amap.api.b.d.b.1
        /* renamed from: a */
        public LatLonPoint createFromParcel(Parcel parcel) {
            return new LatLonPoint(parcel);
        }

        /* renamed from: a */
        public LatLonPoint[] newArray(int i) {
            return new LatLonPoint[i];
        }
    };

    /* renamed from: a */
    private double f11480a;

    /* renamed from: b */
    private double f11481b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonPoint(double d, double d2) {
        this.f11480a = d;
        this.f11481b = d2;
    }

    /* renamed from: a */
    public double m13040a() {
        return this.f11481b;
    }

    /* renamed from: b */
    public double m13039b() {
        return this.f11480a;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f11480a);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f11481b);
        return ((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LatLonPoint bVar = (LatLonPoint) obj;
        return Double.doubleToLongBits(this.f11480a) == Double.doubleToLongBits(bVar.f11480a) && Double.doubleToLongBits(this.f11481b) == Double.doubleToLongBits(bVar.f11481b);
    }

    public String toString() {
        return "" + this.f11480a + "," + this.f11481b;
    }

    protected LatLonPoint(Parcel parcel) {
        this.f11480a = parcel.readDouble();
        this.f11481b = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.f11480a);
        parcel.writeDouble(this.f11481b);
    }
}
