package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p226k.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.af */
/* loaded from: classes.dex */
public class WalkRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<WalkRouteResult> CREATOR = new Parcelable.Creator<WalkRouteResult>() { // from class: com.amap.api.b.k.af.1
        /* renamed from: a */
        public WalkRouteResult createFromParcel(Parcel parcel) {
            return new WalkRouteResult(parcel);
        }

        /* renamed from: a */
        public WalkRouteResult[] newArray(int i) {
            return new WalkRouteResult[i];
        }
    };

    /* renamed from: a */
    private List<WalkPath> f11627a;

    /* renamed from: b */
    private RouteSearch.C2441g f11628b;

    @Override // com.amap.api.p215b.p226k.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p226k.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f11627a);
        parcel.writeParcelable(this.f11628b, i);
    }

    public WalkRouteResult(Parcel parcel) {
        super(parcel);
        this.f11627a = new ArrayList();
        this.f11627a = parcel.createTypedArrayList(WalkPath.CREATOR);
        this.f11628b = (RouteSearch.C2441g) parcel.readParcelable(RouteSearch.C2441g.class.getClassLoader());
    }

    public WalkRouteResult() {
        this.f11627a = new ArrayList();
    }
}
