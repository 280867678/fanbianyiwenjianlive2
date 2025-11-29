package com.fanchen.imovie.entity.baidu;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanchen.imovie.entity.face.ISearchWord;

/* loaded from: classes.dex */
public class SearchHit implements Parcelable, ISearchWord {
    public static final Parcelable.Creator<SearchHit> CREATOR = new Parcelable.Creator<SearchHit>() { // from class: com.fanchen.imovie.entity.baidu.SearchHit.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchHit createFromParcel(Parcel parcel) {
            return new SearchHit(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchHit[] newArray(int i) {
            return new SearchHit[i];
        }
    };

    /* renamed from: q */
    public String f12826q;

    /* renamed from: t */
    public String f12827t;

    public SearchHit() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getQ() {
        return this.f12826q;
    }

    public String getT() {
        return this.f12827t;
    }

    public String getWord() {
        return this.f12826q;
    }

    public void setQ(String str) {
        this.f12826q = str;
    }

    public void setT(String str) {
        this.f12827t = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12826q);
        parcel.writeString(this.f12827t);
    }

    public SearchHit(Parcel parcel) {
        this.f12826q = parcel.readString();
        this.f12827t = parcel.readString();
    }
}
