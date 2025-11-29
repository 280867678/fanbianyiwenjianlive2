package com.slzhibo.library.model;

import android.content.Context;
import android.text.Spanned;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.NumberUtils;

public class GiftIncomeExpenseDetail extends IncomeEntity {
    public String anchorName;
    public String createTime;
    public String giftId;
    public String giftName;
    public String giftNum;
    public String userName;

    public int getIconImg() {
        return 0;
    }

    public GiftIncomeExpenseDetail() {
        String str = "";
        this.giftId = str;
        this.giftName = str;
        this.userName = str;
        this.giftNum = str;
        this.createTime = str;
        this.anchorName = str;
    }

    public String getGiftId() {
        return this.giftId;
    }

    public void setGiftId(String str) {
        this.giftId = str;
    }

    public String getGiftName() {
        return this.giftName;
    }

    public void setGiftName(String str) {
        this.giftName = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getGiftNum() {
        return this.giftNum;
    }

    public void setGiftNum(String str) {
        this.giftNum = str;
    }

    public String getAnchorIncomePrice() {
        return this.anchorIncomePrice;
    }

    public void setAnchorIncomePrice(String str) {
        this.anchorIncomePrice = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getAnchorName() {
        return this.anchorName;
    }

    public void setAnchorName(String str) {
        this.anchorName = str;
    }

    public String getPrice() {
        return this.price;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GiftIncomeExpenseDetail{markId='");
        stringBuilder.append(this.giftId);
        stringBuilder.append('\'');
        stringBuilder.append(", giftName='");
        stringBuilder.append(this.giftName);
        stringBuilder.append('\'');
        stringBuilder.append(", userName='");
        stringBuilder.append(this.userName);
        stringBuilder.append('\'');
        stringBuilder.append(", giftNum='");
        stringBuilder.append(this.giftNum);
        stringBuilder.append('\'');
        stringBuilder.append(", anchorIncomeGold='");
        stringBuilder.append(this.anchorIncomePrice);
        stringBuilder.append('\'');
        stringBuilder.append(", createTime='");
        stringBuilder.append(this.createTime);
        stringBuilder.append('\'');
        stringBuilder.append(", anchorName='");
        stringBuilder.append(this.anchorName);
        stringBuilder.append('\'');
        stringBuilder.append(", gold='");
        stringBuilder.append(this.price);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public String getImgUrl() {
        return getLocalIcon(this.giftId, 1);
    }

    public Spanned getFirstLine(Context context, boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("x");
        stringBuilder.append(this.giftNum);
        String stringBuilder2 = stringBuilder.toString();
        if (NumberUtils.string2int(this.giftNum) <= 1) {
            stringBuilder2 = "";
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.giftName);
        stringBuilder3.append(stringBuilder2);
        stringBuilder2 = stringBuilder3.toString();
        if (z) {
            return getHtmlSpanned(context, R.string.fq_expend_send, formatNickName(this.anchorName), "1", stringBuilder2);
        }
        return getHtmlSpanned(context, R.string.fq_income_reward, formatNickName(this.userName), this.giftName, this.giftNum);
    }

    public String getRecordTime() {
        return this.createTime;
    }

    public String getCount(boolean z) {
        return z ? String.valueOf(NumberUtils.string2long(this.price) * NumberUtils.string2long(this.giftNum, 1)) : this.anchorIncomePrice;
    }
}
