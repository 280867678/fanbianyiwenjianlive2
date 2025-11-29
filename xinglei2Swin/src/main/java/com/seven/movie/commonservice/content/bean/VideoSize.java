package com.seven.movie.commonservice.content.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.google.gson.annotations.SerializedName;

public class VideoSize implements Parcelable {
    public static final Creator<VideoSize> CREATOR = new Creator<VideoSize>() {
        public VideoSize createFromParcel(Parcel parcel) {
            return new VideoSize(parcel);
        }

        public VideoSize[] newArray(int i) {
            return new VideoSize[i];
        }
    };
    private Integer free;
    @SerializedName("1080P")
    private Integer v1080P;
    @SerializedName("360P")
    private Integer v360P;
    @SerializedName("480P")
    private Integer v480P;
    @SerializedName("720P")
    private Integer v720P;

    public int describeContents() {
        return 0;
    }

    public Integer getFree() {
        return this.free;
    }

    public void setFree(Integer num) {
        this.free = num;
    }

    public Integer getV360P() {
        return this.v360P;
    }

    public void setV360P(Integer num) {
        this.v360P = num;
    }

    public Integer getV480P() {
        return this.v480P;
    }

    public void setV480P(Integer num) {
        this.v480P = num;
    }

    public Integer getV720P() {
        return this.v720P;
    }

    public void setV720P(Integer num) {
        this.v720P = num;
    }

    public Integer getV1080P() {
        return this.v1080P;
    }

    public void setV1080P(Integer num) {
        this.v1080P = num;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.v360P);
        parcel.writeValue(this.v480P);
        parcel.writeValue(this.v720P);
        parcel.writeValue(this.v1080P);
        parcel.writeValue(this.free);
    }

    protected VideoSize(Parcel parcel) {
        this.v360P = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.v480P = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.v720P = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.v1080P = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.free = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"v360P\":");
        stringBuilder.append(this.v360P);
        stringBuilder.append(",\"v480P\":");
        stringBuilder.append(this.v480P);
        stringBuilder.append(",\"v720P\":");
        stringBuilder.append(this.v720P);
        stringBuilder.append(",\"v1080P\":");
        stringBuilder.append(this.v1080P);
        stringBuilder.append(",\"free\":");
        stringBuilder.append(this.free);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
