package com.tomatolive.library.p400ui.adapter;

import android.support.annotation.AbstractC0239m;
import android.support.p019v4.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.AwardHistoryEntity;
import com.tomatolive.library.utils.DateUtils;

/* renamed from: com.tomatolive.library.ui.adapter.AwardsHistoryAdapter */
/* loaded from: classes5.dex */
public class AwardsHistoryAdapter extends BaseQuickAdapter<AwardHistoryEntity, BaseViewHolder> {
    private boolean isAwarded;

    public AwardsHistoryAdapter(boolean z, int i) {
        super(i);
        this.isAwarded = true;
        this.isAwarded = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, AwardHistoryEntity awardHistoryEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_nickname, this.isAwarded ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName()).setText(C14375R.C14378id.tv_award, this.isAwarded ? awardHistoryEntity.getPrizeName() : DateUtils.formatSecondToDateFormat(awardHistoryEntity.getWinningTime(), "yyyy-MM-dd HH:mm")).setText(C14375R.C14378id.tv_status, getStatusStr(awardHistoryEntity)).setText(C14375R.C14378id.tv_time, DateUtils.formatSecondToDateFormat(awardHistoryEntity.getWinningTime(), "yyyy-MM-dd HH:mm")).setGone(C14375R.C14378id.tv_time, this.isAwarded);
        baseViewHolder.setTextColor(C14375R.C14378id.tv_status, ContextCompat.getColor(this.mContext, getStatusColor(awardHistoryEntity)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private String getStatusStr(AwardHistoryEntity awardHistoryEntity) {
        char c;
        String[] stringArray = this.mContext.getResources().getStringArray(C14375R.array.fq_given_award_status);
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
            return stringArray[1];
        }
        if (c != 2) {
            return c != 3 ? "" : stringArray[3];
        }
        return stringArray[2];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @AbstractC0239m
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
            return C14375R.color.statusColorRed;
        }
        if (c == 1) {
            return C14375R.color.statusColorYellow;
        }
        if (c == 2) {
            return C14375R.color.statusColorGreen;
        }
        if (c != 3) {
            return C14375R.color.fq_text_black;
        }
        return C14375R.color.statusColorGrey;
    }
}
