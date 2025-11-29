package com.one.tomato.entity;

import java.io.Serializable;

/* loaded from: classes.dex */
public class CashDetailBean implements Serializable {
    private static final long serialVersionUID = -2559941004046646289L;
    private float actualAmount;
    private String alipayAccount;
    private String alipayName;
    private float amount;
    private String arrivalTime;
    private String bankAccount;
    private String bankName;
    private String cardName;
    private String createTime;
    private String orderId;
    private int processingState;
    private String reason;
    private int status;
    private float tax;
    private int withdrawType;

    public float getActualAmount() {
        return this.actualAmount;
    }

    public String getAlipayAccount() {
        return this.alipayAccount;
    }

    public String getAlipayName() {
        return this.alipayName;
    }

    public float getAmount() {
        return this.amount;
    }

    public String getArrivalTime() {
        return this.arrivalTime;
    }

    public String getBankAccount() {
        return this.bankAccount;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getCardName() {
        return this.cardName;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public int getProcessingState() {
        return this.processingState;
    }

    public String getReason() {
        return this.reason;
    }

    public int getStatus() {
        return this.status;
    }

    public float getTax() {
        return this.tax;
    }

    public int getWithdrawType() {
        return this.withdrawType;
    }

    public void setActualAmount(float f) {
        this.actualAmount = f;
    }

    public void setAlipayAccount(String str) {
        this.alipayAccount = str;
    }

    public void setAlipayName(String str) {
        this.alipayName = str;
    }

    public void setAmount(float f) {
        this.amount = f;
    }

    public void setArrivalTime(String str) {
        this.arrivalTime = str;
    }

    public void setBankAccount(String str) {
        this.bankAccount = str;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public void setCardName(String str) {
        this.cardName = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setProcessingState(int i) {
        this.processingState = i;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTax(float f) {
        this.tax = f;
    }

    public void setWithdrawType(int i) {
        this.withdrawType = i;
    }
}
