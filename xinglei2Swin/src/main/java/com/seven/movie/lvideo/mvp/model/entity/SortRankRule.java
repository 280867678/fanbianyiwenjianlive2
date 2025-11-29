package com.seven.movie.lvideo.mvp.model.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class SortRankRule implements Parcelable {
    public static final Creator<SortRankRule> CREATOR = new Creator<SortRankRule>() {
        public SortRankRule createFromParcel(Parcel parcel) {
            return new SortRankRule(parcel);
        }

        public SortRankRule[] newArray(int i) {
            return new SortRankRule[i];
        }
    };
    public static int TYPE_COMMENT = 5;
    public static int TYPE_LIKE = 4;
    public static int TYPE_NEW = 6;
    public static int TYPE_PLAY = 2;
    private int dateType;
    private int queryType;

    public int describeContents() {
        return 0;
    }

    public SortRankRule(int i, int i2) {
        this.dateType = i;
        this.queryType = i2;
    }

    protected SortRankRule(Parcel parcel) {
        this.dateType = parcel.readInt();
        this.queryType = parcel.readInt();
    }

    public int getDateType() {
        return this.dateType;
    }

    public void setDateType(int i) {
        this.dateType = i;
    }

    public int getQueryType() {
        return this.queryType;
    }

    public void setQueryType(int i) {
        this.queryType = i;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.dateType);
        parcel.writeInt(this.queryType);
    }
}
