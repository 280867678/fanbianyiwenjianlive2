package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;

/* renamed from: com.amap.api.b.k.v */
/* loaded from: classes.dex */
public class RouteResult implements Parcelable {
    public static final Parcelable.Creator<RouteResult> CREATOR = new Parcelable.Creator<RouteResult>() { // from class: com.amap.api.b.k.v.1
        /* renamed from: a */
        public RouteResult createFromParcel(Parcel parcel) {
            return new RouteResult(parcel);
        }

        /* renamed from: a */
        public RouteResult[] newArray(int i) {
            return new RouteResult[i];
        }
    };

    /* renamed from: a */
    private LatLonPoint f11723a;

    /* renamed from: b */
    private LatLonPoint f11724b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f11723a, i);
        parcel.writeParcelable(this.f11724b, i);
    }

    public RouteResult(Parcel parcel) {
        this.f11723a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f11724b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public RouteResult() {
    }
}
