package com.slzhibo.library.p018ui.adapter;

import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.LabelMenuAdapter */
/* loaded from: classes2.dex */
public class LabelMenuAdapter extends BaseQuickAdapter<LabelEntity, BaseViewHolder> {

    /* renamed from: a */
    public int f5686a;

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LabelEntity labelEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        baseViewHolder.setText(R$id.tv_menu_title, labelEntity.name);
        m16989a(adapterPosition, (TextView) baseViewHolder.getView(R$id.tv_menu_title));
    }

    /* renamed from: a */
    public final void m16989a(int i, TextView textView) {
        int i2 = this.f5686a;
        if (i2 != -1) {
            textView.setSelected(i2 == i);
        }
    }
}
