package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

public class SJProductEntity implements Parcelable {
    public static final Parcelable.Creator<SJProductEntity> CREATOR = new Parcelable.Creator<SJProductEntity>() {
        /* class com.slzhibo.library.model.SJProductEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public SJProductEntity createFromParcel(Parcel parcel) {
            return new SJProductEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SJProductEntity[] newArray(int i) {
            return new SJProductEntity[i];
        }
    };
    public String anchorAvatar;
    public String anchorName;
    public String liveId;
    public String liveStatus;
    public String productImage;
    public String productName;
    public String soldNum = "0";

    public int describeContents() {
        return 0;
    }

    protected SJProductEntity(Parcel parcel) {
        this.soldNum = parcel.readString();
        this.anchorAvatar = parcel.readString();
        this.productName = parcel.readString();
        this.liveId = parcel.readString();
        this.liveStatus = parcel.readString();
        this.productImage = parcel.readString();
        this.anchorName = parcel.readString();
    }

    public SJProductEntity() {
    }

    public boolean hasLive() {
        return TextUtils.equals("1", this.liveStatus);
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.soldNum);
        parcel.writeString(this.anchorAvatar);
        parcel.writeString(this.productName);
        parcel.writeString(this.liveId);
        parcel.writeString(this.liveStatus);
        parcel.writeString(this.productImage);
        parcel.writeString(this.anchorName);
    }
}
