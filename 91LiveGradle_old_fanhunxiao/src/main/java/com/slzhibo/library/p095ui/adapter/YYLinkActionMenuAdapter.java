package com.slzhibo.library.p095ui.adapter;

import com.slzhibo.library.R$id;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.YYLinkActionMenuAdapter */
public class YYLinkActionMenuAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public YYLinkActionMenuAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(R$id.tv_item_title, menuEntity.menuTitle);
    }
}
