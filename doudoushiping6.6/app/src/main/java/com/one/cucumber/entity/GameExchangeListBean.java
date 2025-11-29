package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class GameExchangeListBean implements Serializable {
    private int balance;
    private int gameCorp;
    private String gameName;

    public String getGameName() {
        return this.gameName;
    }

    public int getBalance() {
        return this.balance;
    }

    public int getGameCorp() {
        return this.gameCorp;
    }
}
