package com.bilibili.boxing.model.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class BaseMedia implements Parcelable {

    /* renamed from: a */
    protected String f10510a;

    /* renamed from: b */
    protected String f10511b;

    /* renamed from: c */
    protected String f10512c;

    /* loaded from: classes.dex */
    protected enum TYPE {
        IMAGE,
        VIDEO
    }

    /* renamed from: a */
    public abstract TYPE mo27905a();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BaseMedia() {
    }

    public BaseMedia(String str, String str2) {
        this.f10511b = str;
        this.f10510a = str2;
    }

    /* renamed from: b */
    public String mo27937b() {
        return this.f10511b;
    }

    /* renamed from: c */
    public long m27946c() {
        try {
            long parseLong = Long.parseLong(this.f10512c);
            if (parseLong > 0) {
                return parseLong;
            }
            return 0L;
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public void m27947a(String str) {
        this.f10511b = str;
    }

    /* renamed from: b */
    public void mo27935b(String str) {
        this.f10512c = str;
    }

    /* renamed from: d */
    public String m27944d() {
        return this.f10510a;
    }

    /* renamed from: c */
    public void m27945c(String str) {
        this.f10510a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10510a);
        parcel.writeString(this.f10511b);
        parcel.writeString(this.f10512c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseMedia(Parcel parcel) {
        this.f10510a = parcel.readString();
        this.f10511b = parcel.readString();
        this.f10512c = parcel.readString();
    }
}
