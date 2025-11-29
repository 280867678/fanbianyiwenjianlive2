package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class LotteryBoomDetailEntity implements Parcelable {
    public static final Creator<LotteryBoomDetailEntity> CREATOR = new Creator<LotteryBoomDetailEntity>() {
        public LotteryBoomDetailEntity createFromParcel(Parcel parcel) {
            return new LotteryBoomDetailEntity(parcel);
        }

        public LotteryBoomDetailEntity[] newArray(int i) {
            return new LotteryBoomDetailEntity[i];
        }
    };
    public int boomMultiple;
    public String boomPropUrl;
    public int boomRemainTime;
    public int boomStatus = -1;
    public int boomTotalTime;

    public int describeContents() {
        return 0;
    }

    public String getBoomMultipleStr() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("x");
        stringBuilder.append(this.boomMultiple);
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryBoomDetailEntity{boomStatus=");
        stringBuilder.append(this.boomStatus);
        stringBuilder.append(", boomRemainTime=");
        stringBuilder.append(this.boomRemainTime);
        stringBuilder.append(", boomTotalTime=");
        stringBuilder.append(this.boomTotalTime);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.boomStatus);
        parcel.writeInt(this.boomMultiple);
        parcel.writeString(this.boomPropUrl);
        parcel.writeInt(this.boomRemainTime);
        parcel.writeInt(this.boomTotalTime);
    }

    protected LotteryBoomDetailEntity(Parcel parcel) {
        this.boomStatus = parcel.readInt();
        this.boomMultiple = parcel.readInt();
        this.boomPropUrl = parcel.readString();
        this.boomRemainTime = parcel.readInt();
        this.boomTotalTime = parcel.readInt();
    }
}
