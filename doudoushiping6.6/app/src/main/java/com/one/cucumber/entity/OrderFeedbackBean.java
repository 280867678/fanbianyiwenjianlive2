package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class OrderFeedbackBean {
    private String agentNickname;
    private String gmtCreate;
    private String orderId;
    private String packageName;
    private int payWay;
    private int rechargeMoney;
    private String state;

    public String getAgentNickname() {
        return this.agentNickname;
    }

    public void setAgentNickname(String str) {
        this.agentNickname = str;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String getState() {
        return this.state;
    }

    public void setState(String str) {
        this.state = str;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public int getPayWay() {
        return this.payWay;
    }

    public void setPayWay(int i) {
        this.payWay = i;
    }

    public int getRechargeMoney() {
        return this.rechargeMoney;
    }

    public void setRechargeMoney(int i) {
        this.rechargeMoney = i;
    }
}
