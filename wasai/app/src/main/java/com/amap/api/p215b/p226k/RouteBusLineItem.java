package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p217b.BusLineItem;
import com.amap.api.p215b.p217b.BusStationItem;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.s */
/* loaded from: classes.dex */
public class RouteBusLineItem extends BusLineItem implements Parcelable {
    public static final Parcelable.Creator<RouteBusLineItem> CREATOR = new Parcelable.Creator<RouteBusLineItem>() { // from class: com.amap.api.b.k.s.1
        /* renamed from: a */
        public RouteBusLineItem[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public RouteBusLineItem createFromParcel(Parcel parcel) {
            return new RouteBusLineItem(parcel);
        }
    };

    /* renamed from: a */
    private BusStationItem f11706a;

    /* renamed from: b */
    private BusStationItem f11707b;

    /* renamed from: c */
    private List<LatLonPoint> f11708c;

    /* renamed from: d */
    private int f11709d;

    /* renamed from: e */
    private List<BusStationItem> f11710e;

    /* renamed from: f */
    private float f11711f;

    @Override // com.amap.api.p215b.p217b.BusLineItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p217b.BusLineItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.f11706a, i);
        parcel.writeParcelable(this.f11707b, i);
        parcel.writeTypedList(this.f11708c);
        parcel.writeInt(this.f11709d);
        parcel.writeTypedList(this.f11710e);
        parcel.writeFloat(this.f11711f);
    }

    public RouteBusLineItem(Parcel parcel) {
        super(parcel);
        this.f11708c = new ArrayList();
        this.f11710e = new ArrayList();
        this.f11706a = (BusStationItem) parcel.readParcelable(BusStationItem.class.getClassLoader());
        this.f11707b = (BusStationItem) parcel.readParcelable(BusStationItem.class.getClassLoader());
        this.f11708c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f11709d = parcel.readInt();
        this.f11710e = parcel.createTypedArrayList(BusStationItem.CREATOR);
        this.f11711f = parcel.readFloat();
    }

    public RouteBusLineItem() {
        this.f11708c = new ArrayList();
        this.f11710e = new ArrayList();
    }

    @Override // com.amap.api.p215b.p217b.BusLineItem
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        BusStationItem dVar = this.f11707b;
        int i = 0;
        int hashCode2 = (hashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        BusStationItem dVar2 = this.f11706a;
        if (dVar2 != null) {
            i = dVar2.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.amap.api.p215b.p217b.BusLineItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        RouteBusLineItem sVar = (RouteBusLineItem) obj;
        BusStationItem dVar = this.f11707b;
        if (dVar == null) {
            if (sVar.f11707b != null) {
                return false;
            }
        } else if (!dVar.equals(sVar.f11707b)) {
            return false;
        }
        BusStationItem dVar2 = this.f11706a;
        if (dVar2 == null) {
            if (sVar.f11706a != null) {
                return false;
            }
        } else if (!dVar2.equals(sVar.f11706a)) {
            return false;
        }
        return true;
    }
}
