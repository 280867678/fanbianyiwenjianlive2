package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class IncomeRecordBean implements Serializable {
    private String cukeCoin;
    private String detail;

    /* renamed from: id */
    private int f29519id;
    private String state;
    private String title;
    private String trade_time;

    public String getTrade_time() {
        return this.trade_time;
    }

    public void setTrade_time(String str) {
        this.trade_time = str;
    }

    public String getDetail() {
        return this.detail;
    }

    public void setDetail(String str) {
        this.detail = str;
    }

    public String getState() {
        return this.state;
    }

    public void setState(String str) {
        this.state = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getCukeCoin() {
        return this.cukeCoin;
    }

    public void setCukeCoin(String str) {
        this.cukeCoin = str;
    }

    public int getId() {
        return this.f29519id;
    }

    public void setId(int i) {
        this.f29519id = i;
    }
}
