package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;

public class GuardItemEntity extends MyAccountEntity implements Parcelable {
    public static final Creator<GuardItemEntity> CREATOR = new Creator<GuardItemEntity>() {
        public GuardItemEntity createFromParcel(Parcel parcel) {
            return new GuardItemEntity(parcel);
        }

        public GuardItemEntity[] newArray(int i) {
            return new GuardItemEntity[i];
        }
    };
    public String anchorGuardCount;
    public String anchorId;
    public String anchorName;
    public String endTime;
    public String expGrade;
    public String guardRatio;
    public String guardType;
    public String id;
    public String isOpenWeekGuard;
    public String liveCount;
    public String name;
    public String totResult = "";
    public String type;
    public String userGuardExpireTime;
    public String userGuardType;

    public int describeContents() {
        return 0;
    }

    public boolean isOpenWeekGuardBoolean() {
        return TextUtils.equals(this.isOpenWeekGuard, "1");
    }

    public String getAccountBalance() {
        return super.getAccountBalance();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GuardItemEntity{anchorId='");
        stringBuilder.append(this.anchorId);
        stringBuilder.append('\'');
        stringBuilder.append(", guardRatio='");
        stringBuilder.append(this.guardRatio);
        stringBuilder.append('\'');
        stringBuilder.append(", expGrade='");
        stringBuilder.append(this.expGrade);
        stringBuilder.append('\'');
        stringBuilder.append(", userGuardType='");
        stringBuilder.append(this.userGuardType);
        stringBuilder.append('\'');
        stringBuilder.append(", userGuardExpireTime='");
        stringBuilder.append(this.userGuardExpireTime);
        stringBuilder.append('\'');
        stringBuilder.append(", liveCount='");
        stringBuilder.append(this.liveCount);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.anchorId);
        parcel.writeString(this.anchorName);
        parcel.writeString(this.guardRatio);
        parcel.writeString(this.expGrade);
        parcel.writeString(this.price);
        parcel.writeString(this.totResult);
        parcel.writeString(this.endTime);
        parcel.writeString(this.type);
        parcel.writeString(this.userGuardType);
        parcel.writeString(this.guardType);
        parcel.writeString(this.userGuardExpireTime);
        parcel.writeString(this.isOpenWeekGuard);
        parcel.writeString(this.anchorGuardCount);
        parcel.writeString(this.liveCount);
    }

    protected GuardItemEntity(Parcel parcel) {
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.anchorId = parcel.readString();
        this.anchorName = parcel.readString();
        this.guardRatio = parcel.readString();
        this.expGrade = parcel.readString();
        this.price = parcel.readString();
        this.totResult = parcel.readString();
        this.endTime = parcel.readString();
        this.type = parcel.readString();
        this.userGuardType = parcel.readString();
        this.guardType = parcel.readString();
        this.userGuardExpireTime = parcel.readString();
        this.isOpenWeekGuard = parcel.readString();
        this.anchorGuardCount = parcel.readString();
        this.liveCount = parcel.readString();
    }
}
