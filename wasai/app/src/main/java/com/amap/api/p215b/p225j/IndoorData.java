package com.amap.api.p215b.p225j;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.j.a */
/* loaded from: classes.dex */
public class IndoorData implements Parcelable {
    public static final Parcelable.Creator<IndoorData> CREATOR = new Parcelable.Creator<IndoorData>() { // from class: com.amap.api.b.j.a.1
        /* renamed from: a */
        public IndoorData createFromParcel(Parcel parcel) {
            return new IndoorData(parcel);
        }

        /* renamed from: a */
        public IndoorData[] newArray(int i) {
            return new IndoorData[i];
        }
    };

    /* renamed from: a */
    private String f11551a;

    /* renamed from: b */
    private int f11552b;

    /* renamed from: c */
    private String f11553c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IndoorData(String str, int i, String str2) {
        this.f11551a = str;
        this.f11552b = i;
        this.f11553c = str2;
    }

    protected IndoorData(Parcel parcel) {
        this.f11551a = parcel.readString();
        this.f11552b = parcel.readInt();
        this.f11553c = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11551a);
        parcel.writeInt(this.f11552b);
        parcel.writeString(this.f11553c);
    }
}
