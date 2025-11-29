package com.seven.movie.commonservice.p069ad.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.text.Typography;

/* renamed from: com.seven.movie.commonservice.ad.bean.IpfsMapBean */
/* loaded from: classes10.dex */
public class IpfsMapBean implements Parcelable {
    public static final Parcelable.Creator<IpfsMapBean> CREATOR = new Parcelable.Creator<IpfsMapBean>() { // from class: com.seven.movie.commonservice.ad.bean.IpfsMapBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IpfsMapBean createFromParcel(Parcel parcel) {
            return new IpfsMapBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IpfsMapBean[] newArray(int i) {
            return new IpfsMapBean[i];
        }
    };
    private String free;
    @SerializedName(VideoType.TYPE_V1080P_RESOLUTIO)
    private String v1080P;
    @SerializedName(VideoType.TYPE_V360P_RESOLUTION)
    private String v360P;
    @SerializedName(VideoType.TYPE_V480P_RESOLUTIO)
    private String v480P;
    @SerializedName(VideoType.TYPE_V720P_RESOLUTIO)
    private String v720P;

    @Override // android.os.Parcelable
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
        }
        return this.v720P;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.v360P);
        parcel.writeString(this.v480P);
        parcel.writeString(this.v720P);
        parcel.writeString(this.v1080P);
        parcel.writeString(this.free);
    }

    public IpfsMapBean() {
    }

    protected IpfsMapBean(Parcel parcel) {
        this.v360P = parcel.readString();
        this.v480P = parcel.readString();
        this.v720P = parcel.readString();
        this.v1080P = parcel.readString();
        this.free = parcel.readString();
    }

    public String toString() {
        return "{\"v360P\":\"" + this.v360P + Typography.quote + ",\"v480P\":\"" + this.v480P + Typography.quote + ",\"v720P\":\"" + this.v720P + Typography.quote + ",\"v1080P\":\"" + this.v1080P + Typography.quote + ",\"free\":\"" + this.free + Typography.quote + '}';
    }
}
