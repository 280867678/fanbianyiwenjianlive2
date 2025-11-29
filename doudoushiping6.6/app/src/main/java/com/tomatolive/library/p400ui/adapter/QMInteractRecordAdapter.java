package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.content.ContextCompat;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.QMInteractTaskEntity;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.adapter.QMInteractRecordAdapter */
/* loaded from: classes5.dex */
public class QMInteractRecordAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMInteractRecordAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity != null) {
            BaseViewHolder text = baseViewHolder.setText(C14375R.C14378id.tv_task_name, qMInteractTaskEntity.taskName);
            int i = C14375R.C14378id.tv_gift_num;
            text.setText(i, "x" + qMInteractTaskEntity.giftNum).setText(C14375R.C14378id.tv_anchor_name, StringUtils.formatStrLen(qMInteractTaskEntity.anchorName, 5)).setText(C14375R.C14378id.tv_time, DateUtils.formatSecondToDateFormat(qMInteractTaskEntity.createTime, "yyyy-MM-dd HH:mm:ss"));
            initStatusView((TextView) baseViewHolder.getView(C14375R.C14378id.tv_status), qMInteractTaskEntity);
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_gift), qMInteractTaskEntity.giftUrl, C14375R.C14377drawable.fq_ic_gift_default);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void initStatusView(TextView textView, QMInteractTaskEntity qMInteractTaskEntity) {
        char c;
        String[] stringArray = this.mContext.getResources().getStringArray(C14375R.array.fq_qm_record_status);
        String str = qMInteractTaskEntity.status;
        switch (str.hashCode()) {
            case 49588:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_202)) {
                    c = 3;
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
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 49591:
                if (str.equals(ConstantUtils.QM_TASK_STATUS_205)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 49592:
                if (str.equals("206")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 49593:
                if (str.equals("207")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 49594:
                if (str.equals("208")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 49595:
                if (str.equals("209")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
                textView.setText(stringArray[0]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_qm_task_status_1));
                return;
            case 2:
                textView.setText(stringArray[1]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_qm_task_status_2));
                return;
            case 3:
            case 4:
                textView.setText(stringArray[2]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_qm_task_status_3));
                return;
            case 5:
            case 6:
            case 7:
                textView.setText(stringArray[3]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_qm_task_status_4));
                return;
            default:
                return;
        }
    }
}
