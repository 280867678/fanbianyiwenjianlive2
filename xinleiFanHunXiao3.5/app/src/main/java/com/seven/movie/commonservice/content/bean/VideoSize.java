package com.seven.movie.commonservice.content.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.seven.movie.commonservice.p069ad.bean.VideoType;

/* loaded from: classes10.dex */
public class VideoSize implements Parcelable {
    public static final Parcelable.Creator<VideoSize> CREATOR = new Parcelable.Creator<VideoSize>() { // from class: com.seven.movie.commonservice.content.bean.VideoSize.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VideoSize createFromParcel(Parcel parcel) {
            return new VideoSize(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VideoSize[] newArray(int i) {
            return new VideoSize[i];
        }
    };
    private Integer free;
    @SerializedName(VideoType.TYPE_V1080P_RESOLUTIO)
    private Integer v1080P;
    @SerializedName(VideoType.TYPE_V360P_RESOLUTION)
    private Integer v360P;
    @SerializedName(VideoType.TYPE_V480P_RESOLUTIO)
    private Integer v480P;
    @SerializedName(VideoType.TYPE_V720P_RESOLUTIO)
    private Integer v720P;

    @Override // android.os.Parcelable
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.v360P);
        parcel.writeValue(this.v480P);
        parcel.writeValue(this.v720P);
        parcel.writeValue(this.v1080P);
        parcel.writeValue(this.free);
    }

    public VideoSize() {
    }

    protected VideoSize(Parcel parcel) {
        this.v360P = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.v480P = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.v720P = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.v1080P = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.free = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }

    public String toString() {
        return "{\"v360P\":" + this.v360P + ",\"v480P\":" + this.v480P + ",\"v720P\":" + this.v720P + ",\"v1080P\":" + this.v1080P + ",\"free\":" + this.free + '}';
    }
}
