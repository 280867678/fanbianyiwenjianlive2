package com.cxw.hv_m91.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;
import com.google.android.exoplayer2.util.C1311d5;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class VideosAdapter extends BaseQuickAdapter<C1311d5, BaseViewHolder> {
    public VideosAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ VideosAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.m91_item_section_content_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, C1311d5 d5Var) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(d5Var, "item");
        baseViewHolder.setText(R$id.title, d5Var.OooO0OO());
        RequestManager with = Glide.with(OooOOo());
        with.load("M91" + d5Var.OooO00o()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public VideosAdapter(int i) {
        super(i, null, 2, null);
    }
}
