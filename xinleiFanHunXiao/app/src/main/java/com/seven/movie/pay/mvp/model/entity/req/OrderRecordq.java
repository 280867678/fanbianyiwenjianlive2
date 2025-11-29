package com.seven.movie.pay.mvp.model.entity.req;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class OrderRecordq implements Parcelable {
    public static final Parcelable.Creator<OrderRecordq> CREATOR = new Parcelable.Creator<OrderRecordq>() { // from class: com.seven.movie.pay.mvp.model.entity.req.OrderRecordq.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OrderRecordq createFromParcel(Parcel parcel) {
            return new OrderRecordq(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OrderRecordq[] newArray(int i) {
            return new OrderRecordq[i];
        }
    };
    private int bussinessType;
    private int payWay;
    private int state;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getPayWay() {
        return this.payWay;
    }

    public void setPayWay(int i) {
        this.payWay = i;
    }

    public int getBussinessType() {
        return this.bussinessType;
    }

    public void setBussinessType(int i) {
        this.bussinessType = i;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.payWay);
        parcel.writeInt(this.state);
        parcel.writeInt(this.bussinessType);
    }

    public OrderRecordq() {
    }

    protected OrderRecordq(Parcel parcel) {
        this.payWay = parcel.readInt();
        this.state = parcel.readInt();
        this.bussinessType = parcel.readInt();
    }
}
