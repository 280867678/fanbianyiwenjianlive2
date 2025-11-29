package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class Marquee implements Serializable {
    public static final int TYPE_DEFAULT_TEXT = 0;
    public static final int TYPE_GAME = 4;
    public static final int TYPE_NOTICE = 1;
    public static final int TYPE_RECHARGE = 2;
    public static final int TYPE_WALLET = 3;
    private String content;
    private int gameCorpId;
    private String gameCorpName;
    private String gameId;
    private String gameName;

    /* renamed from: id */
    private int f29528id;
    private String title;
    private int type;
    private String userName;
    private String winMoney;

    public int getId() {
        return this.f29528id;
    }

    public void setId(int i) {
        this.f29528id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getGameId() {
        return this.gameId;
    }

    public void setGameId(String str) {
        this.gameId = str;
    }

    public String getGameName() {
        return this.gameName;
    }

    public void setGameName(String str) {
        this.gameName = str;
    }

    public int getGameCorpId() {
        return this.gameCorpId;
    }

    public void setGameCorpId(int i) {
        this.gameCorpId = i;
    }

    public String getGameCorpName() {
        return this.gameCorpName;
    }

    public void setGameCorpName(String str) {
        this.gameCorpName = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getWinMoney() {
        return this.winMoney;
    }

    public void setWinMoney(String str) {
        this.winMoney = str;
    }

    public String toString() {
        return "Marquee{id=" + this.f29528id + ", title='" + this.title + "', content='" + this.content + "', type=" + this.type + ", gameId='" + this.gameId + "', gameName='" + this.gameName + "', gameCorpId=" + this.gameCorpId + ", gameCorpName='" + this.gameCorpName + "', userName='" + this.userName + "', winMoney='" + this.winMoney + "'}";
    }
}
