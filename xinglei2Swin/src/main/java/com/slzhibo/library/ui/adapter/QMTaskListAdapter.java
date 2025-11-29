package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class QMTaskListAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMTaskListAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity != null) {
            int i = R.id.tv_git_count;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("x");
            stringBuilder.append(qMInteractTaskEntity.giftNum);
            BaseViewHolder text = baseViewHolder.setText(i, stringBuilder.toString()).setText(R.id.tv_task_name, qMInteractTaskEntity.taskName);
            int i2 = R.id.tv_user_name;
            Context context = this.mContext;
            int i3 = R.string.fq_qm_user_naming_tips;
            Object[] objArr = new Object[1];
            int i4 = 0;
            objArr[0] = StringUtils.formatStrLen(qMInteractTaskEntity.putName, 5);
            text = text.setText(i2, Html.fromHtml(context.getString(i3, objArr)));
            i2 = R.id.tv_progress_count;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(qMInteractTaskEntity.getChargeGiftNum());
            stringBuilder2.append("/");
            stringBuilder2.append(qMInteractTaskEntity.giftNum);
            text.setText(i2, stringBuilder2.toString()).setVisible(R.id.rl_git_count_bg, isShowProgress(qMInteractTaskEntity) ^ true).setVisible(R.id.ll_progress_bg, isShowProgress(qMInteractTaskEntity)).setGone(R.id.tv_refuse, isTobeDealStatus(qMInteractTaskEntity)).setGone(R.id.tv_accept, isTobeDealStatus(qMInteractTaskEntity)).setVisible(R.id.tv_gift_loading, qMInteractTaskEntity.isStartTask).addOnClickListener(new int[]{R.id.tv_refuse}).addOnClickListener(new int[]{R.id.tv_accept}).addOnClickListener(new int[]{R.id.tv_status});
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_gift), qMInteractTaskEntity.giftUrl, R.drawable.fq_ic_gift_default);
            i = NumberUtils.string2int(qMInteractTaskEntity.giftNum, 0);
            i2 = NumberUtils.string2int(qMInteractTaskEntity.getChargeGiftNum(), 0);
            if (i2 > i) {
                i2 = i;
            }
            ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R.id.progressBar);
            progressBar.setMax(i);
            progressBar.setProgress(i2);
            TextView textView = (TextView) baseViewHolder.getView(R.id.tv_status);
            initStatusView(qMInteractTaskEntity, textView);
            if (isShowStatus(qMInteractTaskEntity) == null) {
                i4 = 8;
            }
            textView.setVisibility(i4);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void initStatusView(com.slzhibo.library.model.QMInteractTaskEntity r5, android.widget.TextView r6) {
        /*
        r4 = this;
        r5 = r5.status;
        r0 = r5.hashCode();
        r1 = 3;
        r2 = 2;
        r3 = 1;
        switch(r0) {
            case 48626: goto L_0x002b;
            case 48628: goto L_0x0021;
            case 49589: goto L_0x0017;
            case 49590: goto L_0x000d;
            default: goto L_0x000c;
        };
    L_0x000c:
        goto L_0x0035;
    L_0x000d:
        r0 = "204";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0035;
    L_0x0015:
        r5 = 2;
        goto L_0x0036;
    L_0x0017:
        r0 = "203";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0035;
    L_0x001f:
        r5 = 0;
        goto L_0x0036;
    L_0x0021:
        r0 = "103";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0035;
    L_0x0029:
        r5 = 1;
        goto L_0x0036;
    L_0x002b:
        r0 = "101";
        r5 = r5.equals(r0);
        if (r5 == 0) goto L_0x0035;
    L_0x0033:
        r5 = 3;
        goto L_0x0036;
    L_0x0035:
        r5 = -1;
    L_0x0036:
        if (r5 == 0) goto L_0x0080;
    L_0x0038:
        if (r5 == r3) goto L_0x006a;
    L_0x003a:
        if (r5 == r2) goto L_0x006a;
    L_0x003c:
        if (r5 == r1) goto L_0x0054;
    L_0x003e:
        r5 = "";
        r6.setText(r5);
        r5 = com.slzhibo.library.R.drawable.fq_qm_primary_btn_light;
        r6.setBackgroundResource(r5);
        r5 = r4.mContext;
        r0 = com.slzhibo.library.R.color.fq_qm_primary;
        r5 = androidx.core.content.ContextCompat.getColor(r5, r0);
        r6.setTextColor(r5);
        goto L_0x0095;
    L_0x0054:
        r5 = com.slzhibo.library.R.string.fq_qm_task_status_revoke;
        r6.setText(r5);
        r5 = com.slzhibo.library.R.drawable.fq_qm_shape_yellow;
        r6.setBackgroundResource(r5);
        r5 = r4.mContext;
        r0 = com.slzhibo.library.R.color.fq_text_white_color;
        r5 = androidx.core.content.ContextCompat.getColor(r5, r0);
        r6.setTextColor(r5);
        goto L_0x0095;
    L_0x006a:
        r5 = com.slzhibo.library.R.string.fq_qm_task_status_done;
        r6.setText(r5);
        r5 = com.slzhibo.library.R.drawable.fq_qm_primary_btn_selector;
        r6.setBackgroundResource(r5);
        r5 = r4.mContext;
        r0 = com.slzhibo.library.R.color.fq_text_white_color;
        r5 = androidx.core.content.ContextCompat.getColor(r5, r0);
        r6.setTextColor(r5);
        goto L_0x0095;
    L_0x0080:
        r5 = com.slzhibo.library.R.string.fq_qm_task_status_start;
        r6.setText(r5);
        r5 = com.slzhibo.library.R.drawable.fq_qm_primary_btn_light;
        r6.setBackgroundResource(r5);
        r5 = r4.mContext;
        r0 = com.slzhibo.library.R.color.fq_qm_primary;
        r5 = androidx.core.content.ContextCompat.getColor(r5, r0);
        r6.setTextColor(r5);
    L_0x0095:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.adapter.QMTaskListAdapter.initStatusView(com.slzhibo.library.model.QMInteractTaskEntity, android.widget.TextView):void");
    }

    private boolean isTobeDealStatus(QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity.isStartTask) {
            return null;
        }
        return TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_201);
    }

    private boolean isShowStatus(QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity.isStartTask) {
            return null;
        }
        return isTobeDealStatus(qMInteractTaskEntity) ^ 1;
    }

    private boolean isShowProgress(QMInteractTaskEntity qMInteractTaskEntity) {
        if (!TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101)) {
            if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103) == null) {
                return null;
            }
        }
        return true;
    }
}
