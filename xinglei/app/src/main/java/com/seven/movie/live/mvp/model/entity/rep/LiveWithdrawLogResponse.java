package com.seven.movie.live.mvp.model.entity.rep;

/* loaded from: classes13.dex */
public class LiveWithdrawLogResponse {
    private int dealAmount;
    private String gmtCreate;
    private int orderAmount;
    private String orderId;
    private String resultMsg;
    private int rollupAmount;
    private int state;
    private String withdrawAccount;
    private String withdrawWay;

    public int getDealAmount() {
        return this.dealAmount;
    }

    public void setDealAmount(int i) {
        this.dealAmount = i;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public int getRollupAmount() {
        return this.rollupAmount;
    }

    public void setRollupAmount(int i) {
        this.rollupAmount = i;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public String getWithdrawAccount() {
        return this.withdrawAccount;
    }

    public void setWithdrawAccount(String str) {
        this.withdrawAccount = str;
    }

    public String getWithdrawWay() {
        return this.withdrawWay;
    }

    public void setWithdrawWay(String str) {
        this.withdrawWay = str;
    }

    public int getOrderAmount() {
        return this.orderAmount;
    }

    public void setOrderAmount(int i) {
        this.orderAmount = i;
    }
}
