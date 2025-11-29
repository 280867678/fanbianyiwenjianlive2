package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;

public class WatermarkConfigEntity implements Parcelable {
    public static final Creator<WatermarkConfigEntity> CREATOR = new Creator<WatermarkConfigEntity>() {
        public WatermarkConfigEntity createFromParcel(Parcel parcel) {
            return new WatermarkConfigEntity(parcel);
        }

        public WatermarkConfigEntity[] newArray(int i) {
            return new WatermarkConfigEntity[i];
        }
    };
    public String dateState;
    public String downloadUrl;
    public String liveIdState;
    public String logoUrl;
    public String platform = "";

    public int describeContents() {
        return 0;
    }

    public boolean isEnableLiveRoom() {
        return TextUtils.equals(this.liveIdState, "1");
    }

    public boolean isEnableDate() {
        return TextUtils.equals(this.dateState, "1");
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.dateState);
        parcel.writeString(this.liveIdState);
        parcel.writeString(this.platform);
        parcel.writeString(this.logoUrl);
        parcel.writeString(this.downloadUrl);
    }

    protected WatermarkConfigEntity(Parcel parcel) {
        this.dateState = parcel.readString();
        this.liveIdState = parcel.readString();
        this.platform = parcel.readString();
        this.logoUrl = parcel.readString();
        this.downloadUrl = parcel.readString();
    }
}
