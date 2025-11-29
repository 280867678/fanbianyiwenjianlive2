package com.seven.movie.commonservice.lvideo.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class TranscodeBean implements Parcelable {
    public static final Parcelable.Creator<TranscodeBean> CREATOR = new Parcelable.Creator<TranscodeBean>() { // from class: com.seven.movie.commonservice.lvideo.bean.TranscodeBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranscodeBean createFromParcel(Parcel parcel) {
            return new TranscodeBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TranscodeBean[] newArray(int i) {
            return new TranscodeBean[i];
        }
    };
    private String moviePath;
    private int rotate;
    private int transcode;
    private int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public String getMoviePath() {
        return this.moviePath;
    }

    public void setMoviePath(String str) {
        this.moviePath = str;
    }

    public int getTranscode() {
        return this.transcode;
    }

    public void setTranscode(int i) {
        this.transcode = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.moviePath);
        parcel.writeInt(this.transcode);
        parcel.writeInt(this.rotate);
    }

    public TranscodeBean() {
    }

    protected TranscodeBean(Parcel parcel) {
        this.moviePath = parcel.readString();
        this.transcode = parcel.readInt();
        this.rotate = parcel.readInt();
    }
}
