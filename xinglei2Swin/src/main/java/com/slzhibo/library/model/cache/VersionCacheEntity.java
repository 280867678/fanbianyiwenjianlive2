package com.slzhibo.library.model.cache;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class VersionCacheEntity implements Parcelable {
    public static final Creator<VersionCacheEntity> CREATOR = new Creator<VersionCacheEntity>() {
        public VersionCacheEntity createFromParcel(Parcel parcel) {
            return new VersionCacheEntity(parcel);
        }

        public VersionCacheEntity[] newArray(int i) {
            return new VersionCacheEntity[i];
        }
    };
    private long createTime;
    private String v;

    public int describeContents() {
        return 0;
    }

    public String getVersion() {
        return this.v;
    }

    public void setVersion(String str) {
        this.v = str;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VersionCacheEntity{v='");
        stringBuilder.append(this.v);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.v);
        parcel.writeLong(this.createTime);
    }

    protected VersionCacheEntity(Parcel parcel) {
        this.v = parcel.readString();
        this.createTime = parcel.readLong();
    }
}
