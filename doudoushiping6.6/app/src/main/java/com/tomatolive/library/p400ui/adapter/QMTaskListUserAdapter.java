package com.tomatolive.library.p400ui.adapter;

import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.QMInteractTaskEntity;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.adapter.QMTaskListUserAdapter */
/* loaded from: classes5.dex */
public class QMTaskListUserAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMTaskListUserAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        int i = C14375R.C14378id.tv_git_count;
        BaseViewHolder text = baseViewHolder.setText(i, "x" + qMInteractTaskEntity.giftNum).setText(C14375R.C14378id.tv_task_name, qMInteractTaskEntity.taskName).setText(C14375R.C14378id.tv_user_name, Html.fromHtml(this.mContext.getString(C14375R.string.fq_qm_user_naming_tips, StringUtils.formatStrLen(qMInteractTaskEntity.putName, 5))));
        int i2 = C14375R.C14378id.tv_progress_count;
        text.setText(i2, qMInteractTaskEntity.getChargeGiftNum() + "/" + qMInteractTaskEntity.giftNum).setText(C14375R.C14378id.tv_gift_loading, TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_201) ? C14375R.string.fq_qm_waiting_accept : C14375R.string.fq_qm_waiting_for_performance).setText(C14375R.C14378id.tv_status, C14375R.string.fq_qm_reward_one).setVisible(C14375R.C14378id.rl_git_count_bg, !isRechargeTask(qMInteractTaskEntity)).setVisible(C14375R.C14378id.ll_progress_bg, isRechargeTask(qMInteractTaskEntity)).setVisible(C14375R.C14378id.tv_status, isShowStatus(qMInteractTaskEntity)).setVisible(C14375R.C14378id.tv_gift_loading, isShowWaiting(qMInteractTaskEntity)).addOnClickListener(C14375R.C14378id.tv_status);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_gift), qMInteractTaskEntity.giftUrl, C14375R.C14377drawable.fq_ic_gift_default);
        int string2int = NumberUtils.string2int(qMInteractTaskEntity.giftNum, 0);
        int string2int2 = NumberUtils.string2int(qMInteractTaskEntity.getChargeGiftNum(), 0);
        if (string2int2 > string2int) {
            string2int2 = string2int;
        }
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(C14375R.C14378id.progressBar);
        progressBar.setMax(string2int);
        progressBar.setProgress(string2int2);
    }

    private boolean isRechargeTask(QMInteractTaskEntity qMInteractTaskEntity) {
        return qMInteractTaskEntity.isChargeTask() || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103);
    }

    private boolean isShowStatus(QMInteractTaskEntity qMInteractTaskEntity) {
        return qMInteractTaskEntity.isChargeTask() && TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101);
    }

    private boolean isShowWaiting(QMInteractTaskEntity qMInteractTaskEntity) {
        return TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_203) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_201) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_204) || TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103);
    }
}
