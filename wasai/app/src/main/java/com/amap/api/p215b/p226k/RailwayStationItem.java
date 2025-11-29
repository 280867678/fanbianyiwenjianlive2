package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;

/* renamed from: com.amap.api.b.k.o */
/* loaded from: classes.dex */
public class RailwayStationItem implements Parcelable {
    public static final Parcelable.Creator<RailwayStationItem> CREATOR = new Parcelable.Creator<RailwayStationItem>() { // from class: com.amap.api.b.k.o.1
        /* renamed from: a */
        public RailwayStationItem createFromParcel(Parcel parcel) {
            return new RailwayStationItem(parcel);
        }

        /* renamed from: a */
        public RailwayStationItem[] newArray(int i) {
            return new RailwayStationItem[i];
        }
    };

    /* renamed from: a */
    private String f11687a;

    /* renamed from: b */
    private String f11688b;

    /* renamed from: c */
    private LatLonPoint f11689c;

    /* renamed from: d */
    private String f11690d;

    /* renamed from: e */
    private String f11691e;

    /* renamed from: f */
    private boolean f11692f;

    /* renamed from: g */
    private boolean f11693g;

    /* renamed from: h */
    private float f11694h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RailwayStationItem() {
        this.f11692f = false;
        this.f11693g = false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11687a);
        parcel.writeString(this.f11688b);
        parcel.writeParcelable(this.f11689c, i);
        parcel.writeString(this.f11690d);
        parcel.writeString(this.f11691e);
        parcel.writeBooleanArray(new boolean[]{this.f11692f, this.f11693g});
        parcel.writeFloat(this.f11694h);
    }

    protected RailwayStationItem(Parcel parcel) {
        this.f11692f = false;
        this.f11693g = false;
        this.f11687a = parcel.readString();
        this.f11688b = parcel.readString();
        this.f11689c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f11690d = parcel.readString();
        this.f11691e = parcel.readString();
        boolean[] zArr = new boolean[2];
        parcel.readBooleanArray(zArr);
        this.f11692f = zArr[0];
        this.f11693g = zArr[1];
        this.f11694h = parcel.readFloat();
    }
}
