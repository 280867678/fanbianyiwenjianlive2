package com.slzhibo.library.p018ui.adapter;

import android.support.p001v4.content.ContextCompat;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.QMTagAdapter */
/* loaded from: classes2.dex */
public class QMTagAdapter extends BaseQuickAdapter<QMInteractTaskEntity, BaseViewHolder> {

    /* renamed from: a */
    public int f5696a = -1;

    public QMTagAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, QMInteractTaskEntity qMInteractTaskEntity) {
        boolean z = this.f5696a == baseViewHolder.getAdapterPosition();
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_tag_name);
        textView.setText(qMInteractTaskEntity.taskName);
        textView.setTextColor(ContextCompat.getColor(this.mContext, z ? R$color.fq_qm_primary : R$color.fq_qm_gray));
        textView.setSelected(z);
    }

    /* renamed from: a */
    public void m16926a(int i) {
        this.f5696a = i;
        notifyDataSetChanged();
    }
}
