package com.seven.movie.pay.mvp.model.entity.rep;

public class Coinp {
    private int amount;
    private int coin;

    public int getAmount() {
        return this.amount;
    }

    public String getRealAmount() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.amount / 100);
        stringBuilder.append("");
        return stringBuilder.toString();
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
