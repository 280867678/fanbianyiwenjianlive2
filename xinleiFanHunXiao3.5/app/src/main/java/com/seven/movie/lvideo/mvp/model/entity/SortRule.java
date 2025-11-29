package com.seven.movie.lvideo.mvp.model.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes14.dex */
public class SortRule implements Parcelable {
    public static final Parcelable.Creator<SortRule> CREATOR = new Parcelable.Creator<SortRule>() { // from class: com.seven.movie.lvideo.mvp.model.entity.SortRule.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SortRule createFromParcel(Parcel parcel) {
            return new SortRule(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SortRule[] newArray(int i) {
            return new SortRule[i];
        }
    };
    private int sortRule;
    private String tagName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SortRule(int i, String str) {
        this.sortRule = i;
        this.tagName = str;
    }

    protected SortRule(Parcel parcel) {
        this.sortRule = parcel.readInt();
        this.tagName = parcel.readString();
    }

    public int getSortRule() {
        return this.sortRule;
    }

    public void setSortRule(int i) {
        this.sortRule = i;
    }

    public String getTagName() {
        return this.tagName;
    }

    public void setTagName(String str) {
        this.tagName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.sortRule);
        parcel.writeString(this.tagName);
    }
}
