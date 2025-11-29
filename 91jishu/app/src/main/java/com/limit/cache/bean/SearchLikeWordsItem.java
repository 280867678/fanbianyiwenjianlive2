package com.limit.cache.bean;

import android.os.Parcel;
import android.os.Parcelable;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class SearchLikeWordsItem implements Parcelable {
    public static final Parcelable.Creator<SearchLikeWordsItem> CREATOR = new Creator();
    private String title;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<SearchLikeWordsItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final SearchLikeWordsItem mo26649createFromParcel(Parcel parcel) {
            C7261l.m1863e(parcel, "parcel");
            return new SearchLikeWordsItem(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final SearchLikeWordsItem[] mo26650newArray(int i) {
            return new SearchLikeWordsItem[i];
        }
    }

    public SearchLikeWordsItem(String str) {
        this.title = str;
    }

    public static /* synthetic */ SearchLikeWordsItem copy$default(SearchLikeWordsItem searchLikeWordsItem, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchLikeWordsItem.title;
        }
        return searchLikeWordsItem.copy(str);
    }

    public final String component1() {
        return this.title;
    }

    public final SearchLikeWordsItem copy(String str) {
        return new SearchLikeWordsItem(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchLikeWordsItem) && C7261l.m1867a(this.title, ((SearchLikeWordsItem) obj).title);
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "SearchLikeWordsItem(title=" + ((Object) this.title) + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7261l.m1863e(parcel, "out");
        parcel.writeString(this.title);
    }
}
