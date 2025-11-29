package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class QMInteractRecordAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMInteractRecordAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity != null) {
            BaseViewHolder text = baseViewHolder.setText(R.id.tv_task_name, qMInteractTaskEntity.taskName);
            int i = R.id.tv_gift_num;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("x");
            stringBuilder.append(qMInteractTaskEntity.giftNum);
            text.setText(i, stringBuilder.toString()).setText(R.id.tv_anchor_name, StringUtils.formatStrLen(qMInteractTaskEntity.anchorName, 5)).setText(R.id.tv_time, DateUtils.formatSecondToDateFormat(qMInteractTaskEntity.createTime, DateUtils.C_TIME_PATTON_DEFAULT));
            TextView textView = (TextView) baseViewHolder.getView(R.id.tv_status);
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_gift);
            initStatusView(textView, qMInteractTaskEntity);
            GlideUtils.loadImage(this.mContext, imageView, qMInteractTaskEntity.giftUrl, R.drawable.fq_ic_gift_default);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void initStatusView(android.widget.TextView r7, com.slzhibo.library.model.QMInteractTaskEntity r8) {
        /*
        r6 = this;
        r0 = r6.mContext;
        r0 = r0.getResources();
        r1 = com.slzhibo.library.R.array.fq_qm_record_status;
        r0 = r0.getStringArray(r1);
        r8 = r8.status;
        r1 = r8.hashCode();
        r2 = 3;
        r3 = 2;
        r4 = 1;
        r5 = 0;
        switch(r1) {
            case 49588: goto L_0x0060;
            case 49589: goto L_0x0056;
            case 49590: goto L_0x004c;
            case 49591: goto L_0x0042;
            case 49592: goto L_0x0038;
            case 49593: goto L_0x002e;
            case 49594: goto L_0x0024;
            case 49595: goto L_0x001a;
            default: goto L_0x0019;
        };
    L_0x0019:
        goto L_0x006a;
    L_0x001a:
        r1 = "209";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x006a;
    L_0x0022:
        r8 = 4;
        goto L_0x006b;
    L_0x0024:
        r1 = "208";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x006a;
    L_0x002c:
        r8 = 7;
        goto L_0x006b;
    L_0x002e:
        r1 = "207";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x006a;
    L_0x0036:
        r8 = 6;
        goto L_0x006b;
    L_0x0038:
        r1 = "206";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x006a;
    L_0x0040:
        r8 = 5;
        goto L_0x006b;
    L_0x0042:
        r1 = "205";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x006a;
    L_0x004a:
        r8 = 2;
        goto L_0x006b;
    L_0x004c:
        r1 = "204";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x006a;
    L_0x0054:
        r8 = 1;
        goto L_0x006b;
    L_0x0056:
        r1 = "203";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x006a;
    L_0x005e:
        r8 = 0;
        goto L_0x006b;
    L_0x0060:
        r1 = "202";
        r8 = r8.equals(r1);
        if (r8 == 0) goto L_0x006a;
    L_0x0068:
        r8 = 3;
        goto L_0x006b;
    L_0x006a:
        r8 = -1;
    L_0x006b:
        switch(r8) {
            case 0: goto L_0x00a2;
            case 1: goto L_0x00a2;
            case 2: goto L_0x0091;
            case 3: goto L_0x0080;
            case 4: goto L_0x0080;
            case 5: goto L_0x006f;
            case 6: goto L_0x006f;
            case 7: goto L_0x006f;
            default: goto L_0x006e;
        };
    L_0x006e:
        goto L_0x00b2;
    L_0x006f:
        r8 = r0[r2];
        r7.setText(r8);
        r8 = r6.mContext;
        r0 = com.slzhibo.library.R.color.fq_qm_task_status_4;
        r8 = androidx.core.content.ContextCompat.getColor(r8, r0);
        r7.setTextColor(r8);
        goto L_0x00b2;
    L_0x0080:
        r8 = r0[r3];
        r7.setText(r8);
        r8 = r6.mContext;
        r0 = com.slzhibo.library.R.color.fq_qm_task_status_3;
        r8 = androidx.core.content.ContextCompat.getColor(r8, r0);
        r7.setTextColor(r8);
        goto L_0x00b2;
    L_0x0091:
        r8 = r0[r4];
        r7.setText(r8);
        r8 = r6.mContext;
        r0 = com.slzhibo.library.R.color.fq_qm_task_status_2;
        r8 = androidx.core.content.ContextCompat.getColor(r8, r0);
        r7.setTextColor(r8);
        goto L_0x00b2;
    L_0x00a2:
        r8 = r0[r5];
        r7.setText(r8);
        r8 = r6.mContext;
        r0 = com.slzhibo.library.R.color.fq_qm_task_status_1;
        r8 = androidx.core.content.ContextCompat.getColor(r8, r0);
        r7.setTextColor(r8);
    L_0x00b2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.QMInteractRecordAdapter.initStatusView(android.widget.TextView, com.slzhibo.library.model.QMInteractTaskEntity):void");
    }
}
