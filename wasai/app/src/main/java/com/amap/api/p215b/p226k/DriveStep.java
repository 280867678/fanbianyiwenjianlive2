package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.k */
/* loaded from: classes.dex */
public class DriveStep implements Parcelable {
    public static final Parcelable.Creator<DriveStep> CREATOR = new Parcelable.Creator<DriveStep>() { // from class: com.amap.api.b.k.k.1
        /* renamed from: a */
        public DriveStep[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public DriveStep createFromParcel(Parcel parcel) {
            return new DriveStep(parcel);
        }
    };

    /* renamed from: a */
    private String f11668a;

    /* renamed from: b */
    private String f11669b;

    /* renamed from: c */
    private String f11670c;

    /* renamed from: d */
    private float f11671d;

    /* renamed from: e */
    private float f11672e;

    /* renamed from: f */
    private float f11673f;

    /* renamed from: g */
    private String f11674g;

    /* renamed from: h */
    private float f11675h;

    /* renamed from: i */
    private List<LatLonPoint> f11676i;

    /* renamed from: j */
    private String f11677j;

    /* renamed from: k */
    private String f11678k;

    /* renamed from: l */
    private List<RouteSearchCity> f11679l;

    /* renamed from: m */
    private List<TMC> f11680m;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11668a);
        parcel.writeString(this.f11669b);
        parcel.writeString(this.f11670c);
        parcel.writeFloat(this.f11671d);
        parcel.writeFloat(this.f11672e);
        parcel.writeFloat(this.f11673f);
        parcel.writeString(this.f11674g);
        parcel.writeFloat(this.f11675h);
        parcel.writeTypedList(this.f11676i);
        parcel.writeString(this.f11677j);
        parcel.writeString(this.f11678k);
        parcel.writeTypedList(this.f11679l);
        parcel.writeTypedList(this.f11680m);
    }

    public DriveStep(Parcel parcel) {
        this.f11676i = new ArrayList();
        this.f11679l = new ArrayList();
        this.f11680m = new ArrayList();
        this.f11668a = parcel.readString();
        this.f11669b = parcel.readString();
        this.f11670c = parcel.readString();
        this.f11671d = parcel.readFloat();
        this.f11672e = parcel.readFloat();
        this.f11673f = parcel.readFloat();
        this.f11674g = parcel.readString();
        this.f11675h = parcel.readFloat();
        this.f11676i = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f11677j = parcel.readString();
        this.f11678k = parcel.readString();
        this.f11679l = parcel.createTypedArrayList(RouteSearchCity.CREATOR);
        this.f11680m = parcel.createTypedArrayList(TMC.CREATOR);
    }

    public DriveStep() {
        this.f11676i = new ArrayList();
        this.f11679l = new ArrayList();
        this.f11680m = new ArrayList();
    }
}
