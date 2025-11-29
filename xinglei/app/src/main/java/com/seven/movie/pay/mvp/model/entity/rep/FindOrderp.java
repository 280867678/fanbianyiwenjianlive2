package com.seven.movie.pay.mvp.model.entity.rep;

/* loaded from: classes2.dex */
public class FindOrderp {
    private String accountType;
    private String businessOrderId;
    private String coinAmount;
    private String orderAmount;
    private int orderStatus;
    private String orderStatusDesc;
    private String orderTime;
    private String walletAccount;

    public String getAccountType() {
        return this.accountType;
    }

    public void setAccountType(String str) {
        this.accountType = str;
    }

    public String getBusinessOrderId() {
        return this.businessOrderId;
    }

    public void setBusinessOrderId(String str) {
        this.businessOrderId = str;
    }

    public String getCoinAmount() {
        return this.coinAmount;
    }

    public void setCoinAmount(String str) {
        this.coinAmount = str;
    }

    public String getOrderAmount() {
        return this.orderAmount;
    }

    public void setOrderAmount(String str) {
        this.orderAmount = str;
    }

    public int getOrderStatus() {
        return this.orderStatus;
    }

    public void setOrderStatus(int i) {
        this.orderStatus = i;
    }

    public String getOrderStatusDesc() {
        return this.orderStatusDesc;
    }

    public void setOrderStatusDesc(String str) {
        this.orderStatusDesc = str;
    }

    public String getOrderTime() {
        return this.orderTime;
    }

    public void setOrderTime(String str) {
        this.orderTime = str;
    }

    public String getWalletAccount() {
        return this.walletAccount;
    }

    public void setWalletAccount(String str) {
        this.walletAccount = str;
    }
}
