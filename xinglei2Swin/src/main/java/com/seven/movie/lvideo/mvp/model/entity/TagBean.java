package com.seven.movie.lvideo.mvp.model.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class TagBean implements Parcelable {
    public static final Creator<TagBean> CREATOR = new Creator<TagBean>() {
        public TagBean createFromParcel(Parcel parcel) {
            return new TagBean(parcel);
        }

        public TagBean[] newArray(int i) {
            return new TagBean[i];
        }
    };
    private int hotPosition;
    private int id;
    private String name;

    public int describeContents() {
        return 0;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getHotPosition() {
        return this.hotPosition;
    }

    public void setHotPosition(int i) {
        this.hotPosition = i;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeInt(this.hotPosition);
    }

    protected TagBean(Parcel parcel) {
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.hotPosition = parcel.readInt();
    }
}
