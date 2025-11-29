package com.seven.movie.commonservice.wallet.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class CashConfigp implements Parcelable {
    public static final Parcelable.Creator<CashConfigp> CREATOR = new Parcelable.Creator<CashConfigp>() { // from class: com.seven.movie.commonservice.wallet.bean.CashConfigp.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CashConfigp createFromParcel(Parcel parcel) {
            return new CashConfigp(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CashConfigp[] newArray(int i) {
            return new CashConfigp[i];
        }
    };
    private int baseTimesMoney;
    private String coinTypeEnum;
    private double exchangeRate;
    private double handlingFeeRate;
    private int isSwitch;
    private int maxDayExchangeMoney;
    private int maxExchangeMoney;
    private int minExchangeMoney;
    private String otcName;
    private String recentWalletAccount;
    private String walletHelpUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getOtcName() {
        return this.otcName;
    }

    public void setOtcName(String str) {
        this.otcName = str;
    }

    public String getWalletHelpUrl() {
        return this.walletHelpUrl;
    }

    public void setWalletHelpUrl(String str) {
        this.walletHelpUrl = str;
    }

    public int getBaseTimesMoney() {
        int i = this.baseTimesMoney;
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public void setBaseTimesMoney(int i) {
        this.baseTimesMoney = i;
    }

    public String getCoinTypeEnum() {
        return this.coinTypeEnum;
    }

    public void setCoinTypeEnum(String str) {
        this.coinTypeEnum = str;
    }

    public double getExchangeRate() {
        return this.exchangeRate;
    }

    public void setExchangeRate(double d) {
        this.exchangeRate = d;
    }

    public double getHandlingFeeRate() {
        return this.handlingFeeRate;
    }

    public void setHandlingFeeRate(double d) {
        this.handlingFeeRate = d;
    }

    public int getIsSwitch() {
        return this.isSwitch;
    }

    public boolean isSwitch() {
        return this.isSwitch == 1;
    }

    public void setIsSwitch(int i) {
        this.isSwitch = i;
    }

    public int getMaxDayExchangeMoney() {
        return this.maxDayExchangeMoney;
    }

    public void setMaxDayExchangeMoney(int i) {
        this.maxDayExchangeMoney = i;
    }

    public int getMaxExchangeMoney() {
        return this.maxExchangeMoney;
    }

    public void setMaxExchangeMoney(int i) {
        this.maxExchangeMoney = i;
    }

    public int getMinExchangeMoney() {
        return this.minExchangeMoney;
    }

    public void setMinExchangeMoney(int i) {
        this.minExchangeMoney = i;
    }

    public String getRecentWalletAccount() {
        return this.recentWalletAccount;
    }

    public void setRecentWalletAccount(String str) {
        this.recentWalletAccount = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.baseTimesMoney);
        parcel.writeString(this.coinTypeEnum);
        parcel.writeDouble(this.exchangeRate);
        parcel.writeDouble(this.handlingFeeRate);
        parcel.writeInt(this.isSwitch);
        parcel.writeInt(this.maxDayExchangeMoney);
        parcel.writeInt(this.maxExchangeMoney);
        parcel.writeInt(this.minExchangeMoney);
        parcel.writeString(this.recentWalletAccount);
        parcel.writeString(this.walletHelpUrl);
        parcel.writeString(this.otcName);
    }

    public CashConfigp() {
    }

    protected CashConfigp(Parcel parcel) {
        this.baseTimesMoney = parcel.readInt();
        this.coinTypeEnum = parcel.readString();
        this.exchangeRate = parcel.readDouble();
        this.handlingFeeRate = parcel.readDouble();
        this.isSwitch = parcel.readInt();
        this.maxDayExchangeMoney = parcel.readInt();
        this.maxExchangeMoney = parcel.readInt();
        this.minExchangeMoney = parcel.readInt();
        this.recentWalletAccount = parcel.readString();
        this.walletHelpUrl = parcel.readString();
        this.otcName = parcel.readString();
    }
}
