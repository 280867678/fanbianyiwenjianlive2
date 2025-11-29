package com.one.tomato.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class ImageBean implements Parcelable {
    public static final Parcelable.Creator<ImageBean> CREATOR = new Parcelable.Creator<ImageBean>() { // from class: com.one.tomato.entity.ImageBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageBean createFromParcel(Parcel parcel) {
            return new ImageBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageBean[] newArray(int i) {
            return new ImageBean[i];
        }
    };
    private int errorResId;
    private int height;
    private String image;
    private int imageType;
    private boolean isAbsolute;
    private boolean isAd;
    private boolean isGif;
    private boolean isLocal;
    private int loadingResId;
    private boolean secret;
    private boolean showImageType;
    private int thumbHeight;
    private int thumbWidth;
    private int width;

    public ImageBean() {
        this.secret = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getErrorResId() {
        return this.errorResId;
    }

    public int getHeight() {
        return this.height;
    }

    public String getImage() {
        return this.image;
    }

    public int getImageType() {
        return this.imageType;
    }

    public boolean getIsAd() {
        return this.isAd;
    }

    public int getLoadingResId() {
        return this.loadingResId;
    }

    public int getThumbHeight() {
        return this.thumbHeight;
    }

    public int getThumbWidth() {
        return this.thumbWidth;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isAbsolute() {
        return this.isAbsolute;
    }

    public boolean isGif() {
        if (TextUtils.isEmpty(this.image) || (!this.image.endsWith(".GIF") && !this.image.endsWith(".gif"))) {
            this.isGif = false;
        } else {
            this.isGif = true;
        }
        return this.isGif;
    }

    public boolean isLocal() {
        return this.isLocal;
    }

    public boolean isSecret() {
        return this.secret;
    }

    public boolean isShowImageType() {
        return this.showImageType;
    }

    public void setAbsolute(boolean z) {
        this.isAbsolute = z;
    }

    public void setAd(boolean z) {
        this.isAd = z;
    }

    public void setErrorResId(int i) {
        this.errorResId = i;
    }

    public void setGif(boolean z) {
        this.isGif = z;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setImageType(int i) {
        this.imageType = i;
    }

    public void setLoadingResId(int i) {
        this.loadingResId = i;
    }

    public void setLocal(boolean z) {
        this.isLocal = z;
    }

    public void setSecret(boolean z) {
        this.secret = z;
    }

    public void setShowImageType(boolean z) {
        this.showImageType = z;
    }

    public void setThumbHeight(int i) {
        this.thumbHeight = i;
    }

    public void setThumbWidth(int i) {
        this.thumbWidth = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.image);
        parcel.writeInt(this.loadingResId);
        parcel.writeInt(this.errorResId);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.thumbWidth);
        parcel.writeInt(this.thumbHeight);
        parcel.writeInt(this.imageType);
        parcel.writeByte(this.showImageType ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.secret ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAbsolute ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLocal ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isGif ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAd ? (byte) 1 : (byte) 0);
    }

    public ImageBean(String str) {
        this.secret = true;
        this.image = str;
    }

    public ImageBean(String str, int i) {
        this.secret = true;
        this.image = str;
        this.loadingResId = i;
    }

    public ImageBean(String str, int i, int i2) {
        this.secret = true;
        this.image = str;
        this.loadingResId = i;
        this.errorResId = i2;
    }

    protected ImageBean(Parcel parcel) {
        boolean z = true;
        this.secret = true;
        this.image = parcel.readString();
        this.loadingResId = parcel.readInt();
        this.errorResId = parcel.readInt();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.thumbWidth = parcel.readInt();
        this.thumbHeight = parcel.readInt();
        this.imageType = parcel.readInt();
        this.showImageType = parcel.readByte() != 0;
        this.secret = parcel.readByte() != 0;
        this.isAbsolute = parcel.readByte() != 0;
        this.isLocal = parcel.readByte() != 0;
        this.isGif = parcel.readByte() != 0;
        this.isAd = parcel.readByte() == 0 ? false : z;
    }
}
