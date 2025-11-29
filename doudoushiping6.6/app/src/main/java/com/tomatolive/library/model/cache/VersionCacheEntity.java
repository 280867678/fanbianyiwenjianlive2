package com.tomatolive.library.model.cache;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public class VersionCacheEntity implements Parcelable {
    public static final Parcelable.Creator<VersionCacheEntity> CREATOR = new Parcelable.Creator<VersionCacheEntity>() { // from class: com.tomatolive.library.model.cache.VersionCacheEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VersionCacheEntity createFromParcel(Parcel parcel) {
            return new VersionCacheEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VersionCacheEntity[] newArray(int i) {
            return new VersionCacheEntity[i];
        }
    };
    private long createTime;

    /* renamed from: v */
    private String f49002v;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getVersion() {
        return this.f49002v;
    }

    public void setVersion(String str) {
        this.f49002v = str;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public String toString() {
        return "VersionCacheEntity{v='" + this.f49002v + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f49002v);
        parcel.writeLong(this.createTime);
    }

    public VersionCacheEntity() {
    }

    protected VersionCacheEntity(Parcel parcel) {
        this.f49002v = parcel.readString();
        this.createTime = parcel.readLong();
    }
}
