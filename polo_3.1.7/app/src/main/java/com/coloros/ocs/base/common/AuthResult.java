package com.coloros.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class AuthResult implements Parcelable {
    public static final Parcelable.Creator<AuthResult> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public String f923b;

    /* renamed from: c  reason: collision with root package name */
    public int f924c;

    /* renamed from: d  reason: collision with root package name */
    public int f925d;

    /* renamed from: e  reason: collision with root package name */
    public int f926e;

    /* renamed from: f  reason: collision with root package name */
    public byte[] f927f;

    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<AuthResult> {
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AuthResult createFromParcel(Parcel parcel) {
            return new AuthResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AuthResult[] newArray(int i2) {
            return new AuthResult[i2];
        }
    }

    public AuthResult(String str, int i2, int i3, int i4, byte[] bArr) {
        this.f923b = str;
        this.f924c = i2;
        this.f925d = i3;
        this.f926e = i4;
        this.f927f = bArr;
        e.e.a.a.c.a.b("AuthResult", "AuthResult errorCode is " + this.f926e);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int n() {
        return this.f926e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f923b);
        parcel.writeInt(this.f924c);
        parcel.writeInt(this.f925d);
        parcel.writeInt(this.f926e);
        parcel.writeByteArray(this.f927f);
    }

    public AuthResult(Parcel parcel) {
        this.f923b = parcel.readString();
        this.f924c = parcel.readInt();
        this.f925d = parcel.readInt();
        this.f926e = parcel.readInt();
        this.f927f = parcel.createByteArray();
    }
}
