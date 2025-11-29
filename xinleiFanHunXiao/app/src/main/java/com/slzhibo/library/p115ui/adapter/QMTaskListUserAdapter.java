package com.slzhibo.library.p115ui.adapter;

import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.QMTaskListUserAdapter */
/* loaded from: classes10.dex */
public class QMTaskListUserAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMTaskListUserAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        int i = C6128R.C6133id.tv_git_count;
        BaseViewHolder text = baseViewHolder.setText(i, "x" + qMInteractTaskEntity.giftNum).setText(C6128R.C6133id.tv_task_name, qMInteractTaskEntity.taskName).setText(C6128R.C6133id.tv_user_name, Html.fromHtml(this.mContext.getString(C6128R.string.fq_qm_user_naming_tips, StringUtils.formatStrLen(qMInteractTaskEntity.putName, 5))));
        int i2 = C6128R.C6133id.tv_progress_count;
        text.setText(i2, qMInteractTaskEntity.getChargeGiftNum() + "/" + qMInteractTaskEntity.giftNum).setText(C6128R.C6133id.tv_gift_loading, TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_201) ? C6128R.string.fq_qm_waiting_accept : C6128R.string.fq_qm_waiting_for_performance).setText(C6128R.C6133id.tv_status, C6128R.string.fq_qm_reward_one).setVisible(C6128R.C6133id.rl_git_count_bg, !isRechargeTask(qMInteractTaskEntity)).setVisible(C6128R.C6133id.ll_progress_bg, isRechargeTask(qMInteractTaskEntity)).setVisible(C6128R.C6133id.tv_status, isShowStatus(qMInteractTaskEntity)).setVisible(C6128R.C6133id.tv_gift_loading, isShowWaiting(qMInteractTaskEntity)).addOnClickListener(C6128R.C6133id.tv_status);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_gift), qMInteractTaskEntity.giftUrl, C6128R.C6132drawable.fq_ic_gift_default);
        int string2int = NumberUtils.string2int(qMInteractTaskEntity.giftNum, 0);
        int string2int2 = NumberUtils.string2int(qMInteractTaskEntity.getChargeGiftNum(), 0);
        if (string2int2 > string2int) {
            string2int2 = string2int;
        }
        ProgressBar progressBar = (ProgressBar) baseViewHolder.getView(C6128R.C6133id.progressBar);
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
