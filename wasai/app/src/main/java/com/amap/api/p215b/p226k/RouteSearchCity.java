package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.x */
/* loaded from: classes.dex */
public class RouteSearchCity extends SearchCity implements Parcelable {
    public static final Parcelable.Creator<RouteSearchCity> CREATOR = new Parcelable.Creator<RouteSearchCity>() { // from class: com.amap.api.b.k.x.1
        /* renamed from: a */
        public RouteSearchCity[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public RouteSearchCity createFromParcel(Parcel parcel) {
            return new RouteSearchCity(parcel);
        }
    };

    /* renamed from: a */
    List<District> f11746a;

    @Override // com.amap.api.p215b.p226k.SearchCity, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p226k.SearchCity, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f11746a);
    }

    public RouteSearchCity(Parcel parcel) {
        super(parcel);
        this.f11746a = new ArrayList();
        this.f11746a = parcel.createTypedArrayList(District.CREATOR);
    }

    public RouteSearchCity() {
        this.f11746a = new ArrayList();
    }
}
