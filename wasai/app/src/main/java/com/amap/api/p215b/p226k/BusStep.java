package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.c */
/* loaded from: classes.dex */
public class BusStep implements Parcelable {
    public static final Parcelable.Creator<BusStep> CREATOR = new Parcelable.Creator<BusStep>() { // from class: com.amap.api.b.k.c.1
        /* renamed from: a */
        public BusStep[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public BusStep createFromParcel(Parcel parcel) {
            return new BusStep(parcel);
        }
    };

    /* renamed from: a */
    private RouteBusWalkItem f11640a;

    /* renamed from: b */
    private List<RouteBusLineItem> f11641b;

    /* renamed from: c */
    private Doorway f11642c;

    /* renamed from: d */
    private Doorway f11643d;

    /* renamed from: e */
    private RouteRailwayItem f11644e;

    /* renamed from: f */
    private TaxiItem f11645f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f11640a, i);
        parcel.writeTypedList(this.f11641b);
        parcel.writeParcelable(this.f11642c, i);
        parcel.writeParcelable(this.f11643d, i);
        parcel.writeParcelable(this.f11644e, i);
        parcel.writeParcelable(this.f11645f, i);
    }

    public BusStep(Parcel parcel) {
        this.f11641b = new ArrayList();
        this.f11640a = (RouteBusWalkItem) parcel.readParcelable(RouteBusWalkItem.class.getClassLoader());
        this.f11641b = parcel.createTypedArrayList(RouteBusLineItem.CREATOR);
        this.f11642c = (Doorway) parcel.readParcelable(Doorway.class.getClassLoader());
        this.f11643d = (Doorway) parcel.readParcelable(Doorway.class.getClassLoader());
        this.f11644e = (RouteRailwayItem) parcel.readParcelable(RouteRailwayItem.class.getClassLoader());
        this.f11645f = (TaxiItem) parcel.readParcelable(TaxiItem.class.getClassLoader());
    }

    public BusStep() {
        this.f11641b = new ArrayList();
    }
}
