package com.slzhibo.library.p115ui.adapter;

import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.YYLinkActionMenuAdapter */
/* loaded from: classes10.dex */
public class YYLinkActionMenuAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public YYLinkActionMenuAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(C6128R.C6133id.tv_item_title, menuEntity.menuTitle);
    }
}
