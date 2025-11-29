package com.seven.movie.commonservice.user.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class Questionp implements Parcelable {
    public static final Creator<Questionp> CREATOR = new Creator<Questionp>() {
        public Questionp createFromParcel(Parcel parcel) {
            return new Questionp(parcel);
        }

        public Questionp[] newArray(int i) {
            return new Questionp[i];
        }
    };
    private String answer;
    private int id;
    private String title;

    public int describeContents() {
        return 0;
    }

    public String getAnswer() {
        return this.answer;
    }

    public void setAnswer(String str) {
        this.answer = str;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.answer);
        parcel.writeInt(this.id);
        parcel.writeString(this.title);
    }

    protected Questionp(Parcel parcel) {
        this.answer = parcel.readString();
        this.id = parcel.readInt();
        this.title = parcel.readString();
    }
}
