package com.amap.api.fence;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class PoiItem implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new Parcelable.Creator<PoiItem>() { // from class: com.amap.api.fence.PoiItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItem createFromParcel(Parcel parcel) {
            return new PoiItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ PoiItem[] newArray(int i) {
            return new PoiItem[i];
        }
    };

    /* renamed from: a */
    private String f11799a;

    /* renamed from: b */
    private String f11800b;

    /* renamed from: c */
    private String f11801c;

    /* renamed from: d */
    private String f11802d;

    /* renamed from: e */
    private String f11803e;

    /* renamed from: f */
    private double f11804f;

    /* renamed from: g */
    private double f11805g;

    /* renamed from: h */
    private String f11806h;

    /* renamed from: i */
    private String f11807i;

    /* renamed from: j */
    private String f11808j;

    /* renamed from: k */
    private String f11809k;

    public PoiItem() {
        this.f11799a = "";
        this.f11800b = "";
        this.f11801c = "";
        this.f11802d = "";
        this.f11803e = "";
        this.f11804f = 0.0d;
        this.f11805g = 0.0d;
        this.f11806h = "";
        this.f11807i = "";
        this.f11808j = "";
        this.f11809k = "";
    }

    protected PoiItem(Parcel parcel) {
        this.f11799a = "";
        this.f11800b = "";
        this.f11801c = "";
        this.f11802d = "";
        this.f11803e = "";
        this.f11804f = 0.0d;
        this.f11805g = 0.0d;
        this.f11806h = "";
        this.f11807i = "";
        this.f11808j = "";
        this.f11809k = "";
        this.f11799a = parcel.readString();
        this.f11800b = parcel.readString();
        this.f11801c = parcel.readString();
        this.f11802d = parcel.readString();
        this.f11803e = parcel.readString();
        this.f11804f = parcel.readDouble();
        this.f11805g = parcel.readDouble();
        this.f11806h = parcel.readString();
        this.f11807i = parcel.readString();
        this.f11808j = parcel.readString();
        this.f11809k = parcel.readString();
    }

    public static Parcelable.Creator<PoiItem> getCreator() {
        return CREATOR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return this.f11803e;
    }

    public String getAdname() {
        return this.f11809k;
    }

    public String getCity() {
        return this.f11808j;
    }

    public double getLatitude() {
        return this.f11804f;
    }

    public double getLongitude() {
        return this.f11805g;
    }

    public String getPoiId() {
        return this.f11800b;
    }

    public String getPoiName() {
        return this.f11799a;
    }

    public String getPoiType() {
        return this.f11801c;
    }

    public String getProvince() {
        return this.f11807i;
    }

    public String getTel() {
        return this.f11806h;
    }

    public String getTypeCode() {
        return this.f11802d;
    }

    public void setAddress(String str) {
        this.f11803e = str;
    }

    public void setAdname(String str) {
        this.f11809k = str;
    }

    public void setCity(String str) {
        this.f11808j = str;
    }

    public void setLatitude(double d) {
        this.f11804f = d;
    }

    public void setLongitude(double d) {
        this.f11805g = d;
    }

    public void setPoiId(String str) {
        this.f11800b = str;
    }

    public void setPoiName(String str) {
        this.f11799a = str;
    }

    public void setPoiType(String str) {
        this.f11801c = str;
    }

    public void setProvince(String str) {
        this.f11807i = str;
    }

    public void setTel(String str) {
        this.f11806h = str;
    }

    public void setTypeCode(String str) {
        this.f11802d = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11799a);
        parcel.writeString(this.f11800b);
        parcel.writeString(this.f11801c);
        parcel.writeString(this.f11802d);
        parcel.writeString(this.f11803e);
        parcel.writeDouble(this.f11804f);
        parcel.writeDouble(this.f11805g);
        parcel.writeString(this.f11806h);
        parcel.writeString(this.f11807i);
        parcel.writeString(this.f11808j);
        parcel.writeString(this.f11809k);
    }
}
