package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

public class BaseUserEntity implements Parcelable {
    public static final Creator<BaseUserEntity> CREATOR = new Creator<BaseUserEntity>() {
        public BaseUserEntity createFromParcel(Parcel parcel) {
            return new BaseUserEntity(parcel);
        }

        public BaseUserEntity[] newArray(int i) {
            return new BaseUserEntity[i];
        }
    };
    public String appId;
    public String avatar;
    public String enterLivePermission;
    public String exp;
    public String expGrade;
    public String guardType;
    public String isEnterHide;
    public String isLiving;
    public String isRankHide;
    public String liveId;
    public String liveStatus;
    @SerializedName("userName")
    public String name;
    public String nextGradeExp;
    public String nickname;
    public int nobilityType = 0;
    public String openId;
    public String role;
    public String sex;
    public String signature;
    public String userId;
    public String userRole;

    public int describeContents() {
        return 0;
    }

    public BaseUserEntity() {
        String str = "";
        this.userId = str;
        this.avatar = str;
        this.isRankHide = str;
        this.isEnterHide = str;
        this.enterLivePermission = str;
        this.exp = str;
        this.expGrade = str;
        this.nextGradeExp = str;
        this.guardType = str;
        String str2 = "0";
        this.isLiving = str2;
        this.liveStatus = str2;
        this.openId = str;
        this.appId = str;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public boolean isRankHideBoolean() {
        return TextUtils.equals(this.isRankHide, String.valueOf(1));
    }

    public boolean isLiveEnterHideBoolean() {
        return TextUtils.equals(this.isEnterHide, String.valueOf(1));
    }

    public boolean isEnterLivePermissionBoolean() {
        if (TextUtils.isEmpty(this.enterLivePermission)) {
            return true;
        }
        return TextUtils.equals(this.enterLivePermission, "1");
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.userId);
        parcel.writeString(this.nickname);
        parcel.writeString(this.name);
        parcel.writeString(this.avatar);
        parcel.writeString(this.sex);
        parcel.writeString(this.role);
        parcel.writeString(this.signature);
        parcel.writeString(this.userRole);
        parcel.writeString(this.isRankHide);
        parcel.writeString(this.isEnterHide);
        parcel.writeString(this.enterLivePermission);
        parcel.writeString(this.exp);
        parcel.writeString(this.expGrade);
        parcel.writeString(this.nextGradeExp);
        parcel.writeString(this.guardType);
        parcel.writeInt(this.nobilityType);
        parcel.writeString(this.liveId);
        parcel.writeString(this.isLiving);
        parcel.writeString(this.liveStatus);
        parcel.writeString(this.openId);
        parcel.writeString(this.appId);
    }

    protected BaseUserEntity(Parcel parcel) {
        String str = "";
        this.userId = str;
        this.avatar = str;
        this.isRankHide = str;
        this.isEnterHide = str;
        this.enterLivePermission = str;
        this.exp = str;
        this.expGrade = str;
        this.nextGradeExp = str;
        this.guardType = str;
        String str2 = "0";
        this.isLiving = str2;
        this.liveStatus = str2;
        this.openId = str;
        this.appId = str;
        this.userId = parcel.readString();
        this.nickname = parcel.readString();
        this.name = parcel.readString();
        this.avatar = parcel.readString();
        this.sex = parcel.readString();
        this.role = parcel.readString();
        this.signature = parcel.readString();
        this.userRole = parcel.readString();
        this.isRankHide = parcel.readString();
        this.isEnterHide = parcel.readString();
        this.enterLivePermission = parcel.readString();
        this.exp = parcel.readString();
        this.expGrade = parcel.readString();
        this.nextGradeExp = parcel.readString();
        this.guardType = parcel.readString();
        this.nobilityType = parcel.readInt();
        this.liveId = parcel.readString();
        this.isLiving = parcel.readString();
        this.liveStatus = parcel.readString();
        this.openId = parcel.readString();
        this.appId = parcel.readString();
    }
}
