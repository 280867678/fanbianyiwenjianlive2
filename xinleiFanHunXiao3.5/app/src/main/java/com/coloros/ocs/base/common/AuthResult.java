package com.coloros.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.p026a.C1603b;

/* loaded from: classes7.dex */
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
    private String f934a;

    /* renamed from: b */
    private int f935b;

    /* renamed from: c */
    private int f936c;

    /* renamed from: d */
    private int f937d;

    /* renamed from: e */
    private byte[] f938e;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AuthResult(String str, int i, int i2, int i3, byte[] bArr) {
        this.f934a = str;
        this.f935b = i;
        this.f936c = i2;
        this.f937d = i3;
        this.f938e = bArr;
        C1603b.m1743b("AuthResult", "AuthResult errorCode is " + this.f937d);
    }

    protected AuthResult(Parcel parcel) {
        this.f934a = parcel.readString();
        this.f935b = parcel.readInt();
        this.f936c = parcel.readInt();
        this.f937d = parcel.readInt();
        this.f938e = parcel.createByteArray();
    }

    public int getUid() {
        return this.f935b;
    }

    public void setUid(int i) {
        this.f935b = i;
    }

    public int getPid() {
        return this.f936c;
    }

    public void setPid(int i) {
        this.f936c = i;
    }

    public byte[] getPermitBits() {
        return this.f938e;
    }

    public void setPermitBits(byte[] bArr) {
        this.f938e = bArr;
    }

    public String getPackageName() {
        return this.f934a;
    }

    public void setPackageName(String str) {
        this.f934a = str;
    }

    public int getErrrorCode() {
        return this.f937d;
    }

    public void setErrrorCode(int i) {
        this.f937d = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f934a);
        parcel.writeInt(this.f935b);
        parcel.writeInt(this.f936c);
        parcel.writeInt(this.f937d);
        parcel.writeByteArray(this.f938e);
    }
}
