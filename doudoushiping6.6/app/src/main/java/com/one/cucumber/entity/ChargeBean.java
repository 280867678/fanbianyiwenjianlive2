package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class ChargeBean implements Serializable {

    /* renamed from: id */
    private int f29492id;
    private int orignalPrice;
    private String packageName;
    private int vipPrice;

    public int getVipPrice() {
        return this.vipPrice;
    }

    public void setVipPrice(int i) {
        this.vipPrice = i;
    }

    public int getId() {
        return this.f29492id;
    }

    public void setId(int i) {
        this.f29492id = i;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public int getOrignalPrice() {
        return this.orignalPrice;
    }

    public void setOrignalPrice(int i) {
        this.orignalPrice = i;
    }
}
