package com.one.tomato.entity;

import java.io.Serializable;

/* loaded from: classes.dex */
public class RechargeProblemOrder implements Serializable {
    private String date;
    private String id;
    private String money;

    public String getDate() {
        return this.date;
    }

    public String getId() {
        return this.id;
    }

    public String getMoney() {
        return this.money;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setMoney(String str) {
        this.money = str;
    }
}
