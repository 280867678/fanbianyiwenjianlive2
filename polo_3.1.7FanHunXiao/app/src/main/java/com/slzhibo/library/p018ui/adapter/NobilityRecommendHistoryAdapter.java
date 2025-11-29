package com.slzhibo.library.p018ui.adapter;

import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.text.SimpleDateFormat;
import p067e.p099b.p100a.p102b.TimeUtils;

/* renamed from: com.slzhibo.library.ui.adapter.NobilityRecommendHistoryAdapter */
/* loaded from: classes2.dex */
public class NobilityRecommendHistoryAdapter extends BaseQuickAdapter<NobilityRecommendHistoryEntity, BaseViewHolder> {
    public NobilityRecommendHistoryAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        baseViewHolder.setText(R$id.tv_list_time, m16940a(nobilityRecommendHistoryEntity.createTime, "MM月dd日 HH:mm")).setText(R$id.tv_anchor, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_recommend_anchor, nobilityRecommendHistoryEntity.anchorName))).setText(R$id.tv_date, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_recommend_time, m16940a(nobilityRecommendHistoryEntity.createTime, "yyyy-MM-dd")))).setText(R$id.tv_time, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_recommend_time_interval, m16939b(nobilityRecommendHistoryEntity)))).setText(R$id.tv_type, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_recommend_type, m16937c(nobilityRecommendHistoryEntity)))).setTextColor(R$id.tv_status, ContextCompat.getColor(this.mContext, m16938b(nobilityRecommendHistoryEntity.status))).setText(R$id.tv_status, Html.fromHtml(this.mContext.getString(R$string.fq_nobility_recommend_status, m16943a(nobilityRecommendHistoryEntity))));
    }

    @ColorRes
    /* renamed from: b */
    public final int m16938b(String str) {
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
            return R$color.fq_nobility_open_status_green;
        }
        if (c != 1) {
            return R$color.fq_nobility_open_status_red;
        }
        return R$color.fq_nobility_open_status_red;
    }

    /* renamed from: c */
    public final String m16937c(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_nobility_recommend_history_type);
        return nobilityRecommendHistoryEntity.isAnonymous() ? stringArray[0] : stringArray[1];
    }

    /* renamed from: b */
    public final String m16939b(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        return m16941a(m16940a(nobilityRecommendHistoryEntity.createTime, "yyyy-MM-dd HH:mm")) + "-" + m16941a(m16940a(nobilityRecommendHistoryEntity.endTime, "yyyy-MM-dd HH:mm"));
    }

    /* renamed from: a */
    public final String m16943a(NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity) {
        String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_nobility_recommend_history_status);
        return TextUtils.equals(nobilityRecommendHistoryEntity.status, "1") ? stringArray[0] : stringArray[1];
    }

    /* renamed from: a */
    public final String m16940a(String str, String str2) {
        return TimeUtils.m10219a(NumberUtils.string2long(str) * 1000, new SimpleDateFormat(str2));
    }

    /* renamed from: a */
    public final String m16941a(String str) {
        try {
            return str.substring(11, str.length());
        } catch (Exception unused) {
            return str;
        }
    }
}
