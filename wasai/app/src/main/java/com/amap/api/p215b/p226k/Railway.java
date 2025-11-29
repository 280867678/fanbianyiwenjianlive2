package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.k.m */
/* loaded from: classes.dex */
public class Railway implements Parcelable {
    public static final Parcelable.Creator<Railway> CREATOR = new Parcelable.Creator<Railway>() { // from class: com.amap.api.b.k.m.1
        /* renamed from: a */
        public Railway createFromParcel(Parcel parcel) {
            return new Railway(parcel);
        }

        /* renamed from: a */
        public Railway[] newArray(int i) {
            return new Railway[i];
        }
    };

    /* renamed from: a */
    private String f11683a;

    /* renamed from: b */
    private String f11684b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Railway() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11683a);
        parcel.writeString(this.f11684b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Railway(Parcel parcel) {
        this.f11683a = parcel.readString();
        this.f11684b = parcel.readString();
    }
}
