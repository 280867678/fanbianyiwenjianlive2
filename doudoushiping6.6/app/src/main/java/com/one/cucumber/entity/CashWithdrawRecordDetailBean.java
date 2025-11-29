package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class CashWithdrawRecordDetailBean implements Serializable {
    private String createTime;
    private double fee;
    private String orderId;
    private double orderMoney;
    private String predictDate;
    private double realOrderMoney;
    private String withdrawAccount;
    private int withdrawStatus;
    private String withdrawType;

    public String getWithdrawAccount() {
        return this.withdrawAccount;
    }

    public void setWithdrawAccount(String str) {
        this.withdrawAccount = str;
    }

    public double getOrderMoney() {
        return this.orderMoney;
    }

    public void setOrderMoney(double d) {
        this.orderMoney = d;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public double getFee() {
        return this.fee;
    }

    public void setFee(double d) {
        this.fee = d;
    }

    public String getWithdrawType() {
        return this.withdrawType;
    }

    public void setWithdrawType(String str) {
        this.withdrawType = str;
    }

    public double getRealOrderMoney() {
        return this.realOrderMoney;
    }

    public void setRealOrderMoney(double d) {
        this.realOrderMoney = d;
    }

    public int getWithdrawStatus() {
        return this.withdrawStatus;
    }

    public void setWithdrawStatus(int i) {
        this.withdrawStatus = i;
    }

    public String getPredictDate() {
        return this.predictDate;
    }

    public void setPredictDate(String str) {
        this.predictDate = str;
    }
}
