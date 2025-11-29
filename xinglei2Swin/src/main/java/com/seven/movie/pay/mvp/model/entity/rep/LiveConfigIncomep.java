package com.seven.movie.pay.mvp.model.entity.rep;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class LiveConfigIncomep implements Parcelable {
    public static final Creator<LiveConfigIncomep> CREATOR = new Creator<LiveConfigIncomep>() {
        public LiveConfigIncomep createFromParcel(Parcel parcel) {
            return new LiveConfigIncomep(parcel);
        }

        public LiveConfigIncomep[] newArray(int i) {
            return new LiveConfigIncomep[i];
        }
    };
    private LiveConfigp alipay;
    private LiveConfigp bank;
    private String customerServiceLink;
    private int totalWithdraw;
    private UsdtConfigp usdt;
    private Long withdrawAmount;

    public int describeContents() {
        return 0;
    }

    public UsdtConfigp getUsdt() {
        return this.usdt;
    }

    public void setUsdt(UsdtConfigp usdtConfigp) {
        this.usdt = usdtConfigp;
    }

    public LiveConfigp getAlipay() {
        return this.alipay;
    }

    public void setAlipay(LiveConfigp liveConfigp) {
        this.alipay = liveConfigp;
    }

    public LiveConfigp getBank() {
        return this.bank;
    }

    public void setBank(LiveConfigp liveConfigp) {
        this.bank = liveConfigp;
    }

    public String getCustomerServiceLink() {
        return this.customerServiceLink;
    }

    public void setCustomerServiceLink(String str) {
        this.customerServiceLink = str;
    }

    public int getTotalWithdraw() {
        return this.totalWithdraw;
    }

    public void setTotalWithdraw(int i) {
        this.totalWithdraw = i;
    }

    public Long getWithdrawAmount() {
        return this.withdrawAmount;
    }

    public void setWithdrawAmount(Long l) {
        this.withdrawAmount = l;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.alipay, i);
        parcel.writeParcelable(this.bank, i);
        parcel.writeString(this.customerServiceLink);
        parcel.writeInt(this.totalWithdraw);
        parcel.writeLong(this.withdrawAmount.longValue());
    }

    protected LiveConfigIncomep(Parcel parcel) {
        this.alipay = (LiveConfigp) parcel.readParcelable(LiveConfigp.class.getClassLoader());
        this.bank = (LiveConfigp) parcel.readParcelable(LiveConfigp.class.getClassLoader());
        this.customerServiceLink = parcel.readString();
        this.totalWithdraw = parcel.readInt();
        this.withdrawAmount = Long.valueOf(parcel.readLong());
    }
}
