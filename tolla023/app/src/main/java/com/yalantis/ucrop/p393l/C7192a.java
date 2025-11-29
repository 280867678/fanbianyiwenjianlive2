package com.yalantis.ucrop.p393l;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.yalantis.ucrop.l.a */
/* loaded from: classes2.dex */
public class C7192a implements Parcelable {
    public static final Parcelable.Creator<C7192a> CREATOR = new C7193a();

    /* renamed from: a */
    private final String f29229a;

    /* renamed from: b */
    private final float f29230b;

    /* renamed from: c */
    private final float f29231c;

    /* renamed from: com.yalantis.ucrop.l.a$a */
    /* loaded from: classes2.dex */
    static class C7193a implements Parcelable.Creator<C7192a> {
        C7193a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C7192a createFromParcel(Parcel parcel) {
            return new C7192a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C7192a[] newArray(int i) {
            return new C7192a[i];
        }
    }

    protected C7192a(Parcel parcel) {
        this.f29229a = parcel.readString();
        this.f29230b = parcel.readFloat();
        this.f29231c = parcel.readFloat();
    }

    public C7192a(String str, float f, float f2) {
        this.f29229a = str;
        this.f29230b = f;
        this.f29231c = f2;
    }

    /* renamed from: C */
    public float m2839C() {
        return this.f29230b;
    }

    /* renamed from: D */
    public float m2838D() {
        return this.f29231c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: n */
    public String m2837n() {
        return this.f29229a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f29229a);
        parcel.writeFloat(this.f29230b);
        parcel.writeFloat(this.f29231c);
    }
}
