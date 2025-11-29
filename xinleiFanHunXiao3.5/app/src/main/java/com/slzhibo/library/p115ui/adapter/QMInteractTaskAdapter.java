package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.QMInteractTaskAdapter */
/* loaded from: classes6.dex */
public class QMInteractTaskAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMInteractTaskAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        int i = C6134R.C6139id.tv_count;
        baseViewHolder.setText(i, "x" + qMInteractTaskEntity.giftNum).setText(C6134R.C6139id.tv_task_name, qMInteractTaskEntity.taskName).setVisible(C6134R.C6139id.iv_edit, qMInteractTaskEntity.isEdit).setVisible(C6134R.C6139id.iv_delete, qMInteractTaskEntity.isEdit).setVisible(C6134R.C6139id.iv_more, !qMInteractTaskEntity.isEdit).setGone(C6134R.C6139id.iv_check, !qMInteractTaskEntity.isEdit).addOnClickListener(C6134R.C6139id.iv_check).addOnClickListener(C6134R.C6139id.iv_edit).addOnClickListener(C6134R.C6139id.iv_delete).addOnClickListener(C6134R.C6139id.iv_more).getView(C6134R.C6139id.iv_check).setSelected(qMInteractTaskEntity.isSelected);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_gift), qMInteractTaskEntity.giftUrl, C6134R.C6138drawable.fq_ic_gift_default);
    }
}
