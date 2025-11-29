package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.k.y */
/* loaded from: classes.dex */
public class SearchCity implements Parcelable {
    public static final Parcelable.Creator<SearchCity> CREATOR = new Parcelable.Creator<SearchCity>() { // from class: com.amap.api.b.k.y.1
        /* renamed from: a */
        public SearchCity[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public SearchCity createFromParcel(Parcel parcel) {
            return new SearchCity(parcel);
        }
    };

    /* renamed from: a */
    private String f11747a;

    /* renamed from: b */
    private String f11748b;

    /* renamed from: c */
    private String f11749c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11747a);
        parcel.writeString(this.f11748b);
        parcel.writeString(this.f11749c);
    }

    public SearchCity(Parcel parcel) {
        this.f11747a = parcel.readString();
        this.f11748b = parcel.readString();
        this.f11749c = parcel.readString();
    }

    public SearchCity() {
    }
}
