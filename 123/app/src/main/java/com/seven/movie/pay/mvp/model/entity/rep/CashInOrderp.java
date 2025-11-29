package com.seven.movie.pay.mvp.model.entity.rep;

import android.text.TextUtils;
import com.seven.movie.commonres.utils.TimesUtils;

/* loaded from: classes2.dex */
public class CashInOrderp {
    private Boolean cancel;
    private double dealAmount;
    private String gmtCreate;
    private int orderAmount;
    private String orderId;
    private String orderStatusMessage;
    private long payTime;
    private String resultMsg;
    private int state;
    private double taxAmount;
    private String withdrawAccount;
    private String withdrawWay;

    public long getPayTime() {
        return this.payTime;
    }

    public void setPayTime(long j) {
        this.payTime = j;
    }

    public String getTime() {
        return TimesUtils.getYMDTime(this.payTime * 1000);
    }

    public Boolean getCancel() {
        return this.cancel;
    }

    public void setCancel(Boolean bool) {
        this.cancel = bool;
    }

    public String getOrderStatusMessage() {
        return this.orderStatusMessage;
    }

    public void setOrderStatusMessage(String str) {
        this.orderStatusMessage = str;
    }

    public double getTaxAmount() {
        return this.taxAmount;
    }

    public void setTaxAmount(double d) {
        this.taxAmount = d;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public int getOrderAmount() {
        return this.orderAmount;
    }

    public void setOrderAmount(int i) {
        this.orderAmount = i;
    }

    public double getDealAmount() {
        return this.dealAmount;
    }

    public void setDealAmount(double d) {
        this.dealAmount = d;
    }

    public String getWithdrawWay() {
        return this.withdrawWay;
    }

    public void setWithdrawWay(String str) {
        this.withdrawWay = str;
    }

    public String getWithdrawAccount() {
        return this.withdrawAccount;
    }

    public void setWithdrawAccount(String str) {
        this.withdrawAccount = str;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public boolean isShow() {
        int i = this.state;
        return (i == 3 || i == 4) && !TextUtils.isEmpty(this.resultMsg);
    }

    public boolean isCancel() {
        return this.state == 5 && this.cancel.booleanValue();
    }
}
