package com.seven.movie.commonservice.ad.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.google.gson.annotations.SerializedName;
import kotlin.text.Typography;

public class IpfsMapBean implements Parcelable {
    public static final Creator<IpfsMapBean> CREATOR = new Creator<IpfsMapBean>() {
        public IpfsMapBean createFromParcel(Parcel parcel) {
            return new IpfsMapBean(parcel);
        }

        public IpfsMapBean[] newArray(int i) {
            return new IpfsMapBean[i];
        }
    };
    private String free;
    @SerializedName("1080P")
    private String v1080P;
    @SerializedName("360P")
    private String v360P;
    @SerializedName("480P")
    private String v480P;
    @SerializedName("720P")
    private String v720P;

    public int describeContents() {
        return 0;
    }

    public String getFree() {
        return this.free;
    }

    public void setFree(String str) {
        this.free = str;
    }

    public String getV360P() {
        return this.v360P;
    }

    public void setV360P(String str) {
        this.v360P = str;
    }

    public String getV480P() {
        return this.v480P;
    }

    public void setV480P(String str) {
        this.v480P = str;
    }

    public String getV720P() {
        return this.v720P;
    }

    public void setV720P(String str) {
        this.v720P = str;
    }

    public String getV1080P() {
        return this.v1080P;
    }

    public void setV1080P(String str) {
        this.v1080P = str;
    }

    public String getLabel(int i) {
        if (i == 1) {
            return this.v360P;
        }
        if (i == 2) {
            return this.v480P;
        }
        if (i != 3) {
            return i != 4 ? "" : this.v1080P;
        } else {
            return this.v720P;
        }
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.v360P);
        parcel.writeString(this.v480P);
        parcel.writeString(this.v720P);
        parcel.writeString(this.v1080P);
        parcel.writeString(this.free);
    }

    protected IpfsMapBean(Parcel parcel) {
        this.v360P = parcel.readString();
        this.v480P = parcel.readString();
        this.v720P = parcel.readString();
        this.v1080P = parcel.readString();
        this.free = parcel.readString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"v360P\":\"");
        stringBuilder.append(this.v360P);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"v480P\":\"");
        stringBuilder.append(this.v480P);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"v720P\":\"");
        stringBuilder.append(this.v720P);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"v1080P\":\"");
        stringBuilder.append(this.v1080P);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"free\":\"");
        stringBuilder.append(this.free);
        stringBuilder.append(Typography.quote);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
