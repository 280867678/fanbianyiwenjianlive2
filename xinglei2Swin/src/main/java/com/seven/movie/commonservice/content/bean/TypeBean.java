package com.seven.movie.commonservice.content.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class TypeBean implements Parcelable {
    public static final Creator<TypeBean> CREATOR = new Creator<TypeBean>() {
        public TypeBean createFromParcel(Parcel parcel) {
            return new TypeBean(parcel);
        }

        public TypeBean[] newArray(int i) {
            return new TypeBean[i];
        }
    };
    private int id;
    private String name;

    public int describeContents() {
        return 0;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
    }

    protected TypeBean(Parcel parcel) {
        this.id = parcel.readInt();
        this.name = parcel.readString();
    }
}
