package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.List;

/* renamed from: com.amap.api.b.k.ad */
/* loaded from: classes.dex */
public class TruckStep implements Parcelable {
    public static final Parcelable.Creator<TruckStep> CREATOR = new Parcelable.Creator<TruckStep>() { // from class: com.amap.api.b.k.ad.1
        /* renamed from: a */
        public TruckStep createFromParcel(Parcel parcel) {
            return new TruckStep(parcel);
        }

        /* renamed from: a */
        public TruckStep[] newArray(int i) {
            return new TruckStep[i];
        }
    };

    /* renamed from: a */
    private String f11613a;

    /* renamed from: b */
    private String f11614b;

    /* renamed from: c */
    private String f11615c;

    /* renamed from: d */
    private float f11616d;

    /* renamed from: e */
    private float f11617e;

    /* renamed from: f */
    private float f11618f;

    /* renamed from: g */
    private String f11619g;

    /* renamed from: h */
    private float f11620h;

    /* renamed from: i */
    private List<LatLonPoint> f11621i;

    /* renamed from: j */
    private String f11622j;

    /* renamed from: k */
    private String f11623k;

    /* renamed from: l */
    private List<RouteSearchCity> f11624l;

    /* renamed from: m */
    private List<TMC> f11625m;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TruckStep() {
    }

    protected TruckStep(Parcel parcel) {
        this.f11613a = parcel.readString();
        this.f11614b = parcel.readString();
        this.f11615c = parcel.readString();
        this.f11616d = parcel.readFloat();
        this.f11617e = parcel.readFloat();
        this.f11618f = parcel.readFloat();
        this.f11619g = parcel.readString();
        this.f11620h = parcel.readFloat();
        this.f11621i = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f11622j = parcel.readString();
        this.f11623k = parcel.readString();
        this.f11624l = parcel.createTypedArrayList(RouteSearchCity.CREATOR);
        this.f11625m = parcel.createTypedArrayList(TMC.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11613a);
        parcel.writeString(this.f11614b);
        parcel.writeString(this.f11615c);
        parcel.writeFloat(this.f11616d);
        parcel.writeFloat(this.f11617e);
        parcel.writeFloat(this.f11618f);
        parcel.writeString(this.f11619g);
        parcel.writeFloat(this.f11620h);
        parcel.writeTypedList(this.f11621i);
        parcel.writeString(this.f11622j);
        parcel.writeString(this.f11623k);
        parcel.writeTypedList(this.f11624l);
        parcel.writeTypedList(this.f11625m);
    }
}
