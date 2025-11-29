package com.slzhibo.library.model.cache;

import android.os.Parcel;
import android.os.Parcelable;

public class VersionCacheEntity implements Parcelable {
    public static final Parcelable.Creator<VersionCacheEntity> CREATOR = new Parcelable.Creator<VersionCacheEntity>() {
        /* class com.slzhibo.library.model.cache.VersionCacheEntity.C28871 */

        @Override // android.os.Parcelable.Creator
        public VersionCacheEntity createFromParcel(Parcel parcel) {
            return new VersionCacheEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public VersionCacheEntity[] newArray(int i) {
            return new VersionCacheEntity[i];
        }
    };
    private long createTime;

    /* renamed from: v */
    private String f1896v;

    public int describeContents() {
        return 0;
    }

    public String getVersion() {
        return this.f1896v;
    }

    public void setVersion(String str) {
        this.f1896v = str;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public String toString() {
        return "VersionCacheEntity{v='" + this.f1896v + '\'' + '}';
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1896v);
        parcel.writeLong(this.createTime);
    }

    public VersionCacheEntity() {
    }

    protected VersionCacheEntity(Parcel parcel) {
        this.f1896v = parcel.readString();
        this.createTime = parcel.readLong();
    }
}
