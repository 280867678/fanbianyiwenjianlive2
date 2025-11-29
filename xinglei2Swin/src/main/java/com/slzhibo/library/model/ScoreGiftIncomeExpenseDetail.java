package com.slzhibo.library.model;

import android.content.Context;
import android.text.Spanned;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.NumberUtils;

public class ScoreGiftIncomeExpenseDetail extends GiftIncomeExpenseDetail {
    public String giftScore;
    public String popularValue;
    public String totalGold;

    public int getIconImg() {
        return 0;
    }

    public String getImgUrl() {
        return "";
    }

    public ScoreGiftIncomeExpenseDetail() {
        String str = "";
        this.giftScore = str;
        this.popularValue = str;
    }

    public Spanned getFirstLine(Context context, boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("x");
        stringBuilder.append(this.giftNum);
        String stringBuilder2 = stringBuilder.toString();
        if (NumberUtils.string2int(this.giftNum) <= 1) {
            stringBuilder2 = "";
        }
        if (z) {
            return getHtmlSpanned(context, R.string.fq_score_gift_expend_tips, formatNickName(this.anchorName), this.giftName, stringBuilder2);
        }
        return getHtmlSpanned(context, R.string.fq_score_gift_income_tips, formatNickName(this.userName), this.giftName, stringBuilder2);
    }

    public String getRecordTime() {
        return this.createTime;
    }

    public String getCount(boolean z) {
        return z ? String.valueOf(NumberUtils.string2long(this.giftScore) * NumberUtils.string2long(this.giftNum, 1)) : this.popularValue;
    }
}
