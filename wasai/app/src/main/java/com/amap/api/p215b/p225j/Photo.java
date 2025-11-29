package com.amap.api.p215b.p225j;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.j.b */
/* loaded from: classes.dex */
public final class Photo implements Parcelable {
    public static final Parcelable.Creator<Photo> CREATOR = new Parcelable.Creator<Photo>() { // from class: com.amap.api.b.j.b.1
        /* renamed from: a */
        public Photo[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public Photo createFromParcel(Parcel parcel) {
            return new Photo(parcel);
        }
    };

    /* renamed from: a */
    private String f11554a;

    /* renamed from: b */
    private String f11555b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Photo() {
    }

    /* renamed from: a */
    public void m12956a(String str) {
        this.f11554a = str;
    }

    /* renamed from: b */
    public void m12955b(String str) {
        this.f11555b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11554a);
        parcel.writeString(this.f11555b);
    }

    public Photo(Parcel parcel) {
        this.f11554a = parcel.readString();
        this.f11555b = parcel.readString();
    }
}
