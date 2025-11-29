package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.p */
/* loaded from: classes.dex */
public class RidePath extends Path implements Parcelable {
    public static final Parcelable.Creator<RidePath> CREATOR = new Parcelable.Creator<RidePath>() { // from class: com.amap.api.b.k.p.1
        /* renamed from: a */
        public RidePath[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public RidePath createFromParcel(Parcel parcel) {
            return new RidePath(parcel);
        }
    };

    /* renamed from: a */
    private List<RideStep> f11695a;

    @Override // com.amap.api.p215b.p226k.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p226k.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f11695a);
    }

    public RidePath(Parcel parcel) {
        super(parcel);
        this.f11695a = new ArrayList();
        this.f11695a = parcel.createTypedArrayList(RideStep.CREATOR);
    }

    public RidePath() {
        this.f11695a = new ArrayList();
    }
}
