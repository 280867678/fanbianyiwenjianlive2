package com.seven.movie.commonservice.pay.bean.rep;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class LouFengInfop implements Parcelable {
    public static final Creator<LouFengInfop> CREATOR = new Creator<LouFengInfop>() {
        public LouFengInfop createFromParcel(Parcel parcel) {
            return new LouFengInfop(parcel);
        }

        public LouFengInfop[] newArray(int i) {
            return new LouFengInfop[i];
        }
    };
    private String orderId;
    private String orderInfo;
    private String orderName;
    private int price;

    public int describeContents() {
        return 0;
    }

    public int getPrice() {
        return this.price;
    }

    public int getRealPrice() {
        return this.price / 100;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public String getOrderName() {
        return this.orderName;
    }

    public void setOrderName(String str) {
        this.orderName = str;
    }

    public String getOrderInfo() {
        return this.orderInfo;
    }

    public void setOrderInfo(String str) {
        this.orderInfo = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.price);
        parcel.writeString(this.orderId);
        parcel.writeString(this.orderName);
        parcel.writeString(this.orderInfo);
    }

    protected LouFengInfop(Parcel parcel) {
        this.price = parcel.readInt();
        this.orderId = parcel.readString();
        this.orderName = parcel.readString();
        this.orderInfo = parcel.readString();
    }
}
