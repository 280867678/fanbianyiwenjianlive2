package com.slzhibo.library.ui.adapter;

import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class AwardsHistoryAdapter extends BaseQuickAdapter<AwardHistoryEntity, BaseViewHolder> {
    private boolean isAwarded = true;

    public AwardsHistoryAdapter(boolean z, int i) {
        super(i);
        this.isAwarded = z;
    }

    protected void convert(BaseViewHolder baseViewHolder, AwardHistoryEntity awardHistoryEntity) {
        BaseViewHolder text = baseViewHolder.setText(R.id.tv_nickname, this.isAwarded ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName());
        int i = R.id.tv_award;
        boolean z = this.isAwarded;
        String str = DateUtils.C_TIME_PATTON_DEFAULT_2;
        text.setText(i, z ? awardHistoryEntity.getPrizeName() : DateUtils.formatSecondToDateFormat(awardHistoryEntity.getWinningTime(), str)).setText(R.id.tv_status, getStatusStr(awardHistoryEntity)).setText(R.id.tv_time, DateUtils.formatSecondToDateFormat(awardHistoryEntity.getWinningTime(), str)).setGone(R.id.tv_time, this.isAwarded);
        baseViewHolder.setTextColor(R.id.tv_status, ContextCompat.getColor(this.mContext, getStatusColor(awardHistoryEntity)));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String getStatusStr(com.slzhibo.library.model.AwardHistoryEntity r7) {
        /*
        r6 = this;
        r0 = r6.mContext;
        r0 = r0.getResources();
        r1 = com.slzhibo.library.R.array.fq_given_award_status;
        r0 = r0.getStringArray(r1);
        r7 = r7.getWinningStatus();
        r7 = java.lang.String.valueOf(r7);
        r1 = r7.hashCode();
        r2 = 0;
        r3 = 3;
        r4 = 2;
        r5 = 1;
        switch(r1) {
            case 48: goto L_0x003e;
            case 49: goto L_0x0034;
            case 50: goto L_0x002a;
            case 51: goto L_0x0020;
            default: goto L_0x001f;
        };
    L_0x001f:
        goto L_0x0048;
    L_0x0020:
        r1 = "3";
        r7 = r7.equals(r1);
        if (r7 == 0) goto L_0x0048;
    L_0x0028:
        r7 = 3;
        goto L_0x0049;
    L_0x002a:
        r1 = "2";
        r7 = r7.equals(r1);
        if (r7 == 0) goto L_0x0048;
    L_0x0032:
        r7 = 2;
        goto L_0x0049;
    L_0x0034:
        r1 = "1";
        r7 = r7.equals(r1);
        if (r7 == 0) goto L_0x0048;
    L_0x003c:
        r7 = 1;
        goto L_0x0049;
    L_0x003e:
        r1 = "0";
        r7 = r7.equals(r1);
        if (r7 == 0) goto L_0x0048;
    L_0x0046:
        r7 = 0;
        goto L_0x0049;
    L_0x0048:
        r7 = -1;
    L_0x0049:
        if (r7 == 0) goto L_0x006a;
    L_0x004b:
        if (r7 == r5) goto L_0x005a;
    L_0x004d:
        if (r7 == r4) goto L_0x0057;
    L_0x004f:
        if (r7 == r3) goto L_0x0054;
    L_0x0051:
        r7 = "";
        return r7;
    L_0x0054:
        r7 = r0[r3];
        return r7;
    L_0x0057:
        r7 = r0[r4];
        return r7;
    L_0x005a:
        r7 = r6.isAwarded;
        if (r7 == 0) goto L_0x0061;
    L_0x005e:
        r7 = r0[r5];
        goto L_0x0069;
    L_0x0061:
        r7 = r6.mContext;
        r0 = com.slzhibo.library.R.string.fq_ly_to_be_delivered;
        r7 = r7.getString(r0);
    L_0x0069:
        return r7;
    L_0x006a:
        r7 = r0[r2];
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.AwardsHistoryAdapter.getStatusStr(com.slzhibo.library.model.AwardHistoryEntity):java.lang.String");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @androidx.annotation.ColorRes
    private int getStatusColor(com.slzhibo.library.model.AwardHistoryEntity r5) {
        /*
        r4 = this;
        r5 = r5.getWinningStatus();
        r5 = java.lang.String.valueOf(r5);
        r0 = r5.hashCode();
        r1 = 3;
        r2 = 2;
        r3 = 1;
        switch(r0) {
            case 48: goto L_0x0031;
            case 49: goto L_0x0027;
            case 50: goto L_0x001d;
            case 51: goto L_0x0013;
            default: goto L_0x0012;
        };
    L_0x0012:
        goto L_0x003b;
    L_0x0013:
        r0 = "3";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x003b;
    L_0x001b:
        r5 = 3;
        goto L_0x003c;
    L_0x001d:
        r0 = "2";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x003b;
    L_0x0025:
        r5 = 2;
        goto L_0x003c;
    L_0x0027:
        r0 = "1";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x003b;
    L_0x002f:
        r5 = 1;
        goto L_0x003c;
    L_0x0031:
        r0 = "0";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x003b;
    L_0x0039:
        r5 = 0;
        goto L_0x003c;
    L_0x003b:
        r5 = -1;
    L_0x003c:
        if (r5 == 0) goto L_0x0050;
    L_0x003e:
        if (r5 == r3) goto L_0x004d;
    L_0x0040:
        if (r5 == r2) goto L_0x004a;
    L_0x0042:
        if (r5 == r1) goto L_0x0047;
    L_0x0044:
        r5 = com.slzhibo.library.R.color.fq_text_black;
        return r5;
    L_0x0047:
        r5 = com.slzhibo.library.R.color.statusColorGrey;
        return r5;
    L_0x004a:
        r5 = com.slzhibo.library.R.color.statusColorGreen;
        return r5;
    L_0x004d:
        r5 = com.slzhibo.library.R.color.statusColorYellow;
        return r5;
    L_0x0050:
        r5 = com.slzhibo.library.R.color.statusColorRed;
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.AwardsHistoryAdapter.getStatusColor(com.slzhibo.library.model.AwardHistoryEntity):int");
    }
}
