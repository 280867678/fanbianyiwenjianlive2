package com.one.cucumber.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes4.dex */
public class LiveAmountBanlanceBean {
    @SerializedName("anchorBalance")
    private String anchorBalanceX;
    @SerializedName("popBalance")
    private String popBalanceX;
    private String rechargeBalance;
    @SerializedName("totalBalance")
    private String totalBalanceX;
    private String uperBalance;

    public String getAnchorBalanceX() {
        return this.anchorBalanceX;
    }

    public void setAnchorBalanceX(String str) {
        this.anchorBalanceX = str;
    }

    public String getTotalBalanceX() {
        return this.totalBalanceX;
    }

    public void setTotalBalanceX(String str) {
        this.totalBalanceX = str;
    }

    public String getPopBalanceX() {
        return this.popBalanceX;
    }

    public void setPopBalanceX(String str) {
        this.popBalanceX = str;
    }

    public String getUperBalance() {
        return this.uperBalance;
    }

    public void setUperBalance(String str) {
        this.uperBalance = str;
    }

    public String getRechargeBalance() {
        return this.rechargeBalance;
    }

    public void setRechargeBalance(String str) {
        this.rechargeBalance = str;
    }
}
