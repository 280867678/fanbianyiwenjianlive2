package com.seven.movie.commonservice.lvideo.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class SearchTypep implements Parcelable {
    public static final Creator<SearchTypep> CREATOR = new Creator<SearchTypep>() {
        public SearchTypep createFromParcel(Parcel parcel) {
            return new SearchTypep(parcel);
        }

        public SearchTypep[] newArray(int i) {
            return new SearchTypep[i];
        }
    };
    private int id;
    private String imgUrl;
    private boolean isSelect;
    private int level;
    private String name;
    private int state;

    public int describeContents() {
        return 0;
    }

    public SearchTypep(int i, String str) {
        this.id = i;
        this.name = str;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.imgUrl);
        parcel.writeByte(this.isSelect);
        parcel.writeInt(this.state);
    }

    protected SearchTypep(Parcel parcel) {
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.imgUrl = parcel.readString();
        this.isSelect = parcel.readByte() != (byte) 0;
        this.state = parcel.readInt();
    }
}
