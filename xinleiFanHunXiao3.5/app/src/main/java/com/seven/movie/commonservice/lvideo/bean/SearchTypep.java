package com.seven.movie.commonservice.lvideo.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class SearchTypep implements Parcelable {
    public static final Parcelable.Creator<SearchTypep> CREATOR = new Parcelable.Creator<SearchTypep>() { // from class: com.seven.movie.commonservice.lvideo.bean.SearchTypep.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchTypep createFromParcel(Parcel parcel) {
            return new SearchTypep(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SearchTypep[] newArray(int i) {
            return new SearchTypep[i];
        }
    };

    /* renamed from: id */
    private int f1947id;
    private String imgUrl;
    private boolean isSelect;
    private int level;
    private String name;
    private int state;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SearchTypep(int i, String str) {
        this.f1947id = i;
        this.name = str;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public int getId() {
        return this.f1947id;
    }

    public void setId(int i) {
        this.f1947id = i;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1947id);
        parcel.writeString(this.name);
        parcel.writeString(this.imgUrl);
        parcel.writeByte(this.isSelect ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.state);
    }

    public SearchTypep() {
    }

    protected SearchTypep(Parcel parcel) {
        this.f1947id = parcel.readInt();
        this.name = parcel.readString();
        this.imgUrl = parcel.readString();
        this.isSelect = parcel.readByte() != 0;
        this.state = parcel.readInt();
    }
}
