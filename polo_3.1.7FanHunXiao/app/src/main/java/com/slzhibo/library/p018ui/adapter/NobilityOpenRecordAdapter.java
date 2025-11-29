package com.slzhibo.library.p018ui.adapter;

import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import android.text.Html;
import android.text.Spanned;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.text.SimpleDateFormat;
import p067e.p099b.p100a.p102b.TimeUtils;

/* renamed from: com.slzhibo.library.ui.adapter.NobilityOpenRecordAdapter */
/* loaded from: classes2.dex */
public class NobilityOpenRecordAdapter extends BaseQuickAdapter<NobilityOpenRecordEntity, BaseViewHolder> {
    public NobilityOpenRecordAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        baseViewHolder.setText(R$id.tv_list_time, m16949a(nobilityOpenRecordEntity.createTime, "MM月dd日 HH:mm")).setText(R$id.tv_open_title, m16948b(nobilityOpenRecordEntity)).setText(R$id.tv_buy_user, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_buy_user, nobilityOpenRecordEntity.userName))).setText(R$id.tv_open_time, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_time, m16946c(nobilityOpenRecordEntity.createTime)))).setText(R$id.tv_open_price, m16952a(nobilityOpenRecordEntity)).setText(R$id.tv_open_status, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_status, m16947b(nobilityOpenRecordEntity.nobilityStatus)))).setTextColor(R$id.tv_open_status, ContextCompat.getColor(this.mContext, m16950a(nobilityOpenRecordEntity.nobilityStatus))).setText(R$id.tv_rebate_gold, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_virtual_back, m16945d(nobilityOpenRecordEntity.rebatePrice))));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public final String m16947b(String str) {
        char c;
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_nobility_open_status_tips);
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return stringArray[0];
        }
        if (c != 1) {
            return c != 2 ? "" : stringArray[2];
        }
        return stringArray[1];
    }

    /* renamed from: c */
    public final String m16946c(String str) {
        return TimeUtils.m10214c(NumberUtils.string2long(str) * 1000);
    }

    /* renamed from: d */
    public final String m16945d(String str) {
        return AppUtils.formatDisplayPrice(str, true) + AppUtils.getNobilityGoldUnitStr(this.mContext);
    }

    /* renamed from: b */
    public final Spanned m16948b(NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        return nobilityOpenRecordEntity.isRenew() ? Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_name_tips_2, nobilityOpenRecordEntity.nobilityName)) : Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_name_tips_1, nobilityOpenRecordEntity.nobilityName));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @ColorRes
    /* renamed from: a */
    public final int m16950a(String str) {
        char c;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return R$color.fq_nobility_open_status_green;
        }
        if (c == 1 || c == 2) {
            return R$color.fq_nobility_open_status_red;
        }
        return R$color.fq_text_black;
    }

    /* renamed from: a */
    public final Spanned m16952a(NobilityOpenRecordEntity nobilityOpenRecordEntity) {
        return Html.fromHtml(this.mContext.getString(R$string.fq_nobility_open_price, AppUtils.getLiveMoneyUnitStr(this.mContext) + AppUtils.formatDisplayPrice(nobilityOpenRecordEntity.openPrice, true)));
    }

    /* renamed from: a */
    public final String m16949a(String str, String str2) {
        return TimeUtils.m10219a(NumberUtils.string2long(str) * 1000, new SimpleDateFormat(str2));
    }
}
