package com.coloros.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;

public class Feature implements Parcelable {
    public static final Parcelable.Creator<Feature> CREATOR = new Parcelable.Creator<Feature>() {
        /* class com.coloros.ocs.base.common.Feature.C12091 */

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Feature[] newArray(int i) {
            return new Feature[i];
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Feature createFromParcel(Parcel parcel) {
            return new Feature(parcel);
        }
    };

    /* renamed from: a */
    private String f1258a;

    /* renamed from: b */
    private long f1259b;

    public int describeContents() {
        return 0;
    }

    protected Feature(Parcel parcel) {
        this.f1258a = parcel.readString();
        this.f1259b = parcel.readLong();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1258a);
        parcel.writeLong(this.f1259b);
    }
}
