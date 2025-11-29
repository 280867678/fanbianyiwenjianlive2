package com.cxw.hv_hhlz.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$layout;
import com.cxw.hv_hhlz.bean.NovelChapterEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOOo0000;

/* loaded from: classes4.dex */
public final class NovelChapterAdapter extends BaseQuickAdapter<NovelChapterEntity.Chapter, BaseViewHolder> implements oOOo0000 {
    public NovelChapterAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ NovelChapterAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.hhlz_item_novel_chapter_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, NovelChapterEntity.Chapter chapter) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(chapter, "item");
        baseViewHolder.setText(R$id.title, chapter.getChapter_title());
    }

    public NovelChapterAdapter(int i) {
        super(i, null, 2, null);
    }
}
