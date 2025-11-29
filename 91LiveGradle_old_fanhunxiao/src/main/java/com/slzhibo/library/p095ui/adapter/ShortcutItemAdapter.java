package com.slzhibo.library.p095ui.adapter;

import com.slzhibo.library.R$id;
import com.slzhibo.library.model.p094db.ShortcutItemEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.ShortcutItemAdapter */
public class ShortcutItemAdapter extends BaseQuickAdapter<ShortcutItemEntity, BaseViewHolder> {
    public ShortcutItemAdapter(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, ShortcutItemEntity shortcutItemEntity) {
        baseViewHolder.setText(R$id.tv_shortcut_content, shortcutItemEntity == null ? "" : shortcutItemEntity.content);
    }

    public void addMsg(ShortcutItemEntity shortcutItemEntity) {
        this.mData.add(0, shortcutItemEntity);
        notifyItemInserted(0);
    }
}
