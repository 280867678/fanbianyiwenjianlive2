package com.cxw.hv_m91.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1989w4;

/* loaded from: classes4.dex */
public final class LabelAdapter extends BaseQuickAdapter<C1989w4.OooO00o.C3038OooO00o, BaseViewHolder> {
    public LabelAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ LabelAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.m91_item_label_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, C1989w4.OooO00o.C3038OooO00o oooO00o) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(oooO00o, "item");
        baseViewHolder.setText(R$id.tag, oooO00o.OooO0O0());
    }

    public LabelAdapter(int i) {
        super(i, null, 2, null);
    }
}
