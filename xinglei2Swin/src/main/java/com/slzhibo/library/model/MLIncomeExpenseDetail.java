package com.slzhibo.library.model;

import android.content.Context;
import android.text.Spanned;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.NumberUtils;

public class MLIncomeExpenseDetail extends IncomeEntity {
    public String anchorAvatar;
    public String anchorName;
    public String callTime = "0";
    public String expense;
    public String incomeSum;
    public String startTime;
    public String userAvatar;
    public String userName;

    public int getIconImg() {
        return 0;
    }

    public MLIncomeExpenseDetail() {
        String str = "";
        this.userName = str;
        this.userAvatar = str;
        this.startTime = str;
        this.anchorName = str;
        this.anchorAvatar = str;
        this.expense = str;
        this.incomeSum = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getAnchorIncomePrice() {
        return this.anchorIncomePrice;
    }

    public void setAnchorIncomePrice(String str) {
        this.anchorIncomePrice = str;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public String getAnchorName() {
        return this.anchorName;
    }

    public void setAnchorName(String str) {
        this.anchorName = str;
    }

    public String getImgUrl() {
        return this.userAvatar;
    }

    public String getImgUrl(boolean z) {
        return z ? this.anchorAvatar : this.userAvatar;
    }

    public Spanned getFirstLine(Context context, boolean z) {
        return getHtmlSpanned(context, R.string.fq_ml_call_duration, DateUtils.secondToStringByDefault(NumberUtils.string2long(this.callTime)));
    }

    public String getRecordTime() {
        return this.startTime;
    }

    public String formatRecordTime(Context context, boolean z) {
        context = new StringBuilder();
        if (z) {
            z = this.anchorName;
        } else {
            z = this.userName;
        }
        context.append(z);
        context.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        context.append(DateUtils.formatSecondToDateFormat(getRecordTime(), DateUtils.C_DATE_PATTON_DATE_CHINA_11));
        return context.toString();
    }

    public String getCount(boolean z) {
        return z ? this.expense : this.incomeSum;
    }
}
