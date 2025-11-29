package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.QMInteractRecordAdapter */
/* loaded from: classes10.dex */
public class QMInteractRecordAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMInteractRecordAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        if (qMInteractTaskEntity != null) {
            BaseViewHolder text = baseViewHolder.setText(C6128R.C6133id.tv_task_name, qMInteractTaskEntity.taskName);
            int i = C6128R.C6133id.tv_gift_num;
            text.setText(i, "x" + qMInteractTaskEntity.giftNum).setText(C6128R.C6133id.tv_anchor_name, StringUtils.formatStrLen(qMInteractTaskEntity.anchorName, 5)).setText(C6128R.C6133id.tv_time, DateUtils.formatSecondToDateFormat(qMInteractTaskEntity.createTime, DateUtils.C_TIME_PATTON_DEFAULT));
            initStatusView((TextView) baseViewHolder.getView(C6128R.C6133id.tv_status), qMInteractTaskEntity);
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_gift), qMInteractTaskEntity.giftUrl, C6128R.C6132drawable.fq_ic_gift_default);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void initStatusView(TextView textView, QMInteractTaskEntity qMInteractTaskEntity) {
        char c;
        String[] stringArray = this.mContext.getResources().getStringArray(C6128R.array.fq_qm_record_status);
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
                textView.setTextColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_qm_task_status_1));
                return;
            case 2:
                textView.setText(stringArray[1]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_qm_task_status_2));
                return;
            case 3:
            case 4:
                textView.setText(stringArray[2]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_qm_task_status_3));
                return;
            case 5:
            case 6:
            case 7:
                textView.setText(stringArray[3]);
                textView.setTextColor(ContextCompat.getColor(this.mContext, C6128R.C6131color.fq_qm_task_status_4));
                return;
            default:
                return;
        }
    }
}
