package com.yalantis.ucrop.p388l;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.yalantis.ucrop.l.a */
/* loaded from: classes.dex */
public class C6850a implements Parcelable {
    public static final Parcelable.Creator<C6850a> CREATOR = new C6851a();

    /* renamed from: a */
    private final String f28471a;

    /* renamed from: b */
    private final float f28472b;

    /* renamed from: c */
    private final float f28473c;

    /* renamed from: com.yalantis.ucrop.l.a$a */
    /* loaded from: classes.dex */
    static class C6851a implements Parcelable.Creator<C6850a> {
        C6851a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C6850a createFromParcel(Parcel parcel) {
            return new C6850a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C6850a[] newArray(int i) {
            return new C6850a[i];
        }
    }

    protected C6850a(Parcel parcel) {
        this.f28471a = parcel.readString();
        this.f28472b = parcel.readFloat();
        this.f28473c = parcel.readFloat();
    }

    public C6850a(String str, float f, float f2) {
        this.f28471a = str;
        this.f28472b = f;
        this.f28473c = f2;
    }

    /* renamed from: C */
    public float m2710C() {
        return this.f28472b;
    }

    /* renamed from: D */
    public float m2709D() {
        return this.f28473c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: l */
    public String m2708l() {
        return this.f28471a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f28471a);
        parcel.writeFloat(this.f28472b);
        parcel.writeFloat(this.f28473c);
    }
}
