package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.ae */
/* loaded from: classes.dex */
public class WalkPath extends Path implements Parcelable {
    public static final Parcelable.Creator<WalkPath> CREATOR = new Parcelable.Creator<WalkPath>() { // from class: com.amap.api.b.k.ae.1
        /* renamed from: a */
        public WalkPath[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public WalkPath createFromParcel(Parcel parcel) {
            return new WalkPath(parcel);
        }
    };

    /* renamed from: a */
    private List<WalkStep> f11626a;

    @Override // com.amap.api.p215b.p226k.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p226k.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f11626a);
    }

    public WalkPath(Parcel parcel) {
        super(parcel);
        this.f11626a = new ArrayList();
        this.f11626a = parcel.createTypedArrayList(WalkStep.CREATOR);
    }

    public WalkPath() {
        this.f11626a = new ArrayList();
    }
}
