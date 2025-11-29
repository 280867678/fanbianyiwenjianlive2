package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.u */
/* loaded from: classes.dex */
public class RouteRailwayItem extends Railway implements Parcelable {
    public static final Parcelable.Creator<RouteRailwayItem> CREATOR = new Parcelable.Creator<RouteRailwayItem>() { // from class: com.amap.api.b.k.u.1
        /* renamed from: a */
        public RouteRailwayItem createFromParcel(Parcel parcel) {
            return new RouteRailwayItem(parcel);
        }

        /* renamed from: a */
        public RouteRailwayItem[] newArray(int i) {
            return new RouteRailwayItem[i];
        }
    };

    /* renamed from: a */
    private String f11714a;

    /* renamed from: b */
    private String f11715b;

    /* renamed from: c */
    private float f11716c;

    /* renamed from: d */
    private String f11717d;

    /* renamed from: e */
    private RailwayStationItem f11718e;

    /* renamed from: f */
    private RailwayStationItem f11719f;

    /* renamed from: g */
    private List<RailwayStationItem> f11720g;

    /* renamed from: h */
    private List<Railway> f11721h;

    /* renamed from: i */
    private List<RailwaySpace> f11722i;

    @Override // com.amap.api.p215b.p226k.Railway, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteRailwayItem() {
        this.f11720g = new ArrayList();
        this.f11721h = new ArrayList();
        this.f11722i = new ArrayList();
    }

    protected RouteRailwayItem(Parcel parcel) {
        super(parcel);
        this.f11720g = new ArrayList();
        this.f11721h = new ArrayList();
        this.f11722i = new ArrayList();
        this.f11714a = parcel.readString();
        this.f11715b = parcel.readString();
        this.f11716c = parcel.readFloat();
        this.f11717d = parcel.readString();
        this.f11718e = (RailwayStationItem) parcel.readParcelable(RailwayStationItem.class.getClassLoader());
        this.f11719f = (RailwayStationItem) parcel.readParcelable(RailwayStationItem.class.getClassLoader());
        this.f11720g = parcel.createTypedArrayList(RailwayStationItem.CREATOR);
        this.f11721h = parcel.createTypedArrayList(Railway.CREATOR);
        this.f11722i = parcel.createTypedArrayList(RailwaySpace.CREATOR);
    }

    @Override // com.amap.api.p215b.p226k.Railway, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f11714a);
        parcel.writeString(this.f11715b);
        parcel.writeFloat(this.f11716c);
        parcel.writeString(this.f11717d);
        parcel.writeParcelable(this.f11718e, i);
        parcel.writeParcelable(this.f11719f, i);
        parcel.writeTypedList(this.f11720g);
        parcel.writeTypedList(this.f11721h);
        parcel.writeTypedList(this.f11722i);
    }
}
