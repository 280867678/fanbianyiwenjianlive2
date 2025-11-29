package com.slzhibo.library.ui.adapter;

import android.text.Html;
import android.text.Spanned;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.TimeUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.text.SimpleDateFormat;

public class NobilityOpenRecordAdapter extends BaseQuickAdapter<NobilityOpenRecordEntity, BaseViewHolder> {
    public NobilityOpenRecordAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        baseViewHolder.setText(R.id.tv_list_time, getOpenTime(nobilityOpenRecordEntity.createTime, DateUtils.C_DATE_PATTON_DATE_CHINA_7)).setText(R.id.tv_open_title, getOpenTitleSpanned(nobilityOpenRecordEntity)).setText(R.id.tv_buy_user, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_buy_user, new Object[]{nobilityOpenRecordEntity.userName}))).setText(R.id.tv_open_time, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_time, new Object[]{getOpenTime(nobilityOpenRecordEntity.createTime)}))).setText(R.id.tv_open_price, getOpenPrice(nobilityOpenRecordEntity)).setText(R.id.tv_open_status, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_status, new Object[]{getOpenStatusStr(nobilityOpenRecordEntity.nobilityStatus)}))).setTextColor(R.id.tv_open_status, ContextCompat.getColor(this.mContext, getOpenStatusColorRes(nobilityOpenRecordEntity.nobilityStatus))).setText(R.id.tv_rebate_gold, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_virtual_back, new Object[]{getPriceStr(nobilityOpenRecordEntity.rebatePrice)})));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @androidx.annotation.ColorRes
    private int getOpenStatusColorRes(java.lang.String r4) {
        /*
        r3 = this;
        r0 = r4.hashCode();
        r1 = 2;
        r2 = 1;
        switch(r0) {
            case 49: goto L_0x001e;
            case 50: goto L_0x0014;
            case 51: goto L_0x000a;
            default: goto L_0x0009;
        };
    L_0x0009:
        goto L_0x0028;
    L_0x000a:
        r0 = "3";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0028;
    L_0x0012:
        r4 = 2;
        goto L_0x0029;
    L_0x0014:
        r0 = "2";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0028;
    L_0x001c:
        r4 = 1;
        goto L_0x0029;
    L_0x001e:
        r0 = "1";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0028;
    L_0x0026:
        r4 = 0;
        goto L_0x0029;
    L_0x0028:
        r4 = -1;
    L_0x0029:
        if (r4 == 0) goto L_0x0035;
    L_0x002b:
        if (r4 == r2) goto L_0x0032;
    L_0x002d:
        if (r4 == r1) goto L_0x0032;
    L_0x002f:
        r4 = com.slzhibo.library.R.color.fq_text_black;
        return r4;
    L_0x0032:
        r4 = com.slzhibo.library.R.color.fq_nobility_open_status_red;
        return r4;
    L_0x0035:
        r4 = com.slzhibo.library.R.color.fq_nobility_open_status_green;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.NobilityOpenRecordAdapter.getOpenStatusColorRes(java.lang.String):int");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String getOpenStatusStr(java.lang.String r6) {
        /*
        r5 = this;
        r0 = r5.mContext;
        r0 = r0.getResources();
        r1 = com.slzhibo.library.R.array.fq_nobility_open_status_tips;
        r0 = r0.getStringArray(r1);
        r1 = r6.hashCode();
        r2 = 0;
        r3 = 2;
        r4 = 1;
        switch(r1) {
            case 49: goto L_0x002b;
            case 50: goto L_0x0021;
            case 51: goto L_0x0017;
            default: goto L_0x0016;
        };
    L_0x0016:
        goto L_0x0035;
    L_0x0017:
        r1 = "3";
        r6 = r6.equals(r1);
        if (r6 == 0) goto L_0x0035;
    L_0x001f:
        r6 = 2;
        goto L_0x0036;
    L_0x0021:
        r1 = "2";
        r6 = r6.equals(r1);
        if (r6 == 0) goto L_0x0035;
    L_0x0029:
        r6 = 1;
        goto L_0x0036;
    L_0x002b:
        r1 = "1";
        r6 = r6.equals(r1);
        if (r6 == 0) goto L_0x0035;
    L_0x0033:
        r6 = 0;
        goto L_0x0036;
    L_0x0035:
        r6 = -1;
    L_0x0036:
        if (r6 == 0) goto L_0x0045;
    L_0x0038:
        if (r6 == r4) goto L_0x0042;
    L_0x003a:
        if (r6 == r3) goto L_0x003f;
    L_0x003c:
        r6 = "";
        return r6;
    L_0x003f:
        r6 = r0[r3];
        return r6;
    L_0x0042:
        r6 = r0[r4];
        return r6;
    L_0x0045:
        r6 = r0[r2];
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.NobilityOpenRecordAdapter.getOpenStatusStr(java.lang.String):java.lang.String");
    }

    private Spanned getOpenTitleSpanned(NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        if (nobilityOpenRecordEntity.isRenew()) {
            return Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_name_tips_2, new Object[]{nobilityOpenRecordEntity.nobilityName}));
        }
        return Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_name_tips_1, new Object[]{nobilityOpenRecordEntity.nobilityName}));
    }

    private Spanned getOpenPrice(NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(AppUtils.getLiveMoneyUnitStr(this.mContext));
        stringBuilder.append(AppUtils.formatDisplayPrice(nobilityOpenRecordEntity.openPrice, true));
        nobilityOpenRecordEntity = stringBuilder.toString();
        return Html.fromHtml(this.mContext.getString(R.string.fq_nobility_open_price, new Object[]{nobilityOpenRecordEntity}));
    }

    private String getPriceStr(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(AppUtils.formatDisplayPrice(str, true));
        stringBuilder.append(AppUtils.getNobilityGoldUnitStr(this.mContext));
        return stringBuilder.toString();
    }

    private String getOpenTime(String str) {
        return TimeUtils.millis2String(NumberUtils.string2long(str) * 1000);
    }

    private String getOpenTime(String str, String str2) {
        return TimeUtils.millis2String(NumberUtils.string2long(str) * 1000, new SimpleDateFormat(str2));
    }
}
