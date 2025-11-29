package com.bilibili.boxing.model.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class BaseMedia implements Parcelable, Serializable {
    protected String mId;
    protected String mPath;
    protected String mSize;

    /* loaded from: classes.dex */
    protected enum TYPE {
        IMAGE,
        VIDEO
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract TYPE getType();

    public BaseMedia() {
    }

    public BaseMedia(String str, String str2) {
        this.mId = str;
        this.mPath = str2;
    }

    public String getId() {
        return this.mId;
    }

    public long getSize() {
        try {
            long parseLong = Long.parseLong(this.mSize);
            if (parseLong > 0) {
                return parseLong;
            }
            return 0L;
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public void setId(String str) {
        this.mId = str;
    }

    public void setSize(String str) {
        this.mSize = str;
    }

    public String getPath() {
        return this.mPath;
    }

    public void setPath(String str) {
        this.mPath = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mPath);
        parcel.writeString(this.mId);
        parcel.writeString(this.mSize);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseMedia(Parcel parcel) {
        this.mPath = parcel.readString();
        this.mId = parcel.readString();
        this.mSize = parcel.readString();
    }
}
