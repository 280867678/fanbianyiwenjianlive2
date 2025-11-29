package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

public class MLInviteInfoEntity implements Parcelable {
    public static final Parcelable.Creator<MLInviteInfoEntity> CREATOR = new Parcelable.Creator<MLInviteInfoEntity>() {
        /* class com.slzhibo.library.model.MLInviteInfoEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public MLInviteInfoEntity createFromParcel(Parcel parcel) {
            return new MLInviteInfoEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public MLInviteInfoEntity[] newArray(int i) {
            return new MLInviteInfoEntity[i];
        }
    };
    public String callSign;
    public String inviteeAvatar;
    public String inviteeId;
    public String inviteeNickname;
    public String inviterAvatar;
    public String inviterId;
    public String inviterNickname;
    public String isFollow;
    public String videoCallNo;
    public String videoCallUnitPrice;
    public String videoId;

    public int describeContents() {
        return 0;
    }

    public MLInviteInfoEntity() {
    }

    public boolean isFollowFlag() {
        return TextUtils.equals("1", this.isFollow);
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.videoCallNo);
        parcel.writeString(this.inviterId);
        parcel.writeString(this.inviterAvatar);
        parcel.writeString(this.inviterNickname);
        parcel.writeString(this.inviteeId);
        parcel.writeString(this.inviteeAvatar);
        parcel.writeString(this.inviteeNickname);
        parcel.writeString(this.videoCallUnitPrice);
        parcel.writeString(this.callSign);
        parcel.writeString(this.videoId);
        parcel.writeString(this.isFollow);
    }

    protected MLInviteInfoEntity(Parcel parcel) {
        this.videoCallNo = parcel.readString();
        this.inviterId = parcel.readString();
        this.inviterAvatar = parcel.readString();
        this.inviterNickname = parcel.readString();
        this.inviteeId = parcel.readString();
        this.inviteeAvatar = parcel.readString();
        this.inviteeNickname = parcel.readString();
        this.videoCallUnitPrice = parcel.readString();
        this.callSign = parcel.readString();
        this.videoId = parcel.readString();
        this.isFollow = parcel.readString();
    }
}
