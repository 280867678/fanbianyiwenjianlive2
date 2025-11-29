package com.cxw.hv_hhlz.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$layout;
import com.cxw.hv_hhlz.bean.ComicChapterEntity;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOOo0000;

/* loaded from: classes4.dex */
public final class ComicChapterAdapter extends BaseQuickAdapter<ComicChapterEntity.Chapter, BaseViewHolder> implements oOOo0000 {
    public ComicChapterAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ComicChapterAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.hhlz_item_comic_chapter_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ComicChapterEntity.Chapter chapter) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(chapter, "item");
        baseViewHolder.setText(R$id.title, chapter.getChapter_title());
        RequestManager with = Glide.with(OooOOo());
        with.load("HhLz" + chapter.getSmall_cover()).override(C1448h.OooO00o(OooOOo(), 300), C1448h.OooO00o(OooOOo(), 160)).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public ComicChapterAdapter(int i) {
        super(i, null, 2, null);
    }
}
