package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.slzhibo.library.R;
import com.slzhibo.library.model.AwardDetailEntity;
import com.slzhibo.library.utils.DateUtils;

public class LeaveMsgHeadView extends LinearLayout {
    private Context context;
    private TextView mTvAddAddress;
    private TextView mTvFirstLine;
    private TextView mTvPrizeName;
    private TextView mTvSecondLine;
    private TextView tvTime;
    private TextView tvTips;

    public LeaveMsgHeadView(Context context) {
        super(context);
        initView(context);
    }

    public LeaveMsgHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        this.context = context;
        LinearLayout.inflate(context, R.layout.fq_layout_head_view_leave_msg, this);
        this.mTvPrizeName = (TextView) findViewById(R.id.tv_prize_name);
        this.mTvFirstLine = (TextView) findViewById(R.id.tv_first_line);
        this.mTvSecondLine = (TextView) findViewById(R.id.tv_second_line);
        this.mTvAddAddress = (TextView) findViewById(R.id.tv_add_receive_address);
        this.tvTips = (TextView) findViewById(R.id.tv_tips);
        this.tvTime = (TextView) findViewById(R.id.tv_time);
    }

    public void initData(boolean z, AwardDetailEntity awardDetailEntity) {
        String[] stringArray = getContext().getResources().getStringArray(R.array.fq_write_address_award_tips);
        this.tvTips.setText(z ? stringArray[0] : stringArray[1]);
        updateWinningStatus(z, awardDetailEntity.getWinningStatus());
        this.tvTime.setText(getTimeStr(awardDetailEntity));
        if (z) {
            this.mTvPrizeName.setText(awardDetailEntity.getPrizeName());
            this.mTvFirstLine.setText(this.context.getString(R.string.fq_hd_room_id, new Object[]{awardDetailEntity.getAnchorName(), awardDetailEntity.getLiveId()}));
            this.mTvSecondLine.setText(R.string.fq_hd_receive_award_type);
            return;
        }
        this.mTvPrizeName.setText(awardDetailEntity.getPrizeName());
        this.mTvFirstLine.setText(this.context.getString(R.string.fq_hd_award_detail, new Object[]{awardDetailEntity.getPartDetail()}));
        this.mTvSecondLine.setText(this.context.getString(R.string.fq_hd_award_type, new Object[]{awardDetailEntity.getDrawTypeDesc()}));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void updateWinningStatus(boolean r8, java.lang.String r9) {
        /*
        r7 = this;
        r0 = r7.getContext();
        r0 = r0.getResources();
        r1 = com.slzhibo.library.R.array.fq_write_address_tips;
        r0 = r0.getStringArray(r1);
        r1 = r7.getContext();
        r1 = r1.getResources();
        r2 = com.slzhibo.library.R.array.fq_write_address_tips_2;
        r1 = r1.getStringArray(r2);
        r2 = r9.hashCode();
        r3 = 3;
        r4 = 2;
        r5 = 0;
        r6 = 1;
        switch(r2) {
            case 48: goto L_0x0046;
            case 49: goto L_0x003c;
            case 50: goto L_0x0032;
            case 51: goto L_0x0028;
            default: goto L_0x0027;
        };
    L_0x0027:
        goto L_0x0050;
    L_0x0028:
        r2 = "3";
        r9 = r9.equals(r2);
        if (r9 == 0) goto L_0x0050;
    L_0x0030:
        r9 = 3;
        goto L_0x0051;
    L_0x0032:
        r2 = "2";
        r9 = r9.equals(r2);
        if (r9 == 0) goto L_0x0050;
    L_0x003a:
        r9 = 2;
        goto L_0x0051;
    L_0x003c:
        r2 = "1";
        r9 = r9.equals(r2);
        if (r9 == 0) goto L_0x0050;
    L_0x0044:
        r9 = 1;
        goto L_0x0051;
    L_0x0046:
        r2 = "0";
        r9 = r9.equals(r2);
        if (r9 == 0) goto L_0x0050;
    L_0x004e:
        r9 = 0;
        goto L_0x0051;
    L_0x0050:
        r9 = -1;
    L_0x0051:
        if (r9 == 0) goto L_0x00df;
    L_0x0053:
        if (r9 == r6) goto L_0x00b6;
    L_0x0055:
        if (r9 == r4) goto L_0x0084;
    L_0x0057:
        if (r9 == r3) goto L_0x005b;
    L_0x0059:
        goto L_0x0110;
    L_0x005b:
        r9 = r7.mTvAddAddress;
        r2 = com.slzhibo.library.R.drawable.fq_hd_award_detail_address_bg3;
        r9.setBackgroundResource(r2);
        r9 = r7.mTvAddAddress;
        r2 = r7.getResources();
        r4 = com.slzhibo.library.R.color.fq_add_address_color_gray;
        r2 = r2.getColor(r4);
        r9.setTextColor(r2);
        r9 = r7.mTvAddAddress;
        if (r8 == 0) goto L_0x0078;
    L_0x0075:
        r8 = r0[r3];
        goto L_0x007a;
    L_0x0078:
        r8 = r1[r3];
    L_0x007a:
        r9.setText(r8);
        r8 = r7.mTvAddAddress;
        r8.setEnabled(r5);
        goto L_0x0110;
    L_0x0084:
        r9 = r7.mTvAddAddress;
        if (r8 == 0) goto L_0x008b;
    L_0x0088:
        r2 = com.slzhibo.library.R.drawable.fq_hd_award_detail_address_bg2;
        goto L_0x008d;
    L_0x008b:
        r2 = com.slzhibo.library.R.drawable.fq_hd_award_detail_address_bg3;
    L_0x008d:
        r9.setBackgroundResource(r2);
        r9 = r7.mTvAddAddress;
        r2 = r7.getResources();
        if (r8 == 0) goto L_0x009b;
    L_0x0098:
        r3 = com.slzhibo.library.R.color.fq_add_address_color;
        goto L_0x009d;
    L_0x009b:
        r3 = com.slzhibo.library.R.color.fq_add_address_color_gray;
    L_0x009d:
        r2 = r2.getColor(r3);
        r9.setTextColor(r2);
        r9 = r7.mTvAddAddress;
        if (r8 == 0) goto L_0x00ab;
    L_0x00a8:
        r8 = r0[r4];
        goto L_0x00ad;
    L_0x00ab:
        r8 = r1[r4];
    L_0x00ad:
        r9.setText(r8);
        r8 = r7.mTvAddAddress;
        r8.setEnabled(r5);
        goto L_0x0110;
    L_0x00b6:
        r9 = r7.mTvAddAddress;
        r2 = com.slzhibo.library.R.drawable.fq_hd_award_detail_address_bg2;
        r9.setBackgroundResource(r2);
        r9 = r7.mTvAddAddress;
        r2 = r7.getResources();
        r3 = com.slzhibo.library.R.color.fq_add_address_color;
        r2 = r2.getColor(r3);
        r9.setTextColor(r2);
        r9 = r7.mTvAddAddress;
        if (r8 == 0) goto L_0x00d3;
    L_0x00d0:
        r0 = r0[r6];
        goto L_0x00d5;
    L_0x00d3:
        r0 = r1[r6];
    L_0x00d5:
        r9.setText(r0);
        r9 = r7.mTvAddAddress;
        r8 = r8 ^ r6;
        r9.setEnabled(r8);
        goto L_0x0110;
    L_0x00df:
        r9 = r7.mTvAddAddress;
        if (r8 == 0) goto L_0x00e6;
    L_0x00e3:
        r2 = com.slzhibo.library.R.drawable.fq_hd_award_detail_address_bg;
        goto L_0x00e8;
    L_0x00e6:
        r2 = com.slzhibo.library.R.drawable.fq_hd_award_detail_address_bg2;
    L_0x00e8:
        r9.setBackgroundResource(r2);
        r9 = r7.mTvAddAddress;
        r2 = r7.getResources();
        if (r8 == 0) goto L_0x00f6;
    L_0x00f3:
        r3 = com.slzhibo.library.R.color.fq_hd_lottery_primary;
        goto L_0x00f8;
    L_0x00f6:
        r3 = com.slzhibo.library.R.color.fq_add_address_color;
    L_0x00f8:
        r2 = r2.getColor(r3);
        r9.setTextColor(r2);
        r9 = r7.mTvAddAddress;
        if (r8 == 0) goto L_0x0106;
    L_0x0103:
        r8 = r0[r5];
        goto L_0x0108;
    L_0x0106:
        r8 = r1[r5];
    L_0x0108:
        r9.setText(r8);
        r8 = r7.mTvAddAddress;
        r8.setEnabled(r6);
    L_0x0110:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.headview.LeaveMsgHeadView.updateWinningStatus(boolean, java.lang.String):void");
    }

    public void setAddressOnClickListener(OnClickListener onClickListener) {
        if (onClickListener != null) {
            this.mTvAddAddress.setOnClickListener(onClickListener);
        }
    }

    private String getTimeStr(AwardDetailEntity awardDetailEntity) {
        return DateUtils.formatSecondToDateFormat(awardDetailEntity.getWinningTime(), DateUtils.C_DATE_PATTON_DATE_CHINA_7);
    }
}
