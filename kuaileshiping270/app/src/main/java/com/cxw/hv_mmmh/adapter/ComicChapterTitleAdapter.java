package com.cxw.hv_mmmh.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.cxw.hv_mmmh.bean.Comic;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOOo0000;

/* loaded from: classes5.dex */
public final class ComicChapterTitleAdapter extends BaseQuickAdapter<Comic, BaseViewHolder> implements oOOo0000 {
    public ComicChapterTitleAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ComicChapterTitleAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mmmh_item_comic_chapter_title_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, Comic comic) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(comic, "item");
        baseViewHolder.setText(R$id.chapter_title, comic.getName());
    }

    public ComicChapterTitleAdapter(int i) {
        super(i, null, 2, null);
    }
}
