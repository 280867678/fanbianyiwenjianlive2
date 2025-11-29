package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class PayRechargeUrlBean {
    private String chargeUrl;
    private String orderId;
    private String payeeName;
    private String sdk;
    private String sdk_type;

    public String getPayeeName() {
        return this.payeeName;
    }

    public void setPayeeName(String str) {
        this.payeeName = str;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public String getChargeUrl() {
        return this.chargeUrl;
    }

    public void setChargeUrl(String str) {
        this.chargeUrl = str;
    }

    public String getSdk() {
        return this.sdk;
    }

    public void setSdk(String str) {
        this.sdk = str;
    }

    public String getSdk_type() {
        return this.sdk_type;
    }

    public void setSdk_type(String str) {
        this.sdk_type = str;
    }
}
