package com.amap.api.p215b.p218c;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.c.b */
/* loaded from: classes.dex */
public class CloudItemDetail extends CloudItem implements Parcelable {
    public static final Parcelable.Creator<CloudItemDetail> CREATOR = new Parcelable.Creator<CloudItemDetail>() { // from class: com.amap.api.b.c.b.1
        /* renamed from: a */
        public CloudItemDetail createFromParcel(Parcel parcel) {
            return new CloudItemDetail(parcel);
        }

        /* renamed from: a */
        public CloudItemDetail[] newArray(int i) {
            return new CloudItemDetail[i];
        }
    };

    @Override // com.amap.api.p215b.p218c.CloudItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected CloudItemDetail(Parcel parcel) {
        super(parcel);
    }

    @Override // com.amap.api.p215b.p218c.CloudItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }
}
