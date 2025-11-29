package com.cxw.hv_m91.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2062y4;

/* loaded from: classes4.dex */
public final class FlexBoxAdapter extends BaseQuickAdapter<C2062y4.OooO0O0, BaseViewHolder> {
    public FlexBoxAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ FlexBoxAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.m91_item_flex_bos_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, C2062y4.OooO0O0 oooO0O0) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(oooO0O0, "item");
        baseViewHolder.setText(R$id.name, oooO0O0.OooO0O0());
    }

    public FlexBoxAdapter(int i) {
        super(i, null, 2, null);
    }
}
