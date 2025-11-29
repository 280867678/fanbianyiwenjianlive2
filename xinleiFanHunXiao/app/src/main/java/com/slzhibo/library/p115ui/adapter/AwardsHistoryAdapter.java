package com.slzhibo.library.p115ui.adapter;

import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.AwardsHistoryAdapter */
/* loaded from: classes10.dex */
public class AwardsHistoryAdapter extends BaseQuickAdapter<AwardHistoryEntity, BaseViewHolder> {
    private boolean isAwarded;

    public AwardsHistoryAdapter(boolean z, int i) {
        super(i);
        this.isAwarded = true;
        this.isAwarded = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AwardHistoryEntity awardHistoryEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_nickname, this.isAwarded ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName()).setText(C6128R.C6133id.tv_award, this.isAwarded ? awardHistoryEntity.getPrizeName() : DateUtils.formatSecondToDateFormat(awardHistoryEntity.getWinningTime(), DateUtils.C_TIME_PATTON_DEFAULT_2)).setText(C6128R.C6133id.tv_status, getStatusStr(awardHistoryEntity)).setText(C6128R.C6133id.tv_time, DateUtils.formatSecondToDateFormat(awardHistoryEntity.getWinningTime(), DateUtils.C_TIME_PATTON_DEFAULT_2)).setGone(C6128R.C6133id.tv_time, this.isAwarded);
        baseViewHolder.setTextColor(C6128R.C6133id.tv_status, ContextCompat.getColor(this.mContext, getStatusColor(awardHistoryEntity)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private String getStatusStr(AwardHistoryEntity awardHistoryEntity) {
        char c;
        String[] stringArray = this.mContext.getResources().getStringArray(C6128R.array.fq_given_award_status);
        String valueOf = String.valueOf(awardHistoryEntity.getWinningStatus());
        switch (valueOf.hashCode()) {
            case 48:
                if (valueOf.equals("0")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (valueOf.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (valueOf.equals("2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (valueOf.equals("3")) {
                    c = 3;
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
        if (c == 1) {
            return this.isAwarded ? stringArray[1] : this.mContext.getString(C6128R.string.fq_ly_to_be_delivered);
        }
        if (c != 2) {
            return c != 3 ? "" : stringArray[3];
        }
        return stringArray[2];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @ColorRes
    private int getStatusColor(AwardHistoryEntity awardHistoryEntity) {
        char c;
        String valueOf = String.valueOf(awardHistoryEntity.getWinningStatus());
        switch (valueOf.hashCode()) {
            case 48:
                if (valueOf.equals("0")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49:
                if (valueOf.equals("1")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (valueOf.equals("2")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (valueOf.equals("3")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return C6128R.C6131color.statusColorRed;
        }
        if (c == 1) {
            return C6128R.C6131color.statusColorYellow;
        }
        if (c == 2) {
            return C6128R.C6131color.statusColorGreen;
        }
        if (c != 3) {
            return C6128R.C6131color.fq_text_black;
        }
        return C6128R.C6131color.statusColorGrey;
    }
}
