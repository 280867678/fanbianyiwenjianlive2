package com.seven.movie.lvideo.mvp.model.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes13.dex */
public class SortAreaRule implements Parcelable {
    public static final Parcelable.Creator<SortAreaRule> CREATOR = new Parcelable.Creator<SortAreaRule>() { // from class: com.seven.movie.lvideo.mvp.model.entity.SortAreaRule.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SortAreaRule createFromParcel(Parcel parcel) {
            return new SortAreaRule(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SortAreaRule[] newArray(int i) {
            return new SortAreaRule[i];
        }
    };
    private int queryRule;

    @Override // android.os.Parcelable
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.queryRule);
    }
}
