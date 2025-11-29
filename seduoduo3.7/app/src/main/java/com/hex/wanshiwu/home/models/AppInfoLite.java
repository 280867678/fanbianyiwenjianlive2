package com.hex.wanshiwu.home.models;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class AppInfoLite implements Parcelable {
    public static final Parcelable.Creator<AppInfoLite> CREATOR = new Parcelable.Creator<AppInfoLite>() { // from class: com.hex.wanshiwu.home.models.AppInfoLite.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppInfoLite createFromParcel(Parcel parcel) {
            return new AppInfoLite(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppInfoLite[] newArray(int i) {
            return new AppInfoLite[i];
        }
    };

    /* renamed from: a */
    public String f28631a;

    /* renamed from: b */
    public String f28632b;

    /* renamed from: c */
    public boolean f28633c;

    /* renamed from: d */
    public boolean f28634d;

    public AppInfoLite(String str, String str2, boolean z, boolean z2) {
        this.f28631a = str;
        this.f28632b = str2;
        this.f28633c = z;
        this.f28634d = z2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f28631a);
        parcel.writeString(this.f28632b);
        parcel.writeByte(this.f28633c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f28634d ? (byte) 1 : (byte) 0);
    }

    public AppInfoLite(Parcel parcel) {
        this.f28631a = parcel.readString();
        this.f28632b = parcel.readString();
        boolean z = true;
        this.f28633c = parcel.readByte() != 0;
        this.f28634d = parcel.readByte() == 0 ? false : z;
    }
}
