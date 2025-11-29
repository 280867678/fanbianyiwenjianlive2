package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.niming.weipa.utils.L;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class WalletInfo implements Serializable {
    public static final String SALES_TYPE_COMMON = "A";
    public static final String SALES_TYPE_SHARE = "P";
    private String bonus_a;
    private String bonus_b;
    private String bonus_c;
    private String bonus_extra;
    private int coins;
    private String coins_income;

    /* renamed from: id */
    private String f27071id;
    private String money;
    private String money_income;
    private String sales_type;
    @JSONField(name = "user_id")
    private String userId;

    public String getId() {
        return this.f27071id;
    }

    public void setId(String str) {
        this.f27071id = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getMoney() {
        return this.money;
    }

    public void setMoney(String str) {
        L.m6387a("WalletInfo", "money = " + str);
        this.money = str;
    }

    public String getBonus_a() {
        return this.bonus_a;
    }

    public void setBonus_a(String str) {
        this.bonus_a = str;
    }

    public String getBonus_b() {
        return this.bonus_b;
    }

    public void setBonus_b(String str) {
        this.bonus_b = str;
    }

    public String getBonus_c() {
        return this.bonus_c;
    }

    public void setBonus_c(String str) {
        this.bonus_c = str;
    }

    public String getBonus_extra() {
        return this.bonus_extra;
    }

    public void setBonus_extra(String str) {
        this.bonus_extra = str;
    }

    public String getSales_type() {
        return this.sales_type;
    }

    public void setSales_type(String str) {
        this.sales_type = str;
    }

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public String getCoins_income() {
        return this.coins_income;
    }

    public void setCoins_income(String str) {
        this.coins_income = str;
    }

    public String getMoney_income() {
        return this.money_income;
    }

    public void setMoney_income(String str) {
        this.money_income = str;
    }
}
