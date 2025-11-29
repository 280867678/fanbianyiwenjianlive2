package com.slzhibo.library.p115ui.adapter;

import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.MLReportAdapter */
/* loaded from: classes6.dex */
public class MLReportAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    private int selectedPosition = -1;

    public MLReportAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_title, menuEntity.menuTitle).getView(C6134R.C6139id.tv_title).setSelected(this.selectedPosition == baseViewHolder.getAdapterPosition());
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }
}
