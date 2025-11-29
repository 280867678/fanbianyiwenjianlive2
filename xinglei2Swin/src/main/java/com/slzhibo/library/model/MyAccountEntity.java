package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.slzhibo.library.utils.NumberUtils;

public class MyAccountEntity implements Parcelable {
    public static final Creator<MyAccountEntity> CREATOR = new Creator<MyAccountEntity>() {
        public MyAccountEntity createFromParcel(Parcel parcel) {
            return new MyAccountEntity(parcel);
        }

        public MyAccountEntity[] newArray(int i) {
            return new MyAccountEntity[i];
        }
    };
    public String nobilityGoldFrozenStatus;
    public String nobilityPrice;
    public String price;
    public String score;

    public int describeContents() {
        return 0;
    }

    public boolean isFrozen() {
        return TextUtils.equals(this.nobilityGoldFrozenStatus, "1");
    }

    public String getAccountBalance() {
        if (isFrozen()) {
            return this.price;
        }
        return String.valueOf(NumberUtils.string2long(this.price) + NumberUtils.string2long(this.nobilityPrice));
    }

    public String getPrice() {
        return this.price;
    }

    public String getNobilityPrice() {
        return isFrozen() ? "0" : this.nobilityPrice;
    }

    public MyAccountEntity() {
        String str = "0";
        this.score = str;
        this.price = str;
        this.nobilityPrice = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.score);
        parcel.writeString(this.nobilityGoldFrozenStatus);
        parcel.writeString(this.price);
        parcel.writeString(this.nobilityPrice);
    }

    protected MyAccountEntity(Parcel parcel) {
        String str = "0";
        this.score = str;
        this.price = str;
        this.nobilityPrice = str;
        this.score = parcel.readString();
        this.nobilityGoldFrozenStatus = parcel.readString();
        this.price = parcel.readString();
        this.nobilityPrice = parcel.readString();
    }
}
