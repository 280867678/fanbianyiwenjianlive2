package com.coloros.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public class Feature implements Parcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new Parcelable.Creator<Feature>() { // from class: com.coloros.ocs.base.common.Feature.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Feature[] newArray(int i) {
            return new Feature[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Feature createFromParcel(Parcel parcel) {
            return new Feature(parcel);
        }
    };

    /* renamed from: a */
    private String f943a;

    /* renamed from: b */
    private long f944b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Feature(String str, long j) {
        this.f943a = str;
        this.f944b = j;
    }

    protected Feature(Parcel parcel) {
        this.f943a = parcel.readString();
        this.f944b = parcel.readLong();
    }

    public String getName() {
        return this.f943a;
    }

    public long getVersion() {
        long j = this.f944b;
        if (j == -1) {
            return -1L;
        }
        return j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f943a);
        parcel.writeLong(this.f944b);
    }
}
