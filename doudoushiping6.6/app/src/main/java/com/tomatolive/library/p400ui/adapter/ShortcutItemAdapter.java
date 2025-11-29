package com.tomatolive.library.p400ui.adapter;

import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0209ag;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.p399db.ShortcutItemEntity;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.adapter.ShortcutItemAdapter */
/* loaded from: classes5.dex */
public class ShortcutItemAdapter extends BaseQuickAdapter<ShortcutItemEntity, BaseViewHolder> {
    public ShortcutItemAdapter(int i) {
        super(i);
    }

    public ShortcutItemAdapter(@AbstractC0203aa int i, @AbstractC0209ag List<ShortcutItemEntity> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, ShortcutItemEntity shortcutItemEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_shortcut_content, shortcutItemEntity == null ? "" : shortcutItemEntity.content);
    }

    public void addMsg(ShortcutItemEntity shortcutItemEntity) {
        this.mData.add(0, shortcutItemEntity);
        notifyItemInserted(0);
    }
}
