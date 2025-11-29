package com.tomatolive.library.model;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class IncomeMenuEntity {
    private String giftIncome;
    private String guardIncome;
    private String propIncome;
    private String totalIncome;

    public IncomeMenuEntity() {
        this.totalIncome = "";
        this.giftIncome = "";
        this.guardIncome = "";
        this.propIncome = "";
    }

    public String getGiftIncome() {
        return TextUtils.isEmpty(this.giftIncome) ? "0" : this.giftIncome;
    }

    public String getGuardIncome() {
        return TextUtils.isEmpty(this.guardIncome) ? "0" : this.guardIncome;
    }

    public String getPropsIncome() {
        return TextUtils.isEmpty(this.propIncome) ? "0" : this.propIncome;
    }

    public String getTotalIcome() {
        return TextUtils.isEmpty(this.totalIncome) ? "0" : this.totalIncome;
    }

    public void setGiftIncome(String str) {
        this.giftIncome = str;
    }

    public void setGuardIncome(String str) {
        this.guardIncome = str;
    }

    public void setPropsIncome(String str) {
        this.propIncome = str;
    }

    public void setTotalIncome(String str) {
        this.totalIncome = str;
    }

    public String toString() {
        return "IncomeMenuEntity{totalIncome='" + this.totalIncome + "', giftIncome='" + this.giftIncome + "', guardIncome='" + this.guardIncome + "'}";
    }

    public IncomeMenuEntity(String str, String str2, String str3) {
        this.totalIncome = "";
        this.giftIncome = "";
        this.guardIncome = "";
        this.propIncome = "";
        this.totalIncome = str;
        this.giftIncome = str2;
        this.guardIncome = str3;
    }
}
