package com.one.cucumber.entity;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class AllGameBean implements Serializable {
    private String gameClsName;
    private ArrayList<GameBean> games;

    public String getGameClsName() {
        return this.gameClsName;
    }

    public void setGameClsName(String str) {
        this.gameClsName = str;
    }

    public ArrayList<GameBean> getGames() {
        return this.games;
    }

    public void setGames(ArrayList<GameBean> arrayList) {
        this.games = arrayList;
    }

    public String toString() {
        return "AllGameBean{gameClsName='" + this.gameClsName + "', games=" + this.games + '}';
    }
}
