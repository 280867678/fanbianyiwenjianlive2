package com.seven.movie.commonservice.p069ad.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.seven.movie.commonservice.ad.bean.ResourceEntity */
/* loaded from: classes10.dex */
public class ResourceEntity implements Parcelable {
    public static final Parcelable.Creator<ResourceEntity> CREATOR = new Parcelable.Creator<ResourceEntity>() { // from class: com.seven.movie.commonservice.ad.bean.ResourceEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ResourceEntity createFromParcel(Parcel parcel) {
            return new ResourceEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ResourceEntity[] newArray(int i) {
            return new ResourceEntity[i];
        }
    };
    private String name;
    private int resolution;
    private long size;
    private String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public ResourceEntity(String str, String str2, long j, int i) {
        this.name = str;
        this.url = str2;
        this.size = j;
        this.resolution = i;
    }

    public int getResolution() {
        return this.resolution;
    }

    public void setResolution(int i) {
        this.resolution = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.url);
        parcel.writeLong(this.size);
        parcel.writeInt(this.resolution);
    }

    protected ResourceEntity(Parcel parcel) {
        this.name = parcel.readString();
        this.url = parcel.readString();
        this.size = parcel.readLong();
        this.resolution = parcel.readInt();
    }
}
