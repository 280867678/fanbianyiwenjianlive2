package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: com.amap.api.b.k.e */
/* loaded from: classes.dex */
public class DistanceResult implements Parcelable {
    public static final Parcelable.Creator<DistanceResult> CREATOR = new Parcelable.Creator<DistanceResult>() { // from class: com.amap.api.b.k.e.1
        /* renamed from: a */
        public DistanceResult createFromParcel(Parcel parcel) {
            return new DistanceResult(parcel);
        }

        /* renamed from: a */
        public DistanceResult[] newArray(int i) {
            return new DistanceResult[i];
        }
    };

    /* renamed from: a */
    private List<DistanceItem> f11655a;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DistanceResult() {
        this.f11655a = null;
    }

    protected DistanceResult(Parcel parcel) {
        this.f11655a = null;
        this.f11655a = parcel.createTypedArrayList(DistanceItem.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f11655a);
    }
}
