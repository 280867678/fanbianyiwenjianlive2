package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p226k.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.b */
/* loaded from: classes.dex */
public class BusRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<BusRouteResult> CREATOR = new Parcelable.Creator<BusRouteResult>() { // from class: com.amap.api.b.k.b.1
        /* renamed from: a */
        public BusRouteResult createFromParcel(Parcel parcel) {
            return new BusRouteResult(parcel);
        }

        /* renamed from: a */
        public BusRouteResult[] newArray(int i) {
            return new BusRouteResult[i];
        }
    };

    /* renamed from: a */
    private float f11637a;

    /* renamed from: b */
    private List<BusPath> f11638b;

    /* renamed from: c */
    private RouteSearch.C2431a f11639c;

    @Override // com.amap.api.p215b.p226k.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p226k.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.f11637a);
        parcel.writeTypedList(this.f11638b);
        parcel.writeParcelable(this.f11639c, i);
    }

    public BusRouteResult(Parcel parcel) {
        super(parcel);
        this.f11638b = new ArrayList();
        this.f11637a = parcel.readFloat();
        this.f11638b = parcel.createTypedArrayList(BusPath.CREATOR);
        this.f11639c = (RouteSearch.C2431a) parcel.readParcelable(RouteSearch.C2431a.class.getClassLoader());
    }

    public BusRouteResult() {
        this.f11638b = new ArrayList();
    }
}
