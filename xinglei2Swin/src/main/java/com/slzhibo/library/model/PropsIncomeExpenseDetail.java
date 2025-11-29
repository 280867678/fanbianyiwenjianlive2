package com.slzhibo.library.model;

import android.content.Context;
import android.text.Spanned;
import com.blankj.utilcode.util.TimeUtils;
import com.google.gson.annotations.SerializedName;
import com.slzhibo.library.R;

public class PropsIncomeExpenseDetail extends IncomeEntity {
    public String anchorName;
    @SerializedName("propNum")
    public String count;
    public String createTime;
    public String propId;
    public String propName;
    public String totalGold;
    public String userName;

    public int getIconImg() {
        return 0;
    }

    public String getImgUrl() {
        return "";
    }

    public PropsIncomeExpenseDetail() {
        String str = "";
        this.userName = str;
        this.anchorName = str;
    }

    public Spanned getFirstLine(Context context, boolean z) {
        if (z) {
            return getHtmlSpanned(context, R.string.fq_turntable_gift_expend_tips, formatNickName(this.anchorName), this.count, this.propName);
        }
        return getHtmlSpanned(context, R.string.fq_props_name_tips, this.propName, this.count);
    }

    public String getRecordTime() {
        return this.createTime;
    }

    public String getCount(boolean z) {
        return z ? "" : this.anchorIncomePrice;
    }

    public String getPropExtraText(Context context, boolean z) {
        String str = z ? this.anchorName : this.userName;
        return context.getString(z ? R.string.fq_props_expend_tips : R.string.fq_props_income_tips, new Object[]{str});
    }

    public String formatRecordTime(Context context, boolean z) {
        String str = z ? this.anchorName : this.userName;
        if (z) {
            return TimeUtils.millis2String(Long.parseLong(this.createTime) * 1000);
        }
        return context.getString(R.string.fq_turntable_gift_income_tips_date, new Object[]{formatNickName(str), TimeUtils.millis2String(Long.parseLong(this.createTime) * 1000)});
    }
}
