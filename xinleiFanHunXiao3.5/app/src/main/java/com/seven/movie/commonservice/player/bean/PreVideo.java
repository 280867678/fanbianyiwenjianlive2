package com.seven.movie.commonservice.player.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.text.Typography;

/* loaded from: classes10.dex */
public class PreVideo implements Parcelable {
    public static final Parcelable.Creator<PreVideo> CREATOR = new Parcelable.Creator<PreVideo>() { // from class: com.seven.movie.commonservice.player.bean.PreVideo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PreVideo createFromParcel(Parcel parcel) {
            return new PreVideo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PreVideo[] newArray(int i) {
            return new PreVideo[i];
        }
    };
    private String addr;
    private long expiration;
    private int vodId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected PreVideo(Parcel parcel) {
        this.vodId = parcel.readInt();
        this.addr = parcel.readString();
        this.expiration = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.vodId);
        parcel.writeString(this.addr);
        parcel.writeLong(this.expiration);
    }

    public int getVodId() {
        return this.vodId;
    }

    public void setVodId(int i) {
        this.vodId = i;
    }

    public String getAddr() {
        return this.addr;
    }

    public void setAddr(String str) {
        this.addr = str;
    }

    public long getExpiration() {
        return this.expiration;
    }

    public void setExpiration(long j) {
        this.expiration = j;
    }

    public String toString() {
        return "{\"vodId\":" + this.vodId + ",\"addr\":\"" + this.addr + Typography.quote + ",\"expiration\":" + this.expiration + '}';
    }
}
