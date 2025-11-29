package com.seven.movie.commonservice.wallet.bean;

import java.util.ArrayList;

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GameCenterp{platformId=");
        stringBuilder.append(this.platformId);
        stringBuilder.append(", platformName='");
        stringBuilder.append(this.platformName);
        stringBuilder.append('\'');
        stringBuilder.append(", gameList=");
        stringBuilder.append(this.gameList);
        stringBuilder.append(", isSelect=");
        stringBuilder.append(this.isSelect);
        stringBuilder.append(", platformCode='");
        stringBuilder.append(this.platformCode);
        stringBuilder.append('\'');
        stringBuilder.append(", gameGroupSort='");
        stringBuilder.append(this.gameGroupSort);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
