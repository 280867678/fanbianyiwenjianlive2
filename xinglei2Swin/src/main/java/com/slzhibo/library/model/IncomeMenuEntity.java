package com.slzhibo.library.model;

import android.text.TextUtils;

public class IncomeMenuEntity {
    private String giftIncomePrice;
    private String guardIncomePrice;
    private String liveTicketIncomePrice;
    private String luckyGiftIncomePrice;
    private String nobilityIncomePrice;
    private String propIncomePrice;
    private String scoreGiftIncomePrice;
    private String shelfProductIncomePrice;
    private String totalIncomePrice;
    private String videoCallIncomePrice;

    public IncomeMenuEntity() {
        String str = "";
        this.totalIncomePrice = str;
        this.giftIncomePrice = str;
        this.guardIncomePrice = str;
        this.propIncomePrice = str;
        this.nobilityIncomePrice = str;
        this.luckyGiftIncomePrice = str;
        this.scoreGiftIncomePrice = str;
        this.liveTicketIncomePrice = str;
        this.shelfProductIncomePrice = str;
        this.videoCallIncomePrice = str;
    }

    public String getTotalIncomePrice() {
        if (TextUtils.isEmpty(this.totalIncomePrice)) {
            return "0";
        }
        return this.totalIncomePrice;
    }

    public void setTotalIncomePrice(String str) {
        this.totalIncomePrice = str;
    }

    public String getGiftIncomePrice() {
        if (TextUtils.isEmpty(this.giftIncomePrice)) {
            return "0";
        }
        return this.giftIncomePrice;
    }

    public void setGiftIncomePrice(String str) {
        this.giftIncomePrice = str;
    }

    public String getGuardIncomePrice() {
        if (TextUtils.isEmpty(this.guardIncomePrice)) {
            return "0";
        }
        return this.guardIncomePrice;
    }

    public void setGuardIncomePrice(String str) {
        this.guardIncomePrice = str;
    }

    public String getPropsIncome() {
        return TextUtils.isEmpty(this.propIncomePrice) ? "0" : this.propIncomePrice;
    }

    public void setPropsIncome(String str) {
        this.propIncomePrice = str;
    }

    public String getNobilityIncomePrice() {
        return this.nobilityIncomePrice;
    }

    public String getLuckyGiftIncomePrice() {
        return TextUtils.isEmpty(this.luckyGiftIncomePrice) ? "0" : this.luckyGiftIncomePrice;
    }

    public String getScoreGiftIncomePrice() {
        return TextUtils.isEmpty(this.scoreGiftIncomePrice) ? "0" : this.scoreGiftIncomePrice;
    }

    public String getPaidLiveIncomePrice() {
        return TextUtils.isEmpty(this.liveTicketIncomePrice) ? "0" : this.liveTicketIncomePrice;
    }

    public String getProductIncomePrice() {
        return TextUtils.isEmpty(this.shelfProductIncomePrice) ? "0" : this.shelfProductIncomePrice;
    }

    public String getVideoCallIncomePrice() {
        return TextUtils.isEmpty(this.videoCallIncomePrice) ? "0" : this.videoCallIncomePrice;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IncomeMenuEntity{totalIncome='");
        stringBuilder.append(this.totalIncomePrice);
        stringBuilder.append('\'');
        stringBuilder.append(", giftIncome='");
        stringBuilder.append(this.giftIncomePrice);
        stringBuilder.append('\'');
        stringBuilder.append(", guardIncome='");
        stringBuilder.append(this.guardIncomePrice);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
