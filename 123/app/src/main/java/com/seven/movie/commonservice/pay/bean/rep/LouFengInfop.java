package com.seven.movie.commonservice.pay.bean.rep;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class LouFengInfop implements Parcelable {
    public static final Parcelable.Creator<LouFengInfop> CREATOR = new Parcelable.Creator<LouFengInfop>() { // from class: com.seven.movie.commonservice.pay.bean.rep.LouFengInfop.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LouFengInfop createFromParcel(Parcel parcel) {
            return new LouFengInfop(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LouFengInfop[] newArray(int i) {
            return new LouFengInfop[i];
        }
    };
    private String orderId;
    private String orderInfo;
    private String orderName;
    private int price;

    @Override // android.os.Parcelable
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.price);
        parcel.writeString(this.orderId);
        parcel.writeString(this.orderName);
        parcel.writeString(this.orderInfo);
    }

    public LouFengInfop() {
    }

    protected LouFengInfop(Parcel parcel) {
        this.price = parcel.readInt();
        this.orderId = parcel.readString();
        this.orderName = parcel.readString();
        this.orderInfo = parcel.readString();
    }
}
