package com.seven.movie.lvideo.mvp.model.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
public class SortRankRule implements Parcelable {
    public static final Parcelable.Creator<SortRankRule> CREATOR = new Parcelable.Creator<SortRankRule>() { // from class: com.seven.movie.lvideo.mvp.model.entity.SortRankRule.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SortRankRule createFromParcel(Parcel parcel) {
            return new SortRankRule(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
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

    @Override // android.os.Parcelable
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.dateType);
        parcel.writeInt(this.queryType);
    }
}
