package com.seven.movie.player.mvp.model.entity.rep;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class SearchTypeBean implements Parcelable {
    public static final Creator<SearchTypeBean> CREATOR = new Creator<SearchTypeBean>() {
        public SearchTypeBean createFromParcel(Parcel parcel) {
            return new SearchTypeBean(parcel);
        }

        public SearchTypeBean[] newArray(int i) {
            return new SearchTypeBean[i];
        }
    };
    private int id;
    private String imgUrl;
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

    public String getImgUrl() {
        return this.imgUrl;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.imgUrl);
        parcel.writeString(this.name);
    }

    protected SearchTypeBean(Parcel parcel) {
        this.id = parcel.readInt();
        this.imgUrl = parcel.readString();
        this.name = parcel.readString();
    }
}
