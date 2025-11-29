package com.one.tomato.entity;

import java.io.Serializable;

/* loaded from: classes.dex */
public class IncomeRecodeListBean implements Serializable {
    private static final long serialVersionUID = -8175224258435057591L;
    private long amount;
    private long balance;
    private String content;
    private String createTime;
    private String tomatoOrderId;
    private int type;

    public long getAmount() {
        return this.amount;
    }

    public long getBalance() {
        return this.balance;
    }

    public String getContent() {
        return this.content;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getTomatoOrderId() {
        return this.tomatoOrderId;
    }

    public int getType() {
        return this.type;
    }

    public void setAmount(long j) {
        this.amount = j;
    }

    public void setBalance(long j) {
        this.balance = j;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setTomatoOrderId(String str) {
        this.tomatoOrderId = str;
    }

    public void setType(int i) {
        this.type = i;
    }
}
