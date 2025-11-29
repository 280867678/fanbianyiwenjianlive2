package com.cxw.hv_mt.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$layout;
import com.cxw.hv_mt.bean.PageEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class TagsByClassifyAdapter extends BaseQuickAdapter<PageEntity.Data, BaseViewHolder> {
    public TagsByClassifyAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ TagsByClassifyAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mt_item_label_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, PageEntity.Data data) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(data, "item");
        baseViewHolder.setText(R$id.tag, data.getTagsTitle());
    }

    public TagsByClassifyAdapter(int i) {
        super(i, null, 2, null);
    }
}
