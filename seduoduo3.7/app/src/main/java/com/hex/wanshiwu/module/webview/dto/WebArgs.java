package com.hex.wanshiwu.module.webview.dto;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class WebArgs implements Parcelable {
    public static final Parcelable.Creator<WebArgs> CREATOR = new Parcelable.Creator<WebArgs>() { // from class: com.hex.wanshiwu.module.webview.dto.WebArgs.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebArgs createFromParcel(Parcel parcel) {
            return new WebArgs(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebArgs[] newArray(int i) {
            return new WebArgs[i];
        }
    };

    /* renamed from: a */
    public boolean f28698a;

    /* renamed from: b */
    public boolean f28699b;

    /* renamed from: c */
    public String f28700c;

    /* renamed from: d */
    public String f28701d;

    public WebArgs(boolean z, String str, boolean z2, String str2) {
        this.f28701d = "";
        this.f28698a = z;
        this.f28700c = str;
        this.f28699b = z2;
        this.f28701d = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.f28698a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f28699b ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f28700c);
        parcel.writeString(this.f28701d);
    }

    public WebArgs(Parcel parcel) {
        this.f28701d = "";
        boolean z = true;
        this.f28698a = parcel.readByte() != 0;
        this.f28699b = parcel.readByte() == 0 ? false : z;
        this.f28700c = parcel.readString();
        this.f28701d = parcel.readString();
    }
}
