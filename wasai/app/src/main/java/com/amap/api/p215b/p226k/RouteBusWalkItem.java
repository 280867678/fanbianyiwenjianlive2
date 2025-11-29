package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;

/* renamed from: com.amap.api.b.k.t */
/* loaded from: classes.dex */
public class RouteBusWalkItem extends WalkPath implements Parcelable {
    public static final Parcelable.Creator<RouteBusWalkItem> CREATOR = new Parcelable.Creator<RouteBusWalkItem>() { // from class: com.amap.api.b.k.t.1
        /* renamed from: a */
        public RouteBusWalkItem[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public RouteBusWalkItem createFromParcel(Parcel parcel) {
            return new RouteBusWalkItem(parcel);
        }
    };

    /* renamed from: a */
    private LatLonPoint f11712a;

    /* renamed from: b */
    private LatLonPoint f11713b;

    @Override // com.amap.api.p215b.p226k.WalkPath, com.amap.api.p215b.p226k.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p226k.WalkPath, com.amap.api.p215b.p226k.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.f11712a, i);
        parcel.writeParcelable(this.f11713b, i);
    }

    public RouteBusWalkItem(Parcel parcel) {
        super(parcel);
        this.f11712a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f11713b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public RouteBusWalkItem() {
    }
}
