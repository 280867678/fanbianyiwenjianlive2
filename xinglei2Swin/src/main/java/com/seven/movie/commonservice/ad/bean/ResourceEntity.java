package com.seven.movie.commonservice.ad.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class ResourceEntity implements Parcelable {
    public static final Creator<ResourceEntity> CREATOR = new Creator<ResourceEntity>() {
        public ResourceEntity createFromParcel(Parcel parcel) {
            return new ResourceEntity(parcel);
        }

        public ResourceEntity[] newArray(int i) {
            return new ResourceEntity[i];
        }
    };
    private String name;
    private int resolution;
    private long size;
    private String url;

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
