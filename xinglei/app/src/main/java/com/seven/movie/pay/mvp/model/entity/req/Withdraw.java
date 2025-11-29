package com.seven.movie.pay.mvp.model.entity.req;

/* loaded from: classes2.dex */
public class Withdraw {
    private int amount;
    private String walletAccount;

    public int getAmount() {
        return this.amount;
    }

    public void setAmount(int i) {
        this.amount = i;
    }

    public String getWalletAccount() {
        return this.walletAccount;
    }

    public void setWalletAccount(String str) {
        this.walletAccount = str;
    }
}
