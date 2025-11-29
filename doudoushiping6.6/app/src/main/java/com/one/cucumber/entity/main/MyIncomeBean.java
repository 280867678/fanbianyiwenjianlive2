package com.one.cucumber.entity.main;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class MyIncomeBean implements Serializable {
    private ArrayList<PayBean> accountList;
    private boolean hasPass;
    private int passFreeze;
    private int patFreeze;
    private double realMoney;
    private long taxLow;
    private double taxRate;

    public boolean isHasPass() {
        return this.hasPass;
    }

    public void setHasPass(boolean z) {
        this.hasPass = z;
    }

    public double getTaxRate() {
        return this.taxRate;
    }

    public void setTaxRate(double d) {
        this.taxRate = d;
    }

    public int getPassFreeze() {
        return this.passFreeze;
    }

    public void setPassFreeze(int i) {
        this.passFreeze = i;
    }

    public int getPatFreeze() {
        return this.patFreeze;
    }

    public void setPatFreeze(int i) {
        this.patFreeze = i;
    }

    public long getTaxLow() {
        return this.taxLow;
    }

    public void setTaxLow(long j) {
        this.taxLow = j;
    }

    public double getRealMoney() {
        return this.realMoney;
    }

    public void setRealMoney(double d) {
        this.realMoney = d;
    }

    public ArrayList<PayBean> getAccountList() {
        return this.accountList;
    }

    public void setAccountList(ArrayList<PayBean> arrayList) {
        this.accountList = arrayList;
    }
}
