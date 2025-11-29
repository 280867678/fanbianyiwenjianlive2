package com.one.tomato.entity;

/* loaded from: classes.dex */
public class LookTimes {
    private double balance;
    private boolean hasPay;
    private boolean needPay;
    private int tmtBalance;
    private double videoPayAmount;
    private int videoPayTomatoAmount;

    public double getBalance() {
        return this.balance;
    }

    public int getTmtBalance() {
        return this.tmtBalance;
    }

    public double getVideoPayAmount() {
        return this.videoPayAmount;
    }

    public int getVideoPayTomatoAmount() {
        return this.videoPayTomatoAmount;
    }

    public boolean isHasPay() {
        return this.hasPay;
    }

    public boolean isNeedPay() {
        return this.needPay;
    }

    public void setBalance(double d) {
        this.balance = d;
    }

    public void setHasPay(boolean z) {
        this.hasPay = z;
    }

    public void setNeedPay(boolean z) {
        this.needPay = z;
    }

    public void setTmtBalance(int i) {
        this.tmtBalance = i;
    }

    public void setVideoPayAmount(double d) {
        this.videoPayAmount = d;
    }

    public void setVideoPayTomatoAmount(int i) {
        this.videoPayTomatoAmount = i;
    }
}
