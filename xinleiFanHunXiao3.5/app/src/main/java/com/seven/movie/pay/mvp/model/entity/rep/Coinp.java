package com.seven.movie.pay.mvp.model.entity.rep;

/* loaded from: classes2.dex */
public class Coinp {
    private int amount;
    private int coin;

    public int getAmount() {
        return this.amount;
    }

    public String getRealAmount() {
        return (this.amount / 100) + "";
    }

    public void setAmount(int i) {
        this.amount = i;
    }

    public int getCoin() {
        return this.coin;
    }

    public void setCoin(int i) {
        this.coin = i;
    }
}
