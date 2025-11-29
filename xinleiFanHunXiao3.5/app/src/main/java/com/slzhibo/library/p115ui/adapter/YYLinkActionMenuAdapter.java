package com.slzhibo.library.p115ui.adapter;

import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.YYLinkActionMenuAdapter */
/* loaded from: classes6.dex */
public class YYLinkActionMenuAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public YYLinkActionMenuAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_item_title, menuEntity.menuTitle);
    }
}
