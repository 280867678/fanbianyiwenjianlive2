package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class AdSimpleGameBean {
    private int gameCorpId;
    private String gameId;

    public String getGameId() {
        return this.gameId;
    }

    public void setGameId(String str) {
        this.gameId = str;
    }

    public int getGameCorpId() {
        return this.gameCorpId;
    }

    public void setGameCorpId(int i) {
        this.gameCorpId = i;
    }

    public String toString() {
        return "AdSimpleGameBean{gameId='" + this.gameId + "', gameCorpId='" + this.gameCorpId + "'}";
    }
}
