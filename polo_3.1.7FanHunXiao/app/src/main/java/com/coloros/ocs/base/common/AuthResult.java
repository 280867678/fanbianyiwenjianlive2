package com.coloros.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;
import p067e.p119e.p120a.p121a.p122c.C4263a;

/* loaded from: classes.dex */
public class AuthResult implements Parcelable {
    public static final Parcelable.Creator<AuthResult> CREATOR = new C0881a();

    /* renamed from: b */
    public String f1494b;

    /* renamed from: c */
    public int f1495c;

    /* renamed from: d */
    public int f1496d;

    /* renamed from: e */
    public int f1497e;

    /* renamed from: f */
    public byte[] f1498f;

    /* renamed from: com.coloros.ocs.base.common.AuthResult$a */
    /* loaded from: classes.dex */
    public static class C0881a implements Parcelable.Creator<AuthResult> {
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AuthResult createFromParcel(Parcel parcel) {
            return new AuthResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AuthResult[] newArray(int i) {
            return new AuthResult[i];
        }
    }

    public AuthResult(String str, int i, int i2, int i3, byte[] bArr) {
        this.f1494b = str;
        this.f1495c = i;
        this.f1496d = i2;
        this.f1497e = i3;
        this.f1498f = bArr;
        C4263a.m9335b("AuthResult", "AuthResult errorCode is " + this.f1497e);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: n */
    public int m20173n() {
        return this.f1497e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1494b);
        parcel.writeInt(this.f1495c);
        parcel.writeInt(this.f1496d);
        parcel.writeInt(this.f1497e);
        parcel.writeByteArray(this.f1498f);
    }

    public AuthResult(Parcel parcel) {
        this.f1494b = parcel.readString();
        this.f1495c = parcel.readInt();
        this.f1496d = parcel.readInt();
        this.f1497e = parcel.readInt();
        this.f1498f = parcel.createByteArray();
    }
}
