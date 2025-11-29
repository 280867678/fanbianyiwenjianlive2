package com.tomatolive.library.p400ui.adapter;

import android.support.annotation.AbstractC0239m;
import android.support.p019v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import com.blankj.utilcode.util.C3652az;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.NobilityRecommendHistoryEntity;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.text.SimpleDateFormat;

/* renamed from: com.tomatolive.library.ui.adapter.NobilityRecommendHistoryAdapter */
/* loaded from: classes5.dex */
public class NobilityRecommendHistoryAdapter extends BaseQuickAdapter<NobilityRecommendHistoryEntity, BaseViewHolder> {
    public NobilityRecommendHistoryAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_list_time, getOpenTime(nobilityRecommendHistoryEntity.createTime, DateUtils.C_DATE_PATTON_DATE_CHINA_7)).setText(C14375R.C14378id.tv_anchor, Html.fromHtml(this.mContext.getString(C14375R.string.fq_nobility_recommend_anchor, nobilityRecommendHistoryEntity.anchorName))).setText(C14375R.C14378id.tv_date, Html.fromHtml(this.mContext.getString(C14375R.string.fq_nobility_recommend_time, getOpenTime(nobilityRecommendHistoryEntity.createTime, "yyyy-MM-dd")))).setText(C14375R.C14378id.tv_time, Html.fromHtml(this.mContext.getString(C14375R.string.fq_nobility_recommend_time_interval, getTime(nobilityRecommendHistoryEntity)))).setText(C14375R.C14378id.tv_type, Html.fromHtml(this.mContext.getString(C14375R.string.fq_nobility_recommend_type, getType(nobilityRecommendHistoryEntity)))).setTextColor(C14375R.C14378id.tv_status, ContextCompat.getColor(this.mContext, getOpenStatusColorRes(nobilityRecommendHistoryEntity.status))).setText(C14375R.C14378id.tv_status, Html.fromHtml(this.mContext.getString(C14375R.string.fq_nobility_recommend_status, getStatus(nobilityRecommendHistoryEntity))));
    }

    @AbstractC0239m
    private int getOpenStatusColorRes(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != 49) {
            if (hashCode == 50 && str.equals("2")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("1")) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return C14375R.color.fq_nobility_open_status_green;
        }
        if (c != 1) {
            return C14375R.color.fq_nobility_open_status_red;
        }
        return C14375R.color.fq_nobility_open_status_red;
    }

    private String getTime(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        return formatTimeStr(getOpenTime(nobilityRecommendHistoryEntity.createTime, "yyyy-MM-dd HH:mm")) + C16737c.f52603s + formatTimeStr(getOpenTime(nobilityRecommendHistoryEntity.endTime, "yyyy-MM-dd HH:mm"));
    }

    private String getType(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(C14375R.array.fq_nobility_recommend_history_type);
        return nobilityRecommendHistoryEntity.isAnonymous() ? stringArray[0] : stringArray[1];
    }

    private String getStatus(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(C14375R.array.fq_nobility_recommend_history_status);
        return TextUtils.equals(nobilityRecommendHistoryEntity.status, "1") ? stringArray[0] : stringArray[1];
    }

    private String getOpenTime(String str, String str2) {
        return C3652az.m58964a(NumberUtils.string2long(str) * 1000, new SimpleDateFormat(str2));
    }

    private String formatTimeStr(String str) {
        try {
            return str.substring(11, str.length());
        } catch (Exception unused) {
            return str;
        }
    }
}
