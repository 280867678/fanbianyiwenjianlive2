package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class Province implements Parcelable {
    public static final Parcelable.Creator<Province> CREATOR = new Parcelable.Creator<Province>() { // from class: com.amap.api.maps.offlinemap.Province.1
        /* renamed from: a */
        public Province createFromParcel(Parcel parcel) {
            return new Province(parcel);
        }

        /* renamed from: a */
        public Province[] newArray(int i) {
            return new Province[i];
        }
    };

    /* renamed from: a */
    private String f12306a;

    /* renamed from: b */
    private String f12307b;

    /* renamed from: c */
    private String f12308c;

    /* renamed from: d */
    private String f12309d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Province() {
        this.f12306a = "";
        this.f12309d = "";
    }

    public String getProvinceName() {
        return this.f12306a;
    }

    public String getJianpin() {
        return this.f12307b;
    }

    public String getPinyin() {
        return this.f12308c;
    }

    public void setProvinceName(String str) {
        this.f12306a = str;
    }

    public void setJianpin(String str) {
        this.f12307b = str;
    }

    public void setPinyin(String str) {
        this.f12308c = str;
    }

    public void setProvinceCode(String str) {
        this.f12309d = str;
    }

    public String getProvinceCode() {
        return this.f12309d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12306a);
        parcel.writeString(this.f12307b);
        parcel.writeString(this.f12308c);
        parcel.writeString(this.f12309d);
    }

    public Province(Parcel parcel) {
        this.f12306a = "";
        this.f12309d = "";
        this.f12306a = parcel.readString();
        this.f12307b = parcel.readString();
        this.f12308c = parcel.readString();
        this.f12309d = parcel.readString();
    }
}
