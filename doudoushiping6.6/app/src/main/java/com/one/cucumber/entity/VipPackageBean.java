package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class VipPackageBean implements Serializable {
    private int coins;

    /* renamed from: id */
    private int f29569id;
    private int orignalPrice;
    private String skuId;

    public int getId() {
        return this.f29569id;
    }

    public void setId(int i) {
        this.f29569id = i;
    }

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public int getOrignalPrice() {
        return this.orignalPrice;
    }

    public void setOrignalPrice(int i) {
        this.orignalPrice = i;
    }

    public String getSkuId() {
        return this.skuId;
    }

    public void setSkuId(String str) {
        this.skuId = str;
    }
}
