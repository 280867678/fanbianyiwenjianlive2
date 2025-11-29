package com.coloros.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class Feature implements Parcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new C0883a();

    /* renamed from: b */
    public String f1503b;

    /* renamed from: c */
    public long f1504c;

    /* renamed from: com.coloros.ocs.base.common.Feature$a */
    /* loaded from: classes.dex */
    public static class C0883a implements Parcelable.Creator<Feature> {
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Feature createFromParcel(Parcel parcel) {
            return new Feature(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Feature[] newArray(int i) {
            return new Feature[i];
        }
    }

    public Feature(Parcel parcel) {
        this.f1503b = parcel.readString();
        this.f1504c = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1503b);
        parcel.writeLong(this.f1504c);
    }
}
