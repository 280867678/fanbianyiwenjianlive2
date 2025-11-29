package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class OfflineMapProvince extends Province {
    public static final Parcelable.Creator<OfflineMapProvince> CREATOR = new Parcelable.Creator<OfflineMapProvince>() { // from class: com.amap.api.maps.offlinemap.OfflineMapProvince.1
        /* renamed from: a */
        public OfflineMapProvince createFromParcel(Parcel parcel) {
            return new OfflineMapProvince(parcel);
        }

        /* renamed from: a */
        public OfflineMapProvince[] newArray(int i) {
            return new OfflineMapProvince[i];
        }
    };

    /* renamed from: a */
    private String f12300a;

    /* renamed from: b */
    private int f12301b;

    /* renamed from: c */
    private long f12302c;

    /* renamed from: d */
    private String f12303d;

    /* renamed from: e */
    private int f12304e;

    /* renamed from: f */
    private ArrayList<OfflineMapCity> f12305f;

    @Override // com.amap.api.maps.offlinemap.Province, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OfflineMapProvince() {
        this.f12301b = 6;
        this.f12304e = 0;
    }

    public String getUrl() {
        return this.f12300a;
    }

    public void setUrl(String str) {
        this.f12300a = str;
    }

    public int getState() {
        return this.f12301b;
    }

    public void setState(int i) {
        this.f12301b = i;
    }

    public long getSize() {
        return this.f12302c;
    }

    public void setSize(long j) {
        this.f12302c = j;
    }

    public String getVersion() {
        return this.f12303d;
    }

    public void setVersion(String str) {
        this.f12303d = str;
    }

    public int getcompleteCode() {
        return this.f12304e;
    }

    public void setCompleteCode(int i) {
        this.f12304e = i;
    }

    @Override // com.amap.api.maps.offlinemap.Province, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f12300a);
        parcel.writeInt(this.f12301b);
        parcel.writeLong(this.f12302c);
        parcel.writeString(this.f12303d);
        parcel.writeInt(this.f12304e);
        parcel.writeTypedList(this.f12305f);
    }

    public ArrayList<OfflineMapCity> getCityList() {
        ArrayList<OfflineMapCity> arrayList = this.f12305f;
        return arrayList == null ? new ArrayList<>() : arrayList;
    }

    public ArrayList<OfflineMapCity> getDownloadedCityList() {
        ArrayList<OfflineMapCity> arrayList = new ArrayList<>();
        ArrayList<OfflineMapCity> arrayList2 = this.f12305f;
        if (arrayList2 == null) {
            return arrayList;
        }
        Iterator<OfflineMapCity> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            OfflineMapCity next = it2.next();
            if (next.getState() != 6) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public void setCityList(ArrayList<OfflineMapCity> arrayList) {
        this.f12305f = arrayList;
    }

    public OfflineMapProvince(Parcel parcel) {
        super(parcel);
        this.f12301b = 6;
        this.f12304e = 0;
        this.f12300a = parcel.readString();
        this.f12301b = parcel.readInt();
        this.f12302c = parcel.readLong();
        this.f12303d = parcel.readString();
        this.f12304e = parcel.readInt();
        this.f12305f = parcel.createTypedArrayList(OfflineMapCity.CREATOR);
    }
}
