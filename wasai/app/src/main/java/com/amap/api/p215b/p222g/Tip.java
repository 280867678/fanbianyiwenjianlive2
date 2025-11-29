package com.amap.api.p215b.p222g;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;

/* renamed from: com.amap.api.b.g.c */
/* loaded from: classes.dex */
public class Tip implements Parcelable {
    public static final Parcelable.Creator<Tip> CREATOR = new Parcelable.Creator<Tip>() { // from class: com.amap.api.b.g.c.1
        /* renamed from: a */
        public Tip[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public Tip createFromParcel(Parcel parcel) {
            return new Tip(parcel);
        }
    };

    /* renamed from: a */
    private String f11543a;

    /* renamed from: b */
    private LatLonPoint f11544b;

    /* renamed from: c */
    private String f11545c;

    /* renamed from: d */
    private String f11546d;

    /* renamed from: e */
    private String f11547e;

    /* renamed from: f */
    private String f11548f;

    /* renamed from: g */
    private String f11549g;

    /* renamed from: h */
    private String f11550h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Tip() {
        this.f11550h = "";
    }

    /* renamed from: a */
    public void m12975a(String str) {
        this.f11543a = str;
    }

    /* renamed from: a */
    public void m12976a(LatLonPoint bVar) {
        this.f11544b = bVar;
    }

    /* renamed from: a */
    public String m12977a() {
        return this.f11545c;
    }

    /* renamed from: b */
    public void m12973b(String str) {
        this.f11545c = str;
    }

    /* renamed from: b */
    public String m12974b() {
        return this.f11546d;
    }

    /* renamed from: c */
    public void m12972c(String str) {
        this.f11546d = str;
    }

    /* renamed from: d */
    public void m12971d(String str) {
        this.f11547e = str;
    }

    /* renamed from: e */
    public void m12970e(String str) {
        this.f11548f = str;
    }

    /* renamed from: f */
    public void m12969f(String str) {
        this.f11549g = str;
    }

    public String toString() {
        return "name:" + this.f11545c + " district:" + this.f11546d + " adcode:" + this.f11547e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11545c);
        parcel.writeString(this.f11547e);
        parcel.writeString(this.f11546d);
        parcel.writeString(this.f11543a);
        parcel.writeValue(this.f11544b);
        parcel.writeString(this.f11548f);
        parcel.writeString(this.f11549g);
        parcel.writeString(this.f11550h);
    }

    private Tip(Parcel parcel) {
        this.f11550h = "";
        this.f11545c = parcel.readString();
        this.f11547e = parcel.readString();
        this.f11546d = parcel.readString();
        this.f11543a = parcel.readString();
        this.f11544b = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f11548f = parcel.readString();
        this.f11549g = parcel.readString();
        this.f11550h = parcel.readString();
    }
}
