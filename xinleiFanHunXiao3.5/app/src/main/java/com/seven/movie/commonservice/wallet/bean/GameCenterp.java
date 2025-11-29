package com.seven.movie.commonservice.wallet.bean;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public class GameCenterp {
    private String gameGroupSort;
    private ArrayList<Gamep> gameList;
    private boolean isSelect;
    private String platformCode;
    private int platformId;
    private String platformName;

    public String getGameGroupSort() {
        return this.gameGroupSort;
    }

    public void setGameGroupSort(String str) {
        this.gameGroupSort = str;
    }

    public String getPlatformCode() {
        return this.platformCode;
    }

    public void setPlatformCode(String str) {
        this.platformCode = str;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public int getPlatformId() {
        return this.platformId;
    }

    public void setPlatformId(int i) {
        this.platformId = i;
    }

    public String getPlatformName() {
        return this.platformName;
    }

    public void setPlatformName(String str) {
        this.platformName = str;
    }

    public ArrayList<Gamep> getGameList() {
        return this.gameList;
    }

    public void setGameList(ArrayList<Gamep> arrayList) {
        this.gameList = arrayList;
    }

    public String toString() {
        return "GameCenterp{platformId=" + this.platformId + ", platformName='" + this.platformName + "', gameList=" + this.gameList + ", isSelect=" + this.isSelect + ", platformCode='" + this.platformCode + "', gameGroupSort='" + this.gameGroupSort + "'}";
    }
}
