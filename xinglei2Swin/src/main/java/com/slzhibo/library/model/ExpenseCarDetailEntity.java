package com.slzhibo.library.model;

import android.content.Context;
import android.text.Spanned;
import android.text.TextUtils;
import com.slzhibo.library.R;

public class ExpenseCarDetailEntity extends IncomeEntity {
    private String carId;
    private String carName;
    private String createTime;
    private String duringDate;
    private String imgUrl;

    public int getIconImg() {
        return 0;
    }

    public ExpenseCarDetailEntity() {
        String str = "";
        this.createTime = str;
        this.carId = str;
        this.carName = str;
        this.duringDate = str;
    }

    public String getCarId() {
        return this.carId;
    }

    public void setCarId(String str) {
        this.carId = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getCarName() {
        return this.carName;
    }

    public void setCarName(String str) {
        this.carName = str;
    }

    public String getDuringDate() {
        return this.duringDate;
    }

    public void setDuringDate(String str) {
        this.duringDate = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExpenseCarDetailEntity{createTime='");
        stringBuilder.append(this.createTime);
        stringBuilder.append('\'');
        stringBuilder.append(", carId='");
        stringBuilder.append(this.carId);
        stringBuilder.append('\'');
        stringBuilder.append(", gold='");
        stringBuilder.append(this.price);
        stringBuilder.append('\'');
        stringBuilder.append(", carName='");
        stringBuilder.append(this.carName);
        stringBuilder.append('\'');
        stringBuilder.append(", duringDate='");
        stringBuilder.append(this.duringDate);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public String getImgUrl() {
        return TextUtils.isEmpty(this.imgUrl) ? "" : this.imgUrl;
    }

    public Spanned getFirstLine(Context context, boolean z) {
        return getHtmlSpanned(context, R.string.fq_expend_pay, this.carName, this.duringDate);
    }

    public String getRecordTime() {
        return this.createTime;
    }

    public String getCount(boolean z) {
        return this.price;
    }
}
