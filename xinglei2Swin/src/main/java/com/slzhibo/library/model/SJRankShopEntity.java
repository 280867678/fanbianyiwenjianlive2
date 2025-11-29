package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.slzhibo.library.utils.AppUtils;

public class SJRankShopEntity implements Parcelable {
    public static final Creator<SJRankShopEntity> CREATOR = new Creator<SJRankShopEntity>() {
        public SJRankShopEntity createFromParcel(Parcel parcel) {
            return new SJRankShopEntity(parcel);
        }

        public SJRankShopEntity[] newArray(int i) {
            return new SJRankShopEntity[i];
        }
    };
    public String anchorAvatar;
    public String anchorName;
    public String liveId;
    public String liveStatus;
    public String productNum;
    public String soldScore;

    public int describeContents() {
        return 0;
    }

    public SJRankShopEntity() {
        String str = "0";
        this.productNum = str;
        this.soldScore = str;
    }

    public boolean hasLive() {
        return TextUtils.equals("1", this.liveStatus);
    }

    public String getSoldScore() {
        return AppUtils.formatTenThousandUnit(this.soldScore);
    }

    protected SJRankShopEntity(Parcel parcel) {
        String str = "0";
        this.productNum = str;
        this.soldScore = str;
        this.anchorAvatar = parcel.readString();
        this.anchorName = parcel.readString();
        this.productNum = parcel.readString();
        this.soldScore = parcel.readString();
        this.liveStatus = parcel.readString();
        this.liveId = parcel.readString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.anchorAvatar);
        parcel.writeString(this.anchorName);
        parcel.writeString(this.productNum);
        parcel.writeString(this.soldScore);
        parcel.writeString(this.liveStatus);
        parcel.writeString(this.liveId);
    }
}
