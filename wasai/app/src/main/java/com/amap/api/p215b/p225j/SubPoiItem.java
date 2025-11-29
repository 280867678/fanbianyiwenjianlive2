package com.amap.api.p215b.p225j;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;

/* renamed from: com.amap.api.b.j.f */
/* loaded from: classes.dex */
public class SubPoiItem implements Parcelable {
    public static final Parcelable.Creator<SubPoiItem> CREATOR = new Parcelable.Creator<SubPoiItem>() { // from class: com.amap.api.b.j.f.1
        /* renamed from: a */
        public SubPoiItem[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public SubPoiItem createFromParcel(Parcel parcel) {
            return new SubPoiItem(parcel);
        }
    };

    /* renamed from: a */
    private String f11584a;

    /* renamed from: b */
    private String f11585b;

    /* renamed from: c */
    private String f11586c;

    /* renamed from: d */
    private int f11587d;

    /* renamed from: e */
    private LatLonPoint f11588e;

    /* renamed from: f */
    private String f11589f;

    /* renamed from: g */
    private String f11590g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubPoiItem(String str, LatLonPoint bVar, String str2, String str3) {
        this.f11584a = str;
        this.f11588e = bVar;
        this.f11585b = str2;
        this.f11589f = str3;
    }

    public SubPoiItem(Parcel parcel) {
        this.f11584a = parcel.readString();
        this.f11585b = parcel.readString();
        this.f11586c = parcel.readString();
        this.f11587d = parcel.readInt();
        this.f11588e = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f11589f = parcel.readString();
        this.f11590g = parcel.readString();
    }

    /* renamed from: a */
    public void m12911a(String str) {
        this.f11586c = str;
    }

    /* renamed from: a */
    public void m12912a(int i) {
        this.f11587d = i;
    }

    /* renamed from: b */
    public void m12910b(String str) {
        this.f11590g = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11584a);
        parcel.writeString(this.f11585b);
        parcel.writeString(this.f11586c);
        parcel.writeInt(this.f11587d);
        parcel.writeValue(this.f11588e);
        parcel.writeString(this.f11589f);
        parcel.writeString(this.f11590g);
    }
}
