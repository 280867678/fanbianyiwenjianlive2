package com.one.tomato.entity;

/* loaded from: classes.dex */
public class Exchange {
    private String createTime;
    private int exchangeNum;
    private int exchangeType;
    private String goodsName;
    private int id;
    private String redeemCode;

    public String getCreateTime() {
        return this.createTime;
    }

    public int getExchangeNum() {
        return this.exchangeNum;
    }

    public int getExchangeType() {
        return this.exchangeType;
    }

    public String getGoodsName() {
        return this.goodsName;
    }

    public int getId() {
        return this.id;
    }

    public String getRedeemCode() {
        return this.redeemCode;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setExchangeNum(int i) {
        this.exchangeNum = i;
    }

    public void setExchangeType(int i) {
        this.exchangeType = i;
    }

    public void setGoodsName(String str) {
        this.goodsName = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setRedeemCode(String str) {
        this.redeemCode = str;
    }
}
