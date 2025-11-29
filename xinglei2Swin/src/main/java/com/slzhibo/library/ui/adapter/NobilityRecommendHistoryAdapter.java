package com.slzhibo.library.ui.adapter;

import android.text.Html;
import android.text.TextUtils;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.TimeUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.text.SimpleDateFormat;
import org.apache.commons.cli.HelpFormatter;

public class NobilityRecommendHistoryAdapter extends BaseQuickAdapter<NobilityRecommendHistoryEntity, BaseViewHolder> {
    public NobilityRecommendHistoryAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        baseViewHolder.setText(R.id.tv_list_time, getOpenTime(nobilityRecommendHistoryEntity.createTime, DateUtils.C_DATE_PATTON_DATE_CHINA_7)).setText(R.id.tv_anchor, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_recommend_anchor, new Object[]{nobilityRecommendHistoryEntity.anchorName}))).setText(R.id.tv_date, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_recommend_time, new Object[]{getOpenTime(nobilityRecommendHistoryEntity.createTime, "yyyy-MM-dd")}))).setText(R.id.tv_time, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_recommend_time_interval, new Object[]{getTime(nobilityRecommendHistoryEntity)}))).setText(R.id.tv_type, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_recommend_type, new Object[]{getType(nobilityRecommendHistoryEntity)}))).setTextColor(R.id.tv_status, ContextCompat.getColor(this.mContext, getOpenStatusColorRes(nobilityRecommendHistoryEntity.status))).setText(R.id.tv_status, Html.fromHtml(this.mContext.getString(R.string.fq_nobility_recommend_status, new Object[]{getStatus(nobilityRecommendHistoryEntity)})));
    }

    @ColorRes
    private int getOpenStatusColorRes(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 49) {
            if (hashCode == 50) {
                if (str.equals("2") != null) {
                    str = true;
                    if (str != null) {
                        return R.color.fq_nobility_open_status_green;
                    }
                    if (str != 1) {
                        return R.color.fq_nobility_open_status_red;
                    }
                    return R.color.fq_nobility_open_status_red;
                }
            }
        } else if (str.equals("1") != null) {
            str = null;
            if (str != null) {
                return R.color.fq_nobility_open_status_green;
            }
            if (str != 1) {
                return R.color.fq_nobility_open_status_red;
            }
            return R.color.fq_nobility_open_status_red;
        }
        str = -1;
        if (str != null) {
            return R.color.fq_nobility_open_status_green;
        }
        if (str != 1) {
            return R.color.fq_nobility_open_status_red;
        }
        return R.color.fq_nobility_open_status_red;
    }

    private String getTime(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        StringBuilder stringBuilder = new StringBuilder();
        String str = nobilityRecommendHistoryEntity.createTime;
        String str2 = DateUtils.C_TIME_PATTON_DEFAULT_2;
        stringBuilder.append(formatTimeStr(getOpenTime(str, str2)));
        stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
        stringBuilder.append(formatTimeStr(getOpenTime(nobilityRecommendHistoryEntity.endTime, str2)));
        return stringBuilder.toString();
    }

    private String getType(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_nobility_recommend_history_type);
        return nobilityRecommendHistoryEntity.isAnonymous() != null ? stringArray[null] : stringArray[1];
    }

    private String getStatus(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_nobility_recommend_history_status);
        return TextUtils.equals(nobilityRecommendHistoryEntity.status, "1") != null ? stringArray[null] : stringArray[1];
    }

    private String getOpenTime(String str, String str2) {
        return TimeUtils.millis2String(NumberUtils.string2long(str) * 1000, new SimpleDateFormat(str2));
    }

    private java.lang.String formatTimeStr(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = 11;
        r2 = r2.substring(r0);	 Catch:{ Exception -> 0x0006 }
    L_0x0006:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.NobilityRecommendHistoryAdapter.formatTimeStr(java.lang.String):java.lang.String");
    }
}
