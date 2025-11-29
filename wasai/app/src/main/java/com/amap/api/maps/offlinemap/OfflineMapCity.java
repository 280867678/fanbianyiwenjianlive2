package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class OfflineMapCity extends City {
    public static final Parcelable.Creator<OfflineMapCity> CREATOR = new Parcelable.Creator<OfflineMapCity>() { // from class: com.amap.api.maps.offlinemap.OfflineMapCity.1
        /* renamed from: a */
        public OfflineMapCity createFromParcel(Parcel parcel) {
            return new OfflineMapCity(parcel);
        }

        /* renamed from: a */
        public OfflineMapCity[] newArray(int i) {
            return new OfflineMapCity[i];
        }
    };

    /* renamed from: a */
    private String f12276a;

    /* renamed from: b */
    private long f12277b;

    /* renamed from: c */
    private int f12278c;

    /* renamed from: d */
    private String f12279d;

    /* renamed from: e */
    private int f12280e;

    @Override // com.amap.api.maps.offlinemap.City, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OfflineMapCity() {
        this.f12276a = "";
        this.f12277b = 0L;
        this.f12278c = 6;
        this.f12279d = "";
        this.f12280e = 0;
    }

    public String getUrl() {
        return this.f12276a;
    }

    public void setUrl(String str) {
        this.f12276a = str;
    }

    public long getSize() {
        return this.f12277b;
    }

    public void setSize(long j) {
        this.f12277b = j;
    }

    public int getState() {
        return this.f12278c;
    }

    public void setState(int i) {
        this.f12278c = i;
    }

    public String getVersion() {
        return this.f12279d;
    }

    public void setVersion(String str) {
        this.f12279d = str;
    }

    public int getcompleteCode() {
        return this.f12280e;
    }

    public void setCompleteCode(int i) {
        this.f12280e = i;
    }

    @Override // com.amap.api.maps.offlinemap.City, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f12276a);
        parcel.writeLong(this.f12277b);
        parcel.writeInt(this.f12278c);
        parcel.writeString(this.f12279d);
        parcel.writeInt(this.f12280e);
    }

    public OfflineMapCity(Parcel parcel) {
        super(parcel);
        this.f12276a = "";
        this.f12277b = 0L;
        this.f12278c = 6;
        this.f12279d = "";
        this.f12280e = 0;
        this.f12276a = parcel.readString();
        this.f12277b = parcel.readLong();
        this.f12278c = parcel.readInt();
        this.f12279d = parcel.readString();
        this.f12280e = parcel.readInt();
    }
}
