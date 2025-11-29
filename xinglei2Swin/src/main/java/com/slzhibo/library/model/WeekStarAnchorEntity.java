package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public class WeekStarAnchorEntity extends BaseUserEntity {
    public static final Creator<WeekStarAnchorEntity> CREATOR = new Creator<WeekStarAnchorEntity>() {
        public WeekStarAnchorEntity createFromParcel(Parcel parcel) {
            return new WeekStarAnchorEntity(parcel);
        }

        public WeekStarAnchorEntity[] newArray(int i) {
            return new WeekStarAnchorEntity[i];
        }
    };
    public String anchorId;
    public String anchorName;
    public String anchorStarGiftNum;
    public String giftName;
    public String giftNum;
    public String imgurl;
    public int rank = -1;
    public String starGiftNum;
    public String userStarGiftNum;

    public int describeContents() {
        return 0;
    }

    public WeekStarAnchorEntity() {
        String str = "0";
        this.giftNum = str;
        this.anchorStarGiftNum = str;
        this.userStarGiftNum = str;
        this.starGiftNum = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.anchorId);
        parcel.writeString(this.anchorName);
        parcel.writeString(this.giftName);
        parcel.writeString(this.giftNum);
        parcel.writeString(this.imgurl);
        parcel.writeString(this.anchorStarGiftNum);
        parcel.writeString(this.userStarGiftNum);
        parcel.writeString(this.starGiftNum);
        parcel.writeInt(this.rank);
    }

    protected WeekStarAnchorEntity(Parcel parcel) {
        super(parcel);
        String str = "0";
        this.giftNum = str;
        this.anchorStarGiftNum = str;
        this.userStarGiftNum = str;
        this.starGiftNum = str;
        this.anchorId = parcel.readString();
        this.anchorName = parcel.readString();
        this.giftName = parcel.readString();
        this.giftNum = parcel.readString();
        this.imgurl = parcel.readString();
        this.anchorStarGiftNum = parcel.readString();
        this.userStarGiftNum = parcel.readString();
        this.starGiftNum = parcel.readString();
        this.rank = parcel.readInt();
    }
}
