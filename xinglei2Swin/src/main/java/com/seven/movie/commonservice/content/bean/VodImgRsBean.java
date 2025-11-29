package com.seven.movie.commonservice.content.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;

public class VodImgRsBean implements Parcelable {
    public static final Creator<VodImgRsBean> CREATOR = new Creator<VodImgRsBean>() {
        public VodImgRsBean createFromParcel(Parcel parcel) {
            return new VodImgRsBean(parcel);
        }

        public VodImgRsBean[] newArray(int i) {
            return new VodImgRsBean[i];
        }
    };
    private String cycleLarge;
    private String horizontalLarge;
    private String horizontalPath;
    private String verticalLarge;
    private String verticallyPath;

    public int describeContents() {
        return 0;
    }

    public String getHorizontalPath() {
        return this.horizontalPath;
    }

    public void setHorizontalPath(String str) {
        this.horizontalPath = str;
    }

    public String getVerticallyPath() {
        return this.verticallyPath;
    }

    public void setVerticallyPath(String str) {
        this.verticallyPath = str;
    }

    public String getCycleLarge() {
        return this.cycleLarge;
    }

    public void setCycleLarge(String str) {
        this.cycleLarge = str;
    }

    public String getHorizontalLarge() {
        return this.horizontalLarge;
    }

    public void setHorizontalLarge(String str) {
        this.horizontalLarge = str;
    }

    public String getVerticalLarge() {
        return this.verticalLarge;
    }

    public void setVerticalLarge(String str) {
        this.verticalLarge = str;
    }

    public String getImgUrl() {
        if (TextUtils.isEmpty(this.verticalLarge)) {
            return !TextUtils.isEmpty(this.horizontalLarge) ? this.horizontalLarge : "";
        } else {
            return this.verticalLarge;
        }
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.cycleLarge);
        parcel.writeString(this.horizontalLarge);
        parcel.writeString(this.verticalLarge);
    }

    protected VodImgRsBean(Parcel parcel) {
        this.cycleLarge = parcel.readString();
        this.horizontalLarge = parcel.readString();
        this.verticalLarge = parcel.readString();
    }
}
