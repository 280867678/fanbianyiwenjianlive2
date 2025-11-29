package com.limit.cache.p348ui.page.chat.emoji;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.p490wr.p491xf0493707.R;
import java.util.List;

/* renamed from: com.limit.cache.ui.page.chat.emoji.EmojiAdapter */
/* loaded from: classes.dex */
public class EmojiAdapter extends BaseQuickAdapter<C5981a, BaseViewHolder> {
    public EmojiAdapter(List<C5981a> list, int i, int i2) {
        super(R.layout.item_emoji, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, C5981a c5981a) {
        if (c5981a.m6806b() == 0) {
            baseViewHolder.setBackgroundRes(R.id.et_emoji, R.mipmap.rc_icon_emoji_delete);
        } else {
            baseViewHolder.setText(R.id.et_emoji, c5981a.m6805c());
        }
    }
}
