package com.slzhibo.library.ui.adapter;

import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.slzhibo.library.R;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class QMTaskListUserAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMTaskListUserAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        int i = R.id.tv_git_count;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("x");
        stringBuilder.append(qMInteractTaskEntity.giftNum);
        BaseViewHolder text = baseViewHolder.setText(i, stringBuilder.toString()).setText(R.id.tv_task_name, qMInteractTaskEntity.taskName).setText(R.id.tv_user_name, Html.fromHtml(this.mContext.getString(R.string.fq_qm_user_naming_tips, new Object[]{StringUtils.formatStrLen(qMInteractTaskEntity.putName, 5)})));
        int i2 = R.id.tv_progress_count;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(qMInteractTaskEntity.getChargeGiftNum());
        stringBuilder2.append("/");
        stringBuilder2.append(qMInteractTaskEntity.giftNum);
        text.setText(i2, stringBuilder2.toString()).setText(R.id.tv_gift_loading, TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_201) ? R.string.fq_qm_waiting_accept : R.string.fq_qm_waiting_for_performance).setText(R.id.tv_status, R.string.fq_qm_reward_one).setVisible(R.id.rl_git_count_bg, isRechargeTask(qMInteractTaskEntity) ^ true).setVisible(R.id.ll_progress_bg, isRechargeTask(qMInteractTaskEntity)).setVisible(R.id.tv_status, isShowStatus(qMInteractTaskEntity)).setVisible(R.id.tv_gift_loading, isShowWaiting(qMInteractTaskEntity)).addOnClickListener(new int[]{R.id.tv_status});
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_gift), qMInteractTaskEntity.giftUrl, R.drawable.fq_ic_gift_default);
        i = NumberUtils.string2int(qMInteractTaskEntity.giftNum, 0);
        qMInteractTaskEntity = NumberUtils.string2int(qMInteractTaskEntity.getChargeGiftNum(), 0);
        if (qMInteractTaskEntity > i) {
            qMInteractTaskEntity = i;
        }
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(R.id.progressBar);
        progressBar.setMax(i);
        progressBar.setProgress(qMInteractTaskEntity);
    }

    private boolean isRechargeTask(QMInteractTaskEntity qMInteractTaskEntity) {
        if (!(qMInteractTaskEntity.isChargeTask() || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101))) {
            if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103) == null) {
                return null;
            }
        }
        return true;
    }

    private boolean isShowStatus(QMInteractTaskEntity qMInteractTaskEntity) {
        return (!qMInteractTaskEntity.isChargeTask() || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101) == null) ? null : true;
    }

    private boolean isShowWaiting(QMInteractTaskEntity qMInteractTaskEntity) {
        if (!(TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_203) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_201) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_204))) {
            if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103) == null) {
                return null;
            }
        }
        return true;
    }
}
