package com.cxw.hv_m91.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1844s4;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class ActressAdapter extends BaseQuickAdapter<C1844s4.OooO00o, BaseViewHolder> {
    public ActressAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActressAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.m91_item_actress_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, C1844s4.OooO00o oooO00o) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(oooO00o, "item");
        baseViewHolder.setText(R$id.name, oooO00o.OooO0OO());
        RequestManager with = Glide.with(OooOOo());
        with.load("M91" + oooO00o.OooO00o()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public ActressAdapter(int i) {
        super(i, null, 2, null);
    }
}
