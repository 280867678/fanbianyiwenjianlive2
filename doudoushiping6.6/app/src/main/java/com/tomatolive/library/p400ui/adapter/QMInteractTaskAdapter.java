package com.tomatolive.library.p400ui.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.QMInteractTaskEntity;
import com.tomatolive.library.utils.GlideUtils;

/* renamed from: com.tomatolive.library.ui.adapter.QMInteractTaskAdapter */
/* loaded from: classes5.dex */
public class QMInteractTaskAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    public QMInteractTaskAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        int i = C14375R.C14378id.tv_count;
        baseViewHolder.setText(i, "x" + qMInteractTaskEntity.giftNum).setText(C14375R.C14378id.tv_task_name, qMInteractTaskEntity.taskName).setVisible(C14375R.C14378id.iv_edit, qMInteractTaskEntity.isEdit).setVisible(C14375R.C14378id.iv_delete, qMInteractTaskEntity.isEdit).setVisible(C14375R.C14378id.iv_more, !qMInteractTaskEntity.isEdit).setGone(C14375R.C14378id.iv_check, !qMInteractTaskEntity.isEdit).addOnClickListener(C14375R.C14378id.iv_check).addOnClickListener(C14375R.C14378id.iv_edit).addOnClickListener(C14375R.C14378id.iv_delete).addOnClickListener(C14375R.C14378id.iv_more).getView(C14375R.C14378id.iv_check).setSelected(qMInteractTaskEntity.isSelected);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_gift), qMInteractTaskEntity.giftUrl, C14375R.C14377drawable.fq_ic_gift_default);
    }
}
