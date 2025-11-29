package com.coloros.ocs.base.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.p055a.C1203b;

public class AuthResult implements Parcelable {
    public static final Parcelable.Creator<AuthResult> CREATOR = new Parcelable.Creator<AuthResult>() {
        /* class com.coloros.ocs.base.common.AuthResult.C12071 */

        /* Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AuthResult[] newArray(int i) {
            return new AuthResult[i];
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AuthResult createFromParcel(Parcel parcel) {
            return new AuthResult(parcel);
        }
    };

    /* renamed from: a */
    private String f1249a;

    /* renamed from: b */
    private int f1250b;

    /* renamed from: c */
    private int f1251c;

    /* renamed from: d */
    private int f1252d;

    /* renamed from: e */
    private byte[] f1253e;

    public int describeContents() {
        return 0;
    }

    public AuthResult(String str, int i, int i2, int i3, byte[] bArr) {
        this.f1249a = str;
        this.f1250b = i;
        this.f1251c = i2;
        this.f1252d = i3;
        this.f1253e = bArr;
        C1203b.m1594b("AuthResult", "AuthResult errorCode is " + this.f1252d);
    }

    protected AuthResult(Parcel parcel) {
        this.f1249a = parcel.readString();
        this.f1250b = parcel.readInt();
        this.f1251c = parcel.readInt();
        this.f1252d = parcel.readInt();
        this.f1253e = parcel.createByteArray();
    }

    public int getErrrorCode() {
        return this.f1252d;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1249a);
        parcel.writeInt(this.f1250b);
        parcel.writeInt(this.f1251c);
        parcel.writeInt(this.f1252d);
        parcel.writeByteArray(this.f1253e);
    }
}
