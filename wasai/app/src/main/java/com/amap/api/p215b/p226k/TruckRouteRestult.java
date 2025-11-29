package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.List;

/* renamed from: com.amap.api.b.k.ac */
/* loaded from: classes.dex */
public class TruckRouteRestult implements Parcelable {
    public static final Parcelable.Creator<TruckRouteRestult> CREATOR = new Parcelable.Creator<TruckRouteRestult>() { // from class: com.amap.api.b.k.ac.1
        /* renamed from: a */
        public TruckRouteRestult createFromParcel(Parcel parcel) {
            return new TruckRouteRestult(parcel);
        }

        /* renamed from: a */
        public TruckRouteRestult[] newArray(int i) {
            return new TruckRouteRestult[i];
        }
    };

    /* renamed from: a */
    private List<TruckPath> f11610a;

    /* renamed from: b */
    private LatLonPoint f11611b;

    /* renamed from: c */
    private LatLonPoint f11612c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TruckRouteRestult() {
    }

    protected TruckRouteRestult(Parcel parcel) {
        this.f11610a = parcel.createTypedArrayList(TruckPath.CREATOR);
        this.f11611b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f11612c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f11610a);
        parcel.writeParcelable(this.f11611b, i);
        parcel.writeParcelable(this.f11612c, i);
    }
}
