package com.coloros.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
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
    private String f11801a;

    /* renamed from: b */
    private long f11802b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Feature(String str, long j) {
        this.f11801a = str;
        this.f11802b = j;
    }

    protected Feature(Parcel parcel) {
        this.f11801a = parcel.readString();
        this.f11802b = parcel.readLong();
    }

    /* renamed from: a */
    public String m57036a() {
        return this.f11801a;
    }

    /* renamed from: b */
    public long m57035b() {
        long j = this.f11802b;
        if (j == -1) {
            return -1L;
        }
        return j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11801a);
        parcel.writeLong(this.f11802b);
    }
}
