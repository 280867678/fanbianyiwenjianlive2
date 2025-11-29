package com.cxw.hv_sgp.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_sgp.R$id;
import com.cxw.hv_sgp.R$layout;
import com.cxw.hv_sgp.bean.C1027T;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class LabelItemAdapter extends BaseQuickAdapter<C1027T.Tag, BaseViewHolder> {
    public LabelItemAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ LabelItemAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.sgp_label_item_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, C1027T.Tag tag) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(tag, "item");
        baseViewHolder.setText(R$id.label, tag.getTag_title());
    }

    public LabelItemAdapter(int i) {
        super(i, null, 2, null);
    }
}
