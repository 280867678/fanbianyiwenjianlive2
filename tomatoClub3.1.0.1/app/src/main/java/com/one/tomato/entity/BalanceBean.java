package com.one.tomato.entity;

import java.io.Serializable;

/* loaded from: classes.dex */
public class BalanceBean implements Serializable {
    private String alipayAccount;
    private String alipayName;
    private String balance;
    private String bankAccount;
    private String bankName;
    private String cardName;
    private String creatTime;
    private int fixBalance;
    private boolean hasSetTransactionPwd;
    private int id;
    private int inLimit;
    private String memberId;
    private float minTax;
    private int money;
    private int money2TomatoRate;
    private boolean pwdErrorTimeLimit;
    private int singleMaxWithdraw;
    private double singleMinimumWithdraw;
    private float taxRate;
    private String updateTime;

    public String getAlipayAccount() {
        return this.alipayAccount;
    }

    public String getAlipayName() {
        return this.alipayName;
    }

    public String getBalance() {
        return this.balance;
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

    public String getCreatTime() {
        return this.creatTime;
    }

    public int getFixBalance() {
        return this.fixBalance;
    }

    public int getId() {
        return this.id;
    }

    public int getInLimit() {
        return this.inLimit;
    }

    public String getMemberId() {
        return this.memberId;
    }

    public float getMinTax() {
        return this.minTax;
    }

    public String getMoney() {
        return String.valueOf(this.money);
    }

    public int getMoney2TomatoRate() {
        return this.money2TomatoRate;
    }

    public int getSingleMaxWithdraw() {
        return this.singleMaxWithdraw;
    }

    public double getSingleMinimumWithdraw() {
        return this.singleMinimumWithdraw;
    }

    public float getTaxRate() {
        return this.taxRate;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public boolean isHasSetTransactionPwd() {
        return this.hasSetTransactionPwd;
    }

    public boolean isPwdErrorTimeLimit() {
        return this.pwdErrorTimeLimit;
    }

    public void setAlipayAccount(String str) {
        this.alipayAccount = str;
    }

    public void setAlipayName(String str) {
        this.alipayName = str;
    }

    public void setBalance(String str) {
        this.balance = str;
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

    public void setCreatTime(String str) {
        this.creatTime = str;
    }

    public void setFixBalance(int i) {
        this.fixBalance = i;
    }

    public void setHasSetTransactionPwd(boolean z) {
        this.hasSetTransactionPwd = z;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setInLimit(int i) {
        this.inLimit = i;
    }

    public void setMemberId(String str) {
        this.memberId = str;
    }

    public void setMinTax(float f) {
        this.minTax = f;
    }

    public void setMoney(int i) {
        this.money = i;
    }

    public void setMoney2TomatoRate(int i) {
        this.money2TomatoRate = i;
    }

    public void setPwdErrorTimeLimit(boolean z) {
        this.pwdErrorTimeLimit = z;
    }

    public void setSingleMaxWithdraw(int i) {
        this.singleMaxWithdraw = i;
    }

    public void setSingleMinimumWithdraw(double d) {
        this.singleMinimumWithdraw = d;
    }

    public void setTaxRate(float f) {
        this.taxRate = f;
    }

    public void setUpdateTime(String str) {
        this.updateTime = str;
    }
}
