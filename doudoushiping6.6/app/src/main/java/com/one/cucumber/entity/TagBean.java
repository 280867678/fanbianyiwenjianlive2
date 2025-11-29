package com.one.cucumber.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class TagBean implements Parcelable {
    public static final Parcelable.Creator<TagBean> CREATOR = new Parcelable.Creator<TagBean>() { // from class: com.one.cucumber.entity.TagBean.1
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

    /* renamed from: id */
    private int f29557id;
    private String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TagBean() {
    }

    public TagBean(int i, String str) {
        this.f29557id = i;
        this.name = str;
    }

    protected TagBean(Parcel parcel) {
        this.f29557id = parcel.readInt();
        this.name = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f29557id);
        parcel.writeString(this.name);
    }

    public int getId() {
        return this.f29557id;
    }

    public void setId(int i) {
        this.f29557id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "TagBean{id=" + this.f29557id + ", name='" + this.name + "'}";
    }
}
