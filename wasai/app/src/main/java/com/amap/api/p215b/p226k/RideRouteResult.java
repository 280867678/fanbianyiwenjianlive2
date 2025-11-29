package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p226k.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.q */
/* loaded from: classes.dex */
public class RideRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<RideRouteResult> CREATOR = new Parcelable.Creator<RideRouteResult>() { // from class: com.amap.api.b.k.q.1
        /* renamed from: a */
        public RideRouteResult createFromParcel(Parcel parcel) {
            return new RideRouteResult(parcel);
        }

        /* renamed from: a */
        public RideRouteResult[] newArray(int i) {
            return new RideRouteResult[i];
        }
    };

    /* renamed from: a */
    private List<RidePath> f11696a;

    /* renamed from: b */
    private RouteSearch.C2439f f11697b;

    @Override // com.amap.api.p215b.p226k.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p226k.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f11696a);
        parcel.writeParcelable(this.f11697b, i);
    }

    public RideRouteResult(Parcel parcel) {
        super(parcel);
        this.f11696a = new ArrayList();
        this.f11696a = parcel.createTypedArrayList(RidePath.CREATOR);
        this.f11697b = (RouteSearch.C2439f) parcel.readParcelable(RouteSearch.C2439f.class.getClassLoader());
    }

    public RideRouteResult() {
        this.f11696a = new ArrayList();
    }
}
