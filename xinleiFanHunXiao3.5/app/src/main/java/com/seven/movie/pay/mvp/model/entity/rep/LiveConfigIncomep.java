package com.seven.movie.pay.mvp.model.entity.rep;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class LiveConfigIncomep implements Parcelable {
    public static final Parcelable.Creator<LiveConfigIncomep> CREATOR = new Parcelable.Creator<LiveConfigIncomep>() { // from class: com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveConfigIncomep createFromParcel(Parcel parcel) {
            return new LiveConfigIncomep(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveConfigIncomep[] newArray(int i) {
            return new LiveConfigIncomep[i];
        }
    };
    private LiveConfigp alipay;
    private LiveConfigp bank;
    private String customerServiceLink;
    private int totalWithdraw;
    private UsdtConfigp usdt;
    private UsdtNewConfigp usdtFlash;
    private Long withdrawAmount;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UsdtNewConfigp getUsdtFlash() {
        return this.usdtFlash;
    }

    public void setUsdtFlash(UsdtNewConfigp usdtNewConfigp) {
        this.usdtFlash = usdtNewConfigp;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.alipay, i);
        parcel.writeParcelable(this.bank, i);
        parcel.writeString(this.customerServiceLink);
        parcel.writeInt(this.totalWithdraw);
        parcel.writeLong(this.withdrawAmount.longValue());
    }

    public LiveConfigIncomep() {
    }

    protected LiveConfigIncomep(Parcel parcel) {
        this.alipay = (LiveConfigp) parcel.readParcelable(LiveConfigp.class.getClassLoader());
        this.bank = (LiveConfigp) parcel.readParcelable(LiveConfigp.class.getClassLoader());
        this.customerServiceLink = parcel.readString();
        this.totalWithdraw = parcel.readInt();
        this.withdrawAmount = Long.valueOf(parcel.readLong());
    }
}
