package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class IncomeRecordDetailBean implements Serializable {
    private int UserCoin;
    private String content;
    private String createTime;
    private String hgCoin;
    private int incomeType;
    private String orderNo;
    private String title;

    public String getHgCoin() {
        return this.hgCoin;
    }

    public void setHgCoin(String str) {
        this.hgCoin = str;
    }

    public String getOrderNo() {
        return this.orderNo;
    }

    public void setOrderNo(String str) {
        this.orderNo = str;
    }

    public int getIncomeType() {
        return this.incomeType;
    }

    public void setIncomeType(int i) {
        this.incomeType = i;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public int getUserCoin() {
        return this.UserCoin;
    }

    public void setUserCoin(int i) {
        this.UserCoin = i;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
