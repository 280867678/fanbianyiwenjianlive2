package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p226k.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.j */
/* loaded from: classes.dex */
public class DriveRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<DriveRouteResult> CREATOR = new Parcelable.Creator<DriveRouteResult>() { // from class: com.amap.api.b.k.j.1
        /* renamed from: a */
        public DriveRouteResult createFromParcel(Parcel parcel) {
            return new DriveRouteResult(parcel);
        }

        /* renamed from: a */
        public DriveRouteResult[] newArray(int i) {
            return new DriveRouteResult[i];
        }
    };

    /* renamed from: a */
    private float f11665a;

    /* renamed from: b */
    private List<DrivePath> f11666b;

    /* renamed from: c */
    private RouteSearch.C2433b f11667c;

    @Override // com.amap.api.p215b.p226k.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p226k.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.f11665a);
        parcel.writeTypedList(this.f11666b);
        parcel.writeParcelable(this.f11667c, i);
    }

    public DriveRouteResult(Parcel parcel) {
        super(parcel);
        this.f11666b = new ArrayList();
        this.f11665a = parcel.readFloat();
        this.f11666b = parcel.createTypedArrayList(DrivePath.CREATOR);
        this.f11667c = (RouteSearch.C2433b) parcel.readParcelable(RouteSearch.C2433b.class.getClassLoader());
    }

    public DriveRouteResult() {
        this.f11666b = new ArrayList();
    }
}
