package com.previewlibrary.enitity;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;

@SuppressLint({"ParcelCreator"})
/* loaded from: classes3.dex */
public class ImageViewInfo implements Parcelable, IThumbViewInfo {
    public static final Parcelable.Creator<ImageViewInfo> CREATOR = new Parcelable.Creator<ImageViewInfo>() { // from class: com.previewlibrary.enitity.ImageViewInfo.1
        /* renamed from: a */
        public ImageViewInfo createFromParcel(Parcel parcel) {
            return new ImageViewInfo(parcel);
        }

        /* renamed from: a */
        public ImageViewInfo[] newArray(int i) {
            return new ImageViewInfo[i];
        }
    };

    /* renamed from: a */
    private String f38610a;

    /* renamed from: b */
    private String f38611b;

    @Override // com.previewlibrary.enitity.IThumbViewInfo
    /* renamed from: b */
    public Rect mo34004b() {
        return null;
    }

    @Override // com.previewlibrary.enitity.IThumbViewInfo
    @AbstractC0209ag
    /* renamed from: c */
    public String mo34002c() {
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageViewInfo(String str) {
        this.f38610a = str;
    }

    public ImageViewInfo(String str, String str2) {
        this.f38610a = str;
        this.f38611b = str2;
    }

    protected ImageViewInfo(Parcel parcel) {
        this.f38610a = parcel.readString();
        this.f38611b = parcel.readString();
    }

    @Override // com.previewlibrary.enitity.IThumbViewInfo
    /* renamed from: a */
    public String mo34006a() {
        return this.f38610a;
    }

    /* renamed from: a */
    public void m34005a(String str) {
        this.f38610a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f38610a);
        parcel.writeString(this.f38611b);
    }

    /* renamed from: d */
    public String m34001d() {
        return this.f38611b;
    }

    /* renamed from: b */
    public void m34003b(String str) {
        this.f38611b = str;
    }
}
