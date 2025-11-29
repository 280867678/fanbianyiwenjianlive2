package com.slzhibo.library.p018ui.adapter;

import android.support.annotation.LayoutRes;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.ReportTypeAdapter */
/* loaded from: classes2.dex */
public class ReportTypeAdapter extends BaseQuickAdapter<ReportTypeEntity, BaseViewHolder> {

    /* renamed from: a */
    public int f5700a = -1;

    public ReportTypeAdapter(@LayoutRes int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ReportTypeEntity reportTypeEntity) {
        baseViewHolder.setText(R$id.tv_type, reportTypeEntity.desc).getView(R$id.tv_type).setSelected(this.f5700a == baseViewHolder.getAdapterPosition());
    }

    /* renamed from: a */
    public void m16902a(int i) {
        this.f5700a = i;
        notifyDataSetChanged();
    }
}
