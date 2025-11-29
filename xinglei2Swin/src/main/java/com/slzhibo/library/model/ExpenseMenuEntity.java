package com.slzhibo.library.model;

import android.text.TextUtils;

public class ExpenseMenuEntity {
    private String carExpensePrice;
    private String giftExpensePrice;
    private String guardExpensePrice;
    private String liveTicketExpensePrice;
    private String luckyGiftExpensePrice;
    private String nobilityExpensePrice;
    private String propExpensePrice;
    private String scoreGiftExpensePrice;
    private String shelfProductExpensePrice;
    private String totalExpensePrice;
    private String videoCallExpensePrice;

    public ExpenseMenuEntity() {
        String str = "";
        this.totalExpensePrice = str;
        this.giftExpensePrice = str;
        this.carExpensePrice = str;
        this.guardExpensePrice = str;
        this.propExpensePrice = str;
        this.nobilityExpensePrice = str;
        this.luckyGiftExpensePrice = str;
        this.scoreGiftExpensePrice = str;
        this.liveTicketExpensePrice = str;
        this.shelfProductExpensePrice = str;
        this.videoCallExpensePrice = str;
    }

    public String getTotalExpensePrice() {
        if (TextUtils.isEmpty(this.totalExpensePrice)) {
            return "0";
        }
        return this.totalExpensePrice;
    }

    public void setTotalExpensePrice(String str) {
        this.totalExpensePrice = str;
    }

    public String getGiftExpensePrice() {
        if (TextUtils.isEmpty(this.giftExpensePrice)) {
            return "0";
        }
        return this.giftExpensePrice;
    }

    public void setGiftExpensePrice(String str) {
        this.giftExpensePrice = str;
    }

    public String getCarExpensePrice() {
        if (TextUtils.isEmpty(this.carExpensePrice)) {
            return "0";
        }
        return this.carExpensePrice;
    }

    public void setCarExpensePrice(String str) {
        this.carExpensePrice = str;
    }

    public String getGuardExpensePrice() {
        if (TextUtils.isEmpty(this.guardExpensePrice)) {
            return "0";
        }
        return this.guardExpensePrice;
    }

    public void setGuardExpensePrice(String str) {
        this.guardExpensePrice = str;
    }

    public String getPropsExpense() {
        return TextUtils.isEmpty(this.propExpensePrice) ? "0" : this.propExpensePrice;
    }

    public void setPropsExpense(String str) {
        this.propExpensePrice = str;
    }

    public String getNobilityExpensePrice() {
        return TextUtils.isEmpty(this.nobilityExpensePrice) ? "0" : this.nobilityExpensePrice;
    }

    public String getLuckyGiftExpensePrice() {
        return TextUtils.isEmpty(this.luckyGiftExpensePrice) ? "0" : this.luckyGiftExpensePrice;
    }

    public void setLuckyGiftExpensePrice(String str) {
        this.luckyGiftExpensePrice = str;
    }

    public String getScoreGiftExpensePrice() {
        return TextUtils.isEmpty(this.scoreGiftExpensePrice) ? "0" : this.scoreGiftExpensePrice;
    }

    public String getPaidLiveExpensePrice() {
        return TextUtils.isEmpty(this.liveTicketExpensePrice) ? "0" : this.liveTicketExpensePrice;
    }

    public String getProductExpensePrice() {
        return TextUtils.isEmpty(this.shelfProductExpensePrice) ? "0" : this.shelfProductExpensePrice;
    }

    public String getVideoCallExpensePrice() {
        return TextUtils.isEmpty(this.videoCallExpensePrice) ? "0" : this.videoCallExpensePrice;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExpenseMenuEntity{totalExpense='");
        stringBuilder.append(this.totalExpensePrice);
        stringBuilder.append('\'');
        stringBuilder.append(", giftExpense='");
        stringBuilder.append(this.giftExpensePrice);
        stringBuilder.append('\'');
        stringBuilder.append(", carExpense='");
        stringBuilder.append(this.carExpensePrice);
        stringBuilder.append('\'');
        stringBuilder.append(", guardExpense='");
        stringBuilder.append(this.guardExpensePrice);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
