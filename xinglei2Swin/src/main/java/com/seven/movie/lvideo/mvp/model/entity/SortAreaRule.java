package com.seven.movie.lvideo.mvp.model.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class SortAreaRule implements Parcelable {
    public static final Creator<SortAreaRule> CREATOR = new Creator<SortAreaRule>() {
        public SortAreaRule createFromParcel(Parcel parcel) {
            return new SortAreaRule(parcel);
        }

        public SortAreaRule[] newArray(int i) {
            return new SortAreaRule[i];
        }
    };
    private int queryRule;

    public int describeContents() {
        return 0;
    }

    public SortAreaRule(int i) {
        this.queryRule = i;
    }

    protected SortAreaRule(Parcel parcel) {
        this.queryRule = parcel.readInt();
    }

    public int getQueryRule() {
        return this.queryRule;
    }

    public void setQueryRule(int i) {
        this.queryRule = i;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.queryRule);
    }
}
