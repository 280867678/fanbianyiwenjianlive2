package com.one.tomato.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CircleList implements Parcelable {
    public static final Parcelable.Creator<CircleList> CREATOR = new Parcelable.Creator<CircleList>() { // from class: com.one.tomato.entity.CircleList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CircleList createFromParcel(Parcel parcel) {
            return new CircleList(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CircleList[] newArray(int i) {
            return new CircleList[i];
        }
    };
    private int blackFlag;
    private String brief;
    private int followFlag;
    private int id;
    private String logo;
    private String name;
    private int official;
    private int silenceFlag;

    public CircleList(int i) {
        this.id = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        CircleList circleList;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof CircleList) && (this == (circleList = (CircleList) obj) || this.id == circleList.getId());
    }

    public int getBlackFlag() {
        return this.blackFlag;
    }

    public String getBrief() {
        return this.brief;
    }

    public int getFollowFlag() {
        return this.followFlag;
    }

    public int getId() {
        return this.id;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public int getOfficial() {
        return this.official;
    }

    public int getSilenceFlag() {
        return this.silenceFlag;
    }

    public int hashCode() {
        return this.id;
    }

    public void setBlackFlag(int i) {
        this.blackFlag = i;
    }

    public void setBrief(String str) {
        this.brief = str;
    }

    public void setFollowFlag(int i) {
        this.followFlag = i;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOfficial(int i) {
        this.official = i;
    }

    public void setSilenceFlag(int i) {
        this.silenceFlag = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.logo);
        parcel.writeString(this.brief);
        parcel.writeInt(this.followFlag);
        parcel.writeInt(this.silenceFlag);
        parcel.writeInt(this.blackFlag);
    }

    public CircleList(int i, String str) {
        this.id = i;
        this.name = str;
    }

    public CircleList(int i, String str, String str2, String str3, int i2) {
        this.id = i;
        this.name = str;
        this.logo = str2;
        this.brief = str3;
        this.followFlag = i2;
    }

    protected CircleList(Parcel parcel) {
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.logo = parcel.readString();
        this.brief = parcel.readString();
        this.followFlag = parcel.readInt();
        this.silenceFlag = parcel.readInt();
        this.blackFlag = parcel.readInt();
    }
}
