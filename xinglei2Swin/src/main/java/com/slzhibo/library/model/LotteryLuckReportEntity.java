package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public class LotteryLuckReportEntity extends PropConfigEntity {
    public static final Creator<LotteryLuckReportEntity> CREATOR = new Creator<LotteryLuckReportEntity>() {
        public LotteryLuckReportEntity createFromParcel(Parcel parcel) {
            return new LotteryLuckReportEntity(parcel);
        }

        public LotteryLuckReportEntity[] newArray(int i) {
            return new LotteryLuckReportEntity[i];
        }
    };
    public String drawWay;
    public String userName;

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.userName);
        parcel.writeString(this.drawWay);
    }

    protected LotteryLuckReportEntity(Parcel parcel) {
        super(parcel);
        this.userName = parcel.readString();
        this.drawWay = parcel.readString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryLuckReportEntity{userName='");
        stringBuilder.append(this.userName);
        stringBuilder.append('\'');
        stringBuilder.append(", drawWay='");
        stringBuilder.append(this.drawWay);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
