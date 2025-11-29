package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;

/* renamed from: com.amap.api.b.k.h */
/* loaded from: classes.dex */
public class Doorway implements Parcelable {
    public static final Parcelable.Creator<Doorway> CREATOR = new Parcelable.Creator<Doorway>() { // from class: com.amap.api.b.k.h.1
        /* renamed from: a */
        public Doorway[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public Doorway createFromParcel(Parcel parcel) {
            return new Doorway(parcel);
        }
    };

    /* renamed from: a */
    private String f11658a;

    /* renamed from: b */
    private LatLonPoint f11659b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11658a);
        parcel.writeParcelable(this.f11659b, i);
    }

    public Doorway(Parcel parcel) {
        this.f11658a = parcel.readString();
        this.f11659b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public Doorway() {
    }
}
