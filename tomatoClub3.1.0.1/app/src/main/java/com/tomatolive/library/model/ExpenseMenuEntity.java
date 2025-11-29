package com.tomatolive.library.model;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class ExpenseMenuEntity {
    private String totalExpense = "";
    private String giftExpense = "";
    private String carExpense = "";
    private String guardExpense = "";
    private String propExpense = "";

    public String getCarExpense() {
        return TextUtils.isEmpty(this.carExpense) ? "0" : this.carExpense;
    }

    public String getGiftExpense() {
        return TextUtils.isEmpty(this.giftExpense) ? "0" : this.giftExpense;
    }

    public String getGuardExpense() {
        return TextUtils.isEmpty(this.guardExpense) ? "0" : this.guardExpense;
    }

    public String getPropsExpense() {
        return TextUtils.isEmpty(this.propExpense) ? "0" : this.propExpense;
    }

    public String getTotalExpense() {
        return TextUtils.isEmpty(this.totalExpense) ? "0" : this.totalExpense;
    }

    public void setCarExpense(String str) {
        this.carExpense = str;
    }

    public void setGiftExpense(String str) {
        this.giftExpense = str;
    }

    public void setGuardExpense(String str) {
        this.guardExpense = str;
    }

    public void setPropsExpense(String str) {
        this.propExpense = str;
    }

    public void setTotalExpense(String str) {
        this.totalExpense = str;
    }

    public String toString() {
        return "ExpenseMenuEntity{totalExpense='" + this.totalExpense + "', giftExpense='" + this.giftExpense + "', carExpense='" + this.carExpense + "', guardExpense='" + this.guardExpense + "'}";
    }
}
