package com.seven.movie.player.mvp.model.entity.rep;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class SearchTypeBean implements Parcelable {
    public static final Parcelable.Creator<SearchTypeBean> CREATOR = new Parcelable.Creator<SearchTypeBean>() { // from class: com.seven.movie.player.mvp.model.entity.rep.SearchTypeBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchTypeBean createFromParcel(Parcel parcel) {
            return new SearchTypeBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchTypeBean[] newArray(int i) {
            return new SearchTypeBean[i];
        }
    };

    /* renamed from: id */
    private int f2658id;
    private String imgUrl;
    private String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getId() {
        return this.f2658id;
    }

    public void setId(int i) {
        this.f2658id = i;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2658id);
        parcel.writeString(this.imgUrl);
        parcel.writeString(this.name);
    }

    public SearchTypeBean() {
    }

    protected SearchTypeBean(Parcel parcel) {
        this.f2658id = parcel.readInt();
        this.imgUrl = parcel.readString();
        this.name = parcel.readString();
    }
}
