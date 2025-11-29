package com.amap.api.p215b.p217b;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.b.d */
/* loaded from: classes.dex */
public class BusStationItem implements Parcelable {
    public static final Parcelable.Creator<BusStationItem> CREATOR = new Parcelable.Creator<BusStationItem>() { // from class: com.amap.api.b.b.d.1
        /* renamed from: a */
        public BusStationItem[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public BusStationItem createFromParcel(Parcel parcel) {
            return new BusStationItem(parcel);
        }
    };

    /* renamed from: a */
    private String f11461a;

    /* renamed from: b */
    private String f11462b;

    /* renamed from: c */
    private LatLonPoint f11463c;

    /* renamed from: d */
    private String f11464d;

    /* renamed from: e */
    private String f11465e;

    /* renamed from: f */
    private List<BusLineItem> f11466f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BusStationItem() {
        this.f11466f = new ArrayList();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BusStationItem dVar = (BusStationItem) obj;
        String str = this.f11461a;
        if (str == null) {
            if (dVar.f11461a != null) {
                return false;
            }
        } else if (!str.equals(dVar.f11461a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f11461a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BusStationName: " + this.f11462b + " LatLonPoint: " + this.f11463c.toString() + " BusLines: " + m13055a(this.f11466f) + " CityCode: " + this.f11464d + " AdCode: " + this.f11465e;
    }

    /* renamed from: a */
    private String m13055a(List<BusLineItem> list) {
        StringBuffer stringBuffer = new StringBuffer();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                stringBuffer.append(list.get(i).m13059a());
                if (i < list.size() - 1) {
                    stringBuffer.append("|");
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11462b);
        parcel.writeString(this.f11461a);
        parcel.writeValue(this.f11463c);
        parcel.writeString(this.f11464d);
        parcel.writeString(this.f11465e);
        parcel.writeList(this.f11466f);
    }

    private BusStationItem(Parcel parcel) {
        this.f11466f = new ArrayList();
        this.f11462b = parcel.readString();
        this.f11461a = parcel.readString();
        this.f11463c = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f11464d = parcel.readString();
        this.f11465e = parcel.readString();
        this.f11466f = parcel.readArrayList(BusLineItem.class.getClassLoader());
    }
}
