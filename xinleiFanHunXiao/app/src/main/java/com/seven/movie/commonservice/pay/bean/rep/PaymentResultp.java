package com.seven.movie.commonservice.pay.bean.rep;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class PaymentResultp implements Parcelable {
    public static final Parcelable.Creator<PaymentResultp> CREATOR = new Parcelable.Creator<PaymentResultp>() { // from class: com.seven.movie.commonservice.pay.bean.rep.PaymentResultp.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaymentResultp createFromParcel(Parcel parcel) {
            return new PaymentResultp(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PaymentResultp[] newArray(int i) {
            return new PaymentResultp[i];
        }
    };
    private String orderAmount;
    private String orderId;
    private int orderStatus;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getOrderAmount() {
        return this.orderAmount;
    }

    public void setOrderAmount(String str) {
        this.orderAmount = str;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public int getOrderStatus() {
        return this.orderStatus;
    }

    public void setOrderStatus(int i) {
        this.orderStatus = i;
    }

    public boolean isSuc() {
        return this.orderStatus == 1;
    }

    public boolean isFail() {
        int i = this.orderStatus;
        return (i == 3 || i == 1) ? false : true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.orderAmount);
        parcel.writeString(this.orderId);
        parcel.writeInt(this.orderStatus);
    }

    public PaymentResultp() {
    }

    protected PaymentResultp(Parcel parcel) {
        this.orderAmount = parcel.readString();
        this.orderId = parcel.readString();
        this.orderStatus = parcel.readInt();
    }
}
