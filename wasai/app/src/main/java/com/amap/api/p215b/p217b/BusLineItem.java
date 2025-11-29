package com.amap.api.p215b.p217b;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p216a.C2325co;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: com.amap.api.b.b.a */
/* loaded from: classes.dex */
public class BusLineItem implements Parcelable {
    public static final Parcelable.Creator<BusLineItem> CREATOR = new Parcelable.Creator<BusLineItem>() { // from class: com.amap.api.b.b.a.1
        /* renamed from: a */
        public BusLineItem[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public BusLineItem createFromParcel(Parcel parcel) {
            return new BusLineItem(parcel);
        }
    };

    /* renamed from: a */
    private float f11446a;

    /* renamed from: b */
    private String f11447b;

    /* renamed from: c */
    private String f11448c;

    /* renamed from: d */
    private String f11449d;

    /* renamed from: e */
    private List<LatLonPoint> f11450e;

    /* renamed from: f */
    private List<LatLonPoint> f11451f;

    /* renamed from: g */
    private String f11452g;

    /* renamed from: h */
    private String f11453h;

    /* renamed from: i */
    private String f11454i;

    /* renamed from: j */
    private Date f11455j;

    /* renamed from: k */
    private Date f11456k;

    /* renamed from: l */
    private String f11457l;

    /* renamed from: m */
    private float f11458m;

    /* renamed from: n */
    private float f11459n;

    /* renamed from: o */
    private List<BusStationItem> f11460o;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BusLineItem() {
        this.f11450e = new ArrayList();
        this.f11451f = new ArrayList();
        this.f11460o = new ArrayList();
    }

    /* renamed from: a */
    public String m13059a() {
        return this.f11447b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BusLineItem aVar = (BusLineItem) obj;
        String str = this.f11452g;
        if (str == null) {
            if (aVar.f11452g != null) {
                return false;
            }
        } else if (!str.equals(aVar.f11452g)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f11452g;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return this.f11447b + " " + C2325co.m13317a(this.f11455j) + "-" + C2325co.m13317a(this.f11456k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f11446a);
        parcel.writeString(this.f11447b);
        parcel.writeString(this.f11448c);
        parcel.writeString(this.f11449d);
        parcel.writeList(this.f11450e);
        parcel.writeList(this.f11451f);
        parcel.writeString(this.f11452g);
        parcel.writeString(this.f11453h);
        parcel.writeString(this.f11454i);
        parcel.writeString(C2325co.m13317a(this.f11455j));
        parcel.writeString(C2325co.m13317a(this.f11456k));
        parcel.writeString(this.f11457l);
        parcel.writeFloat(this.f11458m);
        parcel.writeFloat(this.f11459n);
        parcel.writeList(this.f11460o);
    }

    public BusLineItem(Parcel parcel) {
        this.f11450e = new ArrayList();
        this.f11451f = new ArrayList();
        this.f11460o = new ArrayList();
        this.f11446a = parcel.readFloat();
        this.f11447b = parcel.readString();
        this.f11448c = parcel.readString();
        this.f11449d = parcel.readString();
        this.f11450e = parcel.readArrayList(LatLonPoint.class.getClassLoader());
        this.f11451f = parcel.readArrayList(LatLonPoint.class.getClassLoader());
        this.f11452g = parcel.readString();
        this.f11453h = parcel.readString();
        this.f11454i = parcel.readString();
        this.f11455j = C2325co.m13313c(parcel.readString());
        this.f11456k = C2325co.m13313c(parcel.readString());
        this.f11457l = parcel.readString();
        this.f11458m = parcel.readFloat();
        this.f11459n = parcel.readFloat();
        this.f11460o = parcel.readArrayList(BusStationItem.class.getClassLoader());
    }
}
