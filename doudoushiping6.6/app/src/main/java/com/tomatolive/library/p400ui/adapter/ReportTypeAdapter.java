package com.tomatolive.library.p400ui.adapter;

import android.support.annotation.AbstractC0203aa;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.ReportTypeEntity;

/* renamed from: com.tomatolive.library.ui.adapter.ReportTypeAdapter */
/* loaded from: classes5.dex */
public class ReportTypeAdapter extends BaseQuickAdapter<ReportTypeEntity, BaseViewHolder> {
    private int selectedPosition = -1;

    public ReportTypeAdapter(@AbstractC0203aa int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, ReportTypeEntity reportTypeEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_type, reportTypeEntity.desc).getView(C14375R.C14378id.tv_type).setSelected(this.selectedPosition == baseViewHolder.getAdapterPosition());
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }
}
