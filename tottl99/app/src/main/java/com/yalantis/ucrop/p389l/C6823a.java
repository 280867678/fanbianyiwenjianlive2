package com.yalantis.ucrop.p389l;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.yalantis.ucrop.l.a */
/* loaded from: classes.dex */
public class C6823a implements Parcelable {
    public static final Parcelable.Creator<C6823a> CREATOR = new C6824a();

    /* renamed from: a */
    private final String f25622a;

    /* renamed from: b */
    private final float f25623b;

    /* renamed from: c */
    private final float f25624c;

    /* renamed from: com.yalantis.ucrop.l.a$a */
    /* loaded from: classes.dex */
    static class C6824a implements Parcelable.Creator<C6823a> {
        C6824a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C6823a createFromParcel(Parcel parcel) {
            return new C6823a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C6823a[] newArray(int i) {
            return new C6823a[i];
        }
    }

    protected C6823a(Parcel parcel) {
        this.f25622a = parcel.readString();
        this.f25623b = parcel.readFloat();
        this.f25624c = parcel.readFloat();
    }

    public C6823a(String str, float f, float f2) {
        this.f25622a = str;
        this.f25623b = f;
        this.f25624c = f2;
    }

    /* renamed from: C */
    public float mo24357C() {
        return this.f25623b;
    }

    /* renamed from: D */
    public float mo24358D() {
        return this.f25624c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: l */
    public String mo24360l() {
        return this.f25622a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f25622a);
        parcel.writeFloat(this.f25623b);
        parcel.writeFloat(this.f25624c);
    }
}
