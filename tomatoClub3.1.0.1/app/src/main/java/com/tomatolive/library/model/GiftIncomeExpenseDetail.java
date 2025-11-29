package com.tomatolive.library.model;

/* loaded from: classes2.dex */
public class GiftIncomeExpenseDetail {
    private String giftId = "";
    private String giftName = "";
    private String userName = "";
    private String giftNum = "";
    private String anchorIncomeGold = "";
    private String createTime = "";
    private String anchorName = "";
    private String gold = "";

    public String getAnchorIncomeGold() {
        return this.anchorIncomeGold;
    }

    public String getAnchorName() {
        return this.anchorName;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getGiftId() {
        return this.giftId;
    }

    public String getGiftName() {
        return this.giftName;
    }

    public String getGiftNum() {
        return this.giftNum;
    }

    public String getGold() {
        return this.gold;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setAnchorIncomeGold(String str) {
        this.anchorIncomeGold = str;
    }

    public void setAnchorName(String str) {
        this.anchorName = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setGiftId(String str) {
        this.giftId = str;
    }

    public void setGiftName(String str) {
        this.giftName = str;
    }

    public void setGiftNum(String str) {
        this.giftNum = str;
    }

    public void setGold(String str) {
        this.gold = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String toString() {
        return "GiftIncomeExpenseDetail{giftId='" + this.giftId + "', giftName='" + this.giftName + "', userName='" + this.userName + "', giftNum='" + this.giftNum + "', anchorIncomeGold='" + this.anchorIncomeGold + "', createTime='" + this.createTime + "', anchorName='" + this.anchorName + "', gold='" + this.gold + "'}";
    }
}
