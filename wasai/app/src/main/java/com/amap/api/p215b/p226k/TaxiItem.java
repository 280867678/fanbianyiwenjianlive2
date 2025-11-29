package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;

/* renamed from: com.amap.api.b.k.aa */
/* loaded from: classes.dex */
public class TaxiItem implements Parcelable {
    public static final Parcelable.Creator<TaxiItem> CREATOR = new Parcelable.Creator<TaxiItem>() { // from class: com.amap.api.b.k.aa.1
        /* renamed from: a */
        public TaxiItem createFromParcel(Parcel parcel) {
            return new TaxiItem(parcel);
        }

        /* renamed from: a */
        public TaxiItem[] newArray(int i) {
            return new TaxiItem[i];
        }
    };

    /* renamed from: a */
    private LatLonPoint f11596a;

    /* renamed from: b */
    private LatLonPoint f11597b;

    /* renamed from: c */
    private float f11598c;

    /* renamed from: d */
    private float f11599d;

    /* renamed from: e */
    private String f11600e;

    /* renamed from: f */
    private String f11601f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TaxiItem() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f11596a, i);
        parcel.writeParcelable(this.f11597b, i);
        parcel.writeFloat(this.f11598c);
        parcel.writeFloat(this.f11599d);
        parcel.writeString(this.f11600e);
        parcel.writeString(this.f11601f);
    }

    protected TaxiItem(Parcel parcel) {
        this.f11596a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f11597b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f11598c = parcel.readFloat();
        this.f11599d = parcel.readFloat();
        this.f11600e = parcel.readString();
        this.f11601f = parcel.readString();
    }
}
