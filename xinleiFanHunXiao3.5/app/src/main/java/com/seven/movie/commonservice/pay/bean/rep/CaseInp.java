package com.seven.movie.commonservice.pay.bean.rep;

/* loaded from: classes10.dex */
public class CaseInp {
    private double dealAmount;
    private String orderId;
    private String resultCode;
    private String resultMsg;
    private double taxAmount;
    private double taxRate;

    public double getDealAmount() {
        return this.dealAmount;
    }

    public void setDealAmount(double d) {
        this.dealAmount = d;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public String getResultCode() {
        return this.resultCode;
    }

    public void setResultCode(String str) {
        this.resultCode = str;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public double getTaxAmount() {
        return this.taxAmount;
    }

    public void setTaxAmount(double d) {
        this.taxAmount = d;
    }

    public double getTaxRate() {
        return this.taxRate;
    }

    public void setTaxRate(double d) {
        this.taxRate = d;
    }
}
