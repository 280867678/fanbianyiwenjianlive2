package com.tomatolive.library.p400ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.QMInteractTaskEntity;

/* renamed from: com.tomatolive.library.ui.adapter.QMTaskTagAdapter */
/* loaded from: classes5.dex */
public class QMTaskTagAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    private boolean isEdit = false;

    public QMTaskTagAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_task_name, qMInteractTaskEntity.taskName).setGone(C14375R.C14378id.iv_task_delete, this.isEdit).addOnClickListener(C14375R.C14378id.iv_task_delete);
    }

    public boolean isEdit() {
        return this.isEdit;
    }

    public void setEdit(boolean z) {
        this.isEdit = z;
        notifyDataSetChanged();
    }
}
