package com.slzhibo.library.p115ui.adapter;

import androidx.annotation.LayoutRes;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.VodReportTypeAdapter */
/* loaded from: classes6.dex */
public class VodReportTypeAdapter extends BaseQuickAdapter<ReportTypeEntity, BaseViewHolder> {
    private int selectedPosition = -1;

    public VodReportTypeAdapter(@LayoutRes int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, ReportTypeEntity reportTypeEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_type, reportTypeEntity.desc).getView(C6134R.C6139id.iv_selected).setSelected(this.selectedPosition == baseViewHolder.getAdapterPosition());
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }
}
