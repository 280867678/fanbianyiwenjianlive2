package com.tomatolive.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public class BannerEntity implements Parcelable {
    public static final Parcelable.Creator<BannerEntity> CREATOR = new Parcelable.Creator<BannerEntity>() { // from class: com.tomatolive.library.model.BannerEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BannerEntity createFromParcel(Parcel parcel) {
            return new BannerEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BannerEntity[] newArray(int i) {
            return new BannerEntity[i];
        }
    };
    public String allow_close;
    public String content;
    public String description;
    public String disable;
    public String forwardScope;
    public String id;
    public String image;
    public String img;
    public String method;
    public String name;
    public String terminal;
    public String title;
    public String url;

    public BannerEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isJumpCustomUrl() {
        return TextUtils.equals("2", this.forwardScope);
    }

    public boolean isJumpLiveRoom() {
        return TextUtils.equals("1", this.method);
    }

    public boolean isJumpWebUrl() {
        return TextUtils.equals("2", this.method);
    }

    public boolean isLiveSDKCallback() {
        return TextUtils.equals("3", this.method);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.image);
        parcel.writeString(this.description);
        parcel.writeString(this.content);
        parcel.writeString(this.name);
        parcel.writeString(this.img);
        parcel.writeString(this.method);
        parcel.writeString(this.url);
        parcel.writeString(this.disable);
        parcel.writeString(this.allow_close);
        parcel.writeString(this.terminal);
    }

    public BannerEntity(String str) {
        this.image = str;
    }

    protected BannerEntity(Parcel parcel) {
        this.id = parcel.readString();
        this.title = parcel.readString();
        this.image = parcel.readString();
        this.description = parcel.readString();
        this.content = parcel.readString();
        this.name = parcel.readString();
        this.img = parcel.readString();
        this.method = parcel.readString();
        this.url = parcel.readString();
        this.disable = parcel.readString();
        this.allow_close = parcel.readString();
        this.terminal = parcel.readString();
    }
}
