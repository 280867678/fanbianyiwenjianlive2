package com.slzhibo.library.p018ui.adapter;

import com.slzhibo.library.R$id;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.QMTaskTagAdapter */
/* loaded from: classes2.dex */
public class QMTaskTagAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {

    /* renamed from: a */
    public boolean f5697a = false;

    public QMTaskTagAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        baseViewHolder.setText(R$id.tv_task_name, qMInteractTaskEntity.taskName).setGone(R$id.iv_task_delete, this.f5697a).addOnClickListener(R$id.iv_task_delete);
    }

    /* renamed from: a */
    public boolean m16915a() {
        return this.f5697a;
    }

    /* renamed from: a */
    public void m16913a(boolean z) {
        this.f5697a = z;
        notifyDataSetChanged();
    }
}
