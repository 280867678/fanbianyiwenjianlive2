package com.seven.movie.pay.mvp.model.entity.rep;

/* loaded from: classes2.dex */
public class CashConfigp {
    private int baseTimesMoney;
    private String coinTypeEnum;
    private double exchangeRate;
    private double handlingFeeRate;
    private int isSwitch;
    private int maxDayExchangeMoney;
    private int maxExchangeMoney;
    private int minExchangeMoney;
    private String recentWalletAccount;
    private String walletHelpUrl;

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
}
