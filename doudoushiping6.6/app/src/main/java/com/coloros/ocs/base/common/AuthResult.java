package com.coloros.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.p128a.C4014b;

/* loaded from: classes2.dex */
public class AuthResult implements Parcelable {
    public static final Parcelable.Creator<AuthResult> CREATOR = new Parcelable.Creator<AuthResult>() { // from class: com.coloros.ocs.base.common.AuthResult.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AuthResult[] newArray(int i) {
            return new AuthResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AuthResult createFromParcel(Parcel parcel) {
            return new AuthResult(parcel);
        }
    };

    /* renamed from: a */
    private String f11792a;

    /* renamed from: b */
    private int f11793b;

    /* renamed from: c */
    private int f11794c;

    /* renamed from: d */
    private int f11795d;

    /* renamed from: e */
    private byte[] f11796e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AuthResult(String str, int i, int i2, int i3, byte[] bArr) {
        this.f11792a = str;
        this.f11793b = i;
        this.f11794c = i2;
        this.f11795d = i3;
        this.f11796e = bArr;
        C4014b.m57132b("AuthResult", "AuthResult errorCode is " + this.f11795d);
    }

    protected AuthResult(Parcel parcel) {
        this.f11792a = parcel.readString();
        this.f11793b = parcel.readInt();
        this.f11794c = parcel.readInt();
        this.f11795d = parcel.readInt();
        this.f11796e = parcel.createByteArray();
    }

    /* renamed from: a */
    public int m57051a() {
        return this.f11793b;
    }

    /* renamed from: a */
    public void m57050a(int i) {
        this.f11793b = i;
    }

    /* renamed from: b */
    public int m57047b() {
        return this.f11794c;
    }

    /* renamed from: b */
    public void m57046b(int i) {
        this.f11794c = i;
    }

    /* renamed from: c */
    public byte[] m57045c() {
        return this.f11796e;
    }

    /* renamed from: a */
    public void m57048a(byte[] bArr) {
        this.f11796e = bArr;
    }

    /* renamed from: d */
    public String m57043d() {
        return this.f11792a;
    }

    /* renamed from: a */
    public void m57049a(String str) {
        this.f11792a = str;
    }

    /* renamed from: e */
    public int m57042e() {
        return this.f11795d;
    }

    /* renamed from: c */
    public void m57044c(int i) {
        this.f11795d = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11792a);
        parcel.writeInt(this.f11793b);
        parcel.writeInt(this.f11794c);
        parcel.writeInt(this.f11795d);
        parcel.writeByteArray(this.f11796e);
    }
}
