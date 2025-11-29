package com.slzhibo.library.model;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import com.blankj.utilcode.util.TimeUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.NumberUtils;

public class TurntableGiftIncomeExpenseDetail extends GiftIncomeExpenseDetail {
    public Spanned getFirstLine(Context context, boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.giftName);
        stringBuilder.append("x");
        stringBuilder.append(this.giftNum);
        String stringBuilder2 = stringBuilder.toString();
        if (!z) {
            return Html.fromHtml(stringBuilder2);
        }
        return getHtmlSpanned(context, R.string.fq_turntable_gift_expend_tips, formatNickName(this.anchorName), this.giftNum, this.giftName);
    }

    public String formatRecordTime(Context context, boolean z) {
        if (z) {
            return TimeUtils.millis2String(Long.parseLong(this.createTime) * 1000);
        }
        return context.getString(R.string.fq_turntable_gift_income_tips_date, new Object[]{formatNickName(this.userName), TimeUtils.millis2String(Long.parseLong(this.createTime) * 1000)});
    }

    public String getCount(boolean z) {
        return z ? formatPrice(this.price) : this.anchorIncomePrice;
    }

    private String formatPrice(String str) {
        return String.valueOf(NumberUtils.string2int(this.giftNum) * NumberUtils.string2int(str));
    }
}
