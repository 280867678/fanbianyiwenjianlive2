package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class City implements Parcelable {
    public static final Parcelable.Creator<City> CREATOR = new Parcelable.Creator<City>() { // from class: com.amap.api.maps.offlinemap.City.1
        /* renamed from: a */
        public City createFromParcel(Parcel parcel) {
            return new City(parcel);
        }

        /* renamed from: a */
        public City[] newArray(int i) {
            return new City[i];
        }
    };

    /* renamed from: a */
    private String f12256a;

    /* renamed from: b */
    private String f12257b;

    /* renamed from: c */
    private String f12258c;

    /* renamed from: d */
    private String f12259d;

    /* renamed from: e */
    private String f12260e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public City() {
        this.f12256a = "";
        this.f12257b = "";
        this.f12260e = "";
    }

    public void setCity(String str) {
        this.f12256a = str;
    }

    public String getCity() {
        return this.f12256a;
    }

    public void setCode(String str) {
        if (str != null && !"[]".equals(str)) {
            this.f12257b = str;
        }
    }

    public String getCode() {
        return this.f12257b;
    }

    public String getJianpin() {
        return this.f12258c;
    }

    public void setJianpin(String str) {
        this.f12258c = str;
    }

    public String getPinyin() {
        return this.f12259d;
    }

    public void setPinyin(String str) {
        this.f12259d = str;
    }

    public String getAdcode() {
        return this.f12260e;
    }

    public void setAdcode(String str) {
        this.f12260e = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12256a);
        parcel.writeString(this.f12257b);
        parcel.writeString(this.f12258c);
        parcel.writeString(this.f12259d);
        parcel.writeString(this.f12260e);
    }

    public City(Parcel parcel) {
        this.f12256a = "";
        this.f12257b = "";
        this.f12260e = "";
        this.f12256a = parcel.readString();
        this.f12257b = parcel.readString();
        this.f12258c = parcel.readString();
        this.f12259d = parcel.readString();
        this.f12260e = parcel.readString();
    }
}
