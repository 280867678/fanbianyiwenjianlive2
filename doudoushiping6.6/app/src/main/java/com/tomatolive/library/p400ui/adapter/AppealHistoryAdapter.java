package com.tomatolive.library.p400ui.adapter;

import android.content.Context;
import android.support.annotation.AbstractC0239m;
import android.support.p019v4.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.AppealHistoryEntity;
import com.tomatolive.library.utils.DateUtils;

/* renamed from: com.tomatolive.library.ui.adapter.AppealHistoryAdapter */
/* loaded from: classes5.dex */
public class AppealHistoryAdapter extends BaseQuickAdapter<AppealHistoryEntity, BaseViewHolder> {
    public AppealHistoryAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AppealHistoryEntity appealHistoryEntity) {
        if (appealHistoryEntity != null) {
            baseViewHolder.setText(C14375R.C14378id.tv_nickname, appealHistoryEntity.getAnchorName()).setText(C14375R.C14378id.tv_award, appealHistoryEntity.getPrizeName()).setText(C14375R.C14378id.tv_status, getStatusStr(this.mContext, appealHistoryEntity.getAppealStatus())).setText(C14375R.C14378id.tv_time, DateUtils.formatSecondToDateFormat(appealHistoryEntity.getCreateTime(), "yyyy-MM-dd HH:mm"));
            baseViewHolder.setTextColor(C14375R.C14378id.tv_status, ContextCompat.getColor(this.mContext, getStatusColorRes(appealHistoryEntity.getAppealStatus())));
        }
    }

    public static String getStatusStr(Context context, int i) {
        String[] stringArray = context.getResources().getStringArray(C14375R.array.fq_appeal_status_tips);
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

    @AbstractC0239m
    public static int getStatusColorRes(int i) {
        if (i == 1) {
            return C14375R.color.statusColorYellow;
        }
        if (i == 2) {
            return C14375R.color.statusColorBlue;
        }
        if (i == 3) {
            return C14375R.color.statusColorRed;
        }
        if (i == 4) {
            return C14375R.color.statusColorGreen;
        }
        if (i != 5) {
            return C14375R.color.statusColorGrey;
        }
        return C14375R.color.statusColorGrey;
    }
}
