package com.seven.movie.lvideo.mvp.model.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes14.dex */
public class TagBean implements Parcelable {
    public static final Parcelable.Creator<TagBean> CREATOR = new Parcelable.Creator<TagBean>() { // from class: com.seven.movie.lvideo.mvp.model.entity.TagBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TagBean createFromParcel(Parcel parcel) {
            return new TagBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TagBean[] newArray(int i) {
            return new TagBean[i];
        }
    };
    private int hotPosition;

    /* renamed from: id */
    private int f2407id;
    private String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getId() {
        return this.f2407id;
    }

    public void setId(int i) {
        this.f2407id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getHotPosition() {
        return this.hotPosition;
    }

    public void setHotPosition(int i) {
        this.hotPosition = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2407id);
        parcel.writeString(this.name);
        parcel.writeInt(this.hotPosition);
    }

    public TagBean() {
    }

    protected TagBean(Parcel parcel) {
        this.f2407id = parcel.readInt();
        this.name = parcel.readString();
        this.hotPosition = parcel.readInt();
    }
}
