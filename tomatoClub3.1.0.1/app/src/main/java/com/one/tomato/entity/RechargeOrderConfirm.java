package com.one.tomato.entity;

/* loaded from: classes.dex */
public class RechargeOrderConfirm {
    private String deviceId;
    private String ip;
    private int memberId;
    private String payType;
    private String platform;
    private int rmbAmount;
    private int status;
    private int tomatoCoinAmountBalance;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getIp() {
        return this.ip;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public String getPayType() {
        return this.payType;
    }

    public String getPlatform() {
        return this.platform;
    }

    public int getRmbAmount() {
        return this.rmbAmount;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTomatoCoinAmountBalance() {
        return this.tomatoCoinAmountBalance;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setIp(String str) {
        this.ip = str;
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }

    public void setPayType(String str) {
        this.payType = str;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public void setRmbAmount(int i) {
        this.rmbAmount = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTomatoCoinAmountBalance(int i) {
        this.tomatoCoinAmountBalance = i;
    }
}
