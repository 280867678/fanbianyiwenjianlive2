package com.slzhibo.library.p115ui.adapter;

import android.content.Context;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.AppealHistoryAdapter */
/* loaded from: classes10.dex */
public class AppealHistoryAdapter extends BaseQuickAdapter<AppealHistoryEntity, BaseViewHolder> {
    public AppealHistoryAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AppealHistoryEntity appealHistoryEntity) {
        if (appealHistoryEntity != null) {
            baseViewHolder.setText(C6128R.C6133id.tv_nickname, appealHistoryEntity.getAnchorName()).setText(C6128R.C6133id.tv_award, appealHistoryEntity.getPrizeName()).setText(C6128R.C6133id.tv_status, getStatusStr(this.mContext, appealHistoryEntity.getAppealStatus())).setText(C6128R.C6133id.tv_time, DateUtils.formatSecondToDateFormat(appealHistoryEntity.getCreateTime(), DateUtils.C_TIME_PATTON_DEFAULT_2));
            baseViewHolder.setTextColor(C6128R.C6133id.tv_status, ContextCompat.getColor(this.mContext, getStatusColorRes(appealHistoryEntity.getAppealStatus())));
        }
    }

    public static String getStatusStr(Context context, int i) {
        String[] stringArray = context.getResources().getStringArray(C6128R.array.fq_appeal_status_tips);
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
    public static int getStatusColorRes(int i) {
        if (i == 1) {
            return C6128R.C6131color.statusColorYellow;
        }
        if (i == 2) {
            return C6128R.C6131color.statusColorBlue;
        }
        if (i == 3) {
            return C6128R.C6131color.statusColorRed;
        }
        if (i == 4) {
            return C6128R.C6131color.statusColorGreen;
        }
        if (i != 5) {
            return C6128R.C6131color.statusColorGrey;
        }
        return C6128R.C6131color.statusColorGrey;
    }
}
