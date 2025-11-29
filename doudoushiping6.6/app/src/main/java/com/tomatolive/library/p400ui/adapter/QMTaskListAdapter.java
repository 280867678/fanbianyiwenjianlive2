package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.QMInteractTaskEntity;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.adapter.QMTaskListAdapter */
/* loaded from: classes5.dex */
public class QMTaskListAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMTaskListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity != null) {
            int i = C14375R.C14378id.tv_git_count;
            int i2 = 0;
            BaseViewHolder text = baseViewHolder.setText(i, "x" + qMInteractTaskEntity.giftNum).setText(C14375R.C14378id.tv_task_name, qMInteractTaskEntity.taskName).setText(C14375R.C14378id.tv_user_name, Html.fromHtml(this.mContext.getString(C14375R.string.fq_qm_user_naming_tips, StringUtils.formatStrLen(qMInteractTaskEntity.putName, 5))));
            int i3 = C14375R.C14378id.tv_progress_count;
            text.setText(i3, qMInteractTaskEntity.getChargeGiftNum() + "/" + qMInteractTaskEntity.giftNum).setVisible(C14375R.C14378id.rl_git_count_bg, !isShowProgress(qMInteractTaskEntity)).setVisible(C14375R.C14378id.ll_progress_bg, isShowProgress(qMInteractTaskEntity)).setGone(C14375R.C14378id.tv_refuse, isTobeDealStatus(qMInteractTaskEntity)).setGone(C14375R.C14378id.tv_accept, isTobeDealStatus(qMInteractTaskEntity)).setVisible(C14375R.C14378id.tv_gift_loading, qMInteractTaskEntity.isStartTask).addOnClickListener(C14375R.C14378id.tv_refuse).addOnClickListener(C14375R.C14378id.tv_accept).addOnClickListener(C14375R.C14378id.tv_status);
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_gift), qMInteractTaskEntity.giftUrl, C14375R.C14377drawable.fq_ic_gift_default);
            int string2int = NumberUtils.string2int(qMInteractTaskEntity.giftNum, 0);
            int string2int2 = NumberUtils.string2int(qMInteractTaskEntity.getChargeGiftNum(), 0);
            if (string2int2 > string2int) {
                string2int2 = string2int;
            }
            ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(C14375R.C14378id.progressBar);
            progressBar.setMax(string2int);
            progressBar.setProgress(string2int2);
            TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_status);
            initStatusView(qMInteractTaskEntity, textView);
            if (!isShowStatus(qMInteractTaskEntity)) {
                i2 = 8;
            }
            textView.setVisibility(i2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void initStatusView(QMInteractTaskEntity qMInteractTaskEntity, TextView textView) {
        char c;
        String str = qMInteractTaskEntity.status;
        switch (str.hashCode()) {
            case 48626:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_101)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 48628:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_103)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 49589:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_203)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 49590:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_204)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            textView.setText(C14375R.string.fq_qm_task_status_start);
            textView.setBackgroundResource(C14375R.C14377drawable.fq_qm_primary_btn_light);
            textView.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_qm_primary));
        } else if (c == 1 || c == 2) {
            textView.setText(C14375R.string.fq_qm_task_status_done);
            textView.setBackgroundResource(C14375R.C14377drawable.fq_qm_primary_btn_selector);
            textView.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_white_color));
        } else if (c != 3) {
            textView.setText("");
            textView.setBackgroundResource(C14375R.C14377drawable.fq_qm_primary_btn_light);
            textView.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_qm_primary));
        } else {
            textView.setText(C14375R.string.fq_qm_task_status_revoke);
            textView.setBackgroundResource(C14375R.C14377drawable.fq_qm_shape_yellow);
            textView.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_white_color));
        }
    }

    private boolean isTobeDealStatus(QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity.isStartTask) {
            return false;
        }
        return TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_201);
    }

    private boolean isShowStatus(QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity.isStartTask) {
            return false;
        }
        return !isTobeDealStatus(qMInteractTaskEntity);
    }

    private boolean isShowProgress(QMInteractTaskEntity qMInteractTaskEntity) {
        return TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103);
    }
}
