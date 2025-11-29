package com.cxw.hv_xj.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.R$layout;
import com.cxw.hv_xj.bean.Vod;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class Grid2ColumnAdapter extends BaseQuickAdapter<Vod, BaseViewHolder> {
    public Grid2ColumnAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ Grid2ColumnAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.xj_item_base_section_content_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, Vod vod) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(vod, "item");
        Glide.with(OooOOo()).load(vod.getCoverpic()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.title, vod.getTitle());
    }

    public Grid2ColumnAdapter(int i) {
        super(i, null, 2, null);
    }
}
