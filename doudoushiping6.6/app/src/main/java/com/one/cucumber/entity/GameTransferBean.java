package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class GameTransferBean {
    private int gameBalance;
    private boolean gameBalanceIsError;
    private String gameUrl;
    private boolean hasJump;
    private int hgBalance;

    public int getHgBalance() {
        return this.hgBalance;
    }

    public void setHgBalance(int i) {
        this.hgBalance = i;
    }

    public int getGameBalance() {
        return this.gameBalance;
    }

    public void setGameBalance(int i) {
        this.gameBalance = i;
    }

    public String getGameUrl() {
        return this.gameUrl;
    }

    public void setGameUrl(String str) {
        this.gameUrl = str;
    }

    public boolean isGameBalanceIsError() {
        return this.gameBalanceIsError;
    }

    public void setGameBalanceIsError(boolean z) {
        this.gameBalanceIsError = z;
    }

    public boolean isHasJump() {
        return this.hasJump;
    }

    public void setHasJump(boolean z) {
        this.hasJump = z;
    }
}
