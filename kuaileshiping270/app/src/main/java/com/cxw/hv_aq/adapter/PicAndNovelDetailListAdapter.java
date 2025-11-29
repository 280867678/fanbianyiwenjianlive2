package com.cxw.hv_aq.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_aq.R$id;
import com.cxw.hv_aq.R$layout;
import com.cxw.hv_aq.bean.PicAndNovelDetailListEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class PicAndNovelDetailListAdapter extends BaseQuickAdapter<PicAndNovelDetailListEntity.C0983T, BaseViewHolder> {
    public PicAndNovelDetailListAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ PicAndNovelDetailListAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.aq_item_pic_and_novel_detail_list_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, PicAndNovelDetailListEntity.C0983T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        baseViewHolder.setText(R$id.name, t.getTitle());
    }

    public PicAndNovelDetailListAdapter(int i) {
        super(i, null, 2, null);
    }
}
