package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.k.l */
/* loaded from: classes.dex */
public class Path implements Parcelable {
    public static final Parcelable.Creator<Path> CREATOR = new Parcelable.Creator<Path>() { // from class: com.amap.api.b.k.l.1
        /* renamed from: a */
        public Path[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public Path createFromParcel(Parcel parcel) {
            return new Path(parcel);
        }
    };

    /* renamed from: a */
    private float f11681a;

    /* renamed from: b */
    private long f11682b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f11681a);
        parcel.writeLong(this.f11682b);
    }

    public Path(Parcel parcel) {
        this.f11681a = parcel.readFloat();
        this.f11682b = parcel.readLong();
    }

    public Path() {
    }
}
