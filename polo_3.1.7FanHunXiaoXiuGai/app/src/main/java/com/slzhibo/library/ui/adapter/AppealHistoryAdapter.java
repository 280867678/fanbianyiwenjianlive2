package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.slzhibo.library.utils.C5991i;

/* renamed from: com.slzhibo.library.ui.adapter.AppealHistoryAdapter */
/* loaded from: classes2.dex */
public class AppealHistoryAdapter extends BaseQuickAdapter<AppealHistoryEntity, BaseViewHolder> {
    public AppealHistoryAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, AppealHistoryEntity appealHistoryEntity) {
        if (appealHistoryEntity != null) {
            baseViewHolder.setText(R$id.tv_nickname, appealHistoryEntity.getAnchorName()).setText(R$id.tv_award, appealHistoryEntity.getPrizeName()).setText(R$id.tv_status, m17076a(this.mContext, appealHistoryEntity.getAppealStatus())).setText(R$id.tv_time, C5991i.m1491a(appealHistoryEntity.getCreateTime(), "yyyy-MM-dd HH:mm"));
            baseViewHolder.setTextColor(R$id.tv_status, ContextCompat.getColor(this.mContext, m17077a(appealHistoryEntity.getAppealStatus())));
        }
    }

    /* renamed from: a */
    public static String m17076a(Context context, int i) {
        String[] stringArray = context.getResources().getStringArray(R$array.fq_appeal_status_tips);
        if (i == 1) {
            return stringArray[0];
        }
        if (i == 2) {
            return stringArray[1];
        }
        if (i == 3) {
            return stringArray[2];
        }
        if (i != 4) {
            return i != 5 ? "" : stringArray[4];
        }
        return stringArray[3];
    }

    @ColorRes
    /* renamed from: a */
    public static int m17077a(int i) {
        if (i == 1) {
            return R$color.statusColorYellow;
        }
        if (i == 2) {
            return R$color.statusColorBlue;
        }
        if (i == 3) {
            return R$color.statusColorRed;
        }
        if (i == 4) {
            return R$color.statusColorGreen;
        }
        if (i != 5) {
            return R$color.statusColorGrey;
        }
        return R$color.statusColorGrey;
    }
}
