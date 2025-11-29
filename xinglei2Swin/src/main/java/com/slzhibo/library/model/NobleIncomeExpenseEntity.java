package com.slzhibo.library.model;

import android.content.Context;
import android.text.Spanned;
import android.text.TextUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;

public class NobleIncomeExpenseEntity extends IncomeEntity {
    private static final String TYPE_OPEN = "1";
    private static final String TYPE_RENEW = "2";
    private String anchorName;
    private String createTime;
    private String nobilityName;
    private String nobilityType;
    private String openType;
    private String userName;

    public String getImgUrl() {
        return null;
    }

    public NobleIncomeExpenseEntity() {
        String str = "";
        this.openType = str;
        this.nobilityName = str;
        this.nobilityType = str;
        this.anchorName = str;
        this.createTime = str;
    }

    public String getOpenType() {
        return this.openType;
    }

    public void setOpenType(String str) {
        this.openType = str;
    }

    public String getNobilityName() {
        return this.nobilityName;
    }

    public void setNobilityName(String str) {
        this.nobilityName = str;
    }

    public String getNobilityType() {
        return this.nobilityType;
    }

    public void setNobilityType(String str) {
        this.nobilityType = str;
    }

    public String getAnchorName() {
        return this.anchorName;
    }

    public void setAnchorName(String str) {
        this.anchorName = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getPrice() {
        return this.price;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public String getAnchorIncomePrice() {
        return this.anchorIncomePrice;
    }

    public String getUserName() {
        return this.userName;
    }

    private String formatNobleOpenType(Context context, String str) {
        int hashCode = str.hashCode();
        if (hashCode != 49) {
            if (hashCode == 50) {
                if (str.equals("2") != null) {
                    str = true;
                    if (str != null) {
                        return context.getString(R.string.fq_text_open);
                    }
                    if (str != 1) {
                        return context.getString(R.string.fq_text_open);
                    }
                    return context.getString(R.string.fq_text_renew);
                }
            }
        } else if (str.equals("1") != null) {
            str = null;
            if (str != null) {
                return context.getString(R.string.fq_text_open);
            }
            if (str != 1) {
                return context.getString(R.string.fq_text_renew);
            }
            return context.getString(R.string.fq_text_open);
        }
        str = -1;
        if (str != null) {
            return context.getString(R.string.fq_text_open);
        }
        if (str != 1) {
            return context.getString(R.string.fq_text_open);
        }
        return context.getString(R.string.fq_text_renew);
    }

    public int getIconImg() {
        return AppUtils.getNobilityBadgeDrawableRes(NumberUtils.string2int(this.nobilityType));
    }

    public Spanned getFirstLine(Context context, boolean z) {
        if (z) {
            return getHtmlSpanned(context, R.string.fq_text_noble_expense, formatNobleOpenType(context, this.openType), this.nobilityName);
        }
        return getHtmlSpanned(context, R.string.fq_text_noble_income, formatNickName(this.userName), formatNobleOpenType(context, this.openType), this.nobilityName);
    }

    public String getRecordTime() {
        return this.createTime;
    }

    public String getCount(boolean z) {
        return z ? this.price : this.anchorIncomePrice;
    }

    public boolean hasNobleExtraText(boolean z) {
        return z && TextUtils.equals(this.openType, "1") && !TextUtils.isEmpty(this.anchorName);
    }

    public String getNobleExtraText(Context context, boolean z) {
        int i = R.string.fq_text_beneficiary;
        Object[] objArr = new Object[1];
        objArr[0] = z ? this.anchorName : this.userName;
        return context.getString(i, objArr);
    }
}
