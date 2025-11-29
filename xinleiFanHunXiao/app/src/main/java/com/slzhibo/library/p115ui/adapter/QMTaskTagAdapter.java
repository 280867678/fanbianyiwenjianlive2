package com.slzhibo.library.p115ui.adapter;

import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.QMTaskTagAdapter */
/* loaded from: classes10.dex */
public class QMTaskTagAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {
    private boolean isEdit = false;

    public QMTaskTagAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_task_name, qMInteractTaskEntity.taskName).setGone(C6128R.C6133id.iv_task_delete, this.isEdit).addOnClickListener(C6128R.C6133id.iv_task_delete);
    }

    public boolean isEdit() {
        return this.isEdit;
    }

    public void setEdit(boolean z) {
        this.isEdit = z;
        notifyDataSetChanged();
    }
}
