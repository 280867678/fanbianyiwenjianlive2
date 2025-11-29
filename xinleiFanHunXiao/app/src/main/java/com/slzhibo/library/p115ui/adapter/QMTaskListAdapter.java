package com.slzhibo.library.p115ui.adapter;

import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.QMTaskListAdapter */
/* loaded from: classes10.dex */
public class QMTaskListAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMTaskListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity != null) {
            int i = C6128R.C6133id.tv_git_count;
            int i2 = 0;
            BaseViewHolder text = baseViewHolder.setText(i, "x" + qMInteractTaskEntity.giftNum).setText(C6128R.C6133id.tv_task_name, qMInteractTaskEntity.taskName).setText(C6128R.C6133id.tv_user_name, Html.fromHtml(this.mContext.getString(C6128R.string.fq_qm_user_naming_tips, StringUtils.formatStrLen(qMInteractTaskEntity.putName, 5))));
            int i3 = C6128R.C6133id.tv_progress_count;
            text.setText(i3, qMInteractTaskEntity.getChargeGiftNum() + "/" + qMInteractTaskEntity.giftNum).setVisible(C6128R.C6133id.rl_git_count_bg, !isShowProgress(qMInteractTaskEntity)).setVisible(C6128R.C6133id.ll_progress_bg, isShowProgress(qMInteractTaskEntity)).setGone(C6128R.C6133id.tv_refuse, isTobeDealStatus(qMInteractTaskEntity)).setGone(C6128R.C6133id.tv_accept, isTobeDealStatus(qMInteractTaskEntity)).setVisible(C6128R.C6133id.tv_gift_loading, qMInteractTaskEntity.isStartTask).addOnClickListener(C6128R.C6133id.tv_refuse).addOnClickListener(C6128R.C6133id.tv_accept).addOnClickListener(C6128R.C6133id.tv_status);
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_gift), qMInteractTaskEntity.giftUrl, C6128R.C6132drawable.fq_ic_gift_default);
            int string2int = NumberUtils.string2int(qMInteractTaskEntity.giftNum, 0);
            int string2int2 = NumberUtils.string2int(qMInteractTaskEntity.getChargeGiftNum(), 0);
            if (string2int2 > string2int) {
                string2int2 = string2int;
            }
            ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(C6128R.C6133id.progressBar);
            progressBar.setMax(string2int);
            progressBar.setProgress(string2int2);
            TextView textView = (TextView) baseViewHolder.getView(C6128R.C6133id.tv_status);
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
            textView.setText(C6128R.string.fq_qm_task_status_start);
            textView.setBackgroundResource(C6128R.C6132drawable.fq_qm_primary_btn_light);
            textView.setTextColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_qm_primary));
        } else if (c == 1 || c == 2) {
            textView.setText(C6128R.string.fq_qm_task_status_done);
            textView.setBackgroundResource(C6128R.C6132drawable.fq_qm_primary_btn_selector);
            textView.setTextColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_text_white_color));
        } else if (c != 3) {
            textView.setText("");
            textView.setBackgroundResource(C6128R.C6132drawable.fq_qm_primary_btn_light);
            textView.setTextColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_qm_primary));
        } else {
            textView.setText(C6128R.string.fq_qm_task_status_revoke);
            textView.setBackgroundResource(C6128R.C6132drawable.fq_qm_shape_yellow);
            textView.setTextColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_text_white_color));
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
