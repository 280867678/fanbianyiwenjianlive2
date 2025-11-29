package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.k.g */
/* loaded from: classes.dex */
public class District implements Parcelable {
    public static final Parcelable.Creator<District> CREATOR = new Parcelable.Creator<District>() { // from class: com.amap.api.b.k.g.1
        /* renamed from: a */
        public District[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public District createFromParcel(Parcel parcel) {
            return new District(parcel);
        }
    };

    /* renamed from: a */
    private String f11656a;

    /* renamed from: b */
    private String f11657b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11656a);
        parcel.writeString(this.f11657b);
    }

    public District(Parcel parcel) {
        this.f11656a = parcel.readString();
        this.f11657b = parcel.readString();
    }

    public District() {
    }
}
