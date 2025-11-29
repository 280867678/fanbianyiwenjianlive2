package com.cxw.hv_mmmh.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.cxw.hv_mmmh.bean.Novel;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class NovelPageAdapter extends BaseQuickAdapter<Novel, BaseViewHolder> {
    public NovelPageAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ NovelPageAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mmmh_item_novel_section_content_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, Novel novel) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(novel, "item");
        baseViewHolder.setText(R$id.title, novel.getTitle()).setText(R$id.desc, novel.getDesc());
    }

    public NovelPageAdapter(int i) {
        super(i, null, 2, null);
    }
}
