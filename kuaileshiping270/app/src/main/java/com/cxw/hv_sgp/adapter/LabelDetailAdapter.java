package com.cxw.hv_sgp.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_sgp.R$id;
import com.cxw.hv_sgp.R$layout;
import com.cxw.hv_sgp.bean.LabelDetailEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class LabelDetailAdapter extends BaseQuickAdapter<LabelDetailEntity.C1026T, BaseViewHolder> {
    public LabelDetailAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ LabelDetailAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.sgp_item_label_detail_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, LabelDetailEntity.C1026T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        baseViewHolder.setText(R$id.title, t.getTitle());
        Glide.with(OooOOo()).load(t.getImg_url()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public LabelDetailAdapter(int i) {
        super(i, null, 2, null);
    }
}
