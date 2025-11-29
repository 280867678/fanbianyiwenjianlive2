package com.cxw.hv_m91.adapter;

import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_m91.R$layout;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1844s4;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class HotActressAdapter extends BaseQuickAdapter<C1844s4.OooO0O0, BaseViewHolder> {
    public HotActressAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HotActressAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.m91_item_hot_actress_layout : i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void OooOO0O(BaseViewHolder baseViewHolder, C1844s4.OooO0O0 oooO0O0) {
        OoooooO(baseViewHolder, oooO0O0);
        throw null;
    }

    public void OoooooO(BaseViewHolder baseViewHolder, C1844s4.OooO0O0 oooO0O0) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(oooO0O0, "item");
        Glide.with(OooOOo());
        new StringBuilder().append("M91");
        oooO0O0.OooO00o().OooO00o();
        throw null;
    }

    public HotActressAdapter(int i) {
        super(i, null, 2, null);
    }
}
