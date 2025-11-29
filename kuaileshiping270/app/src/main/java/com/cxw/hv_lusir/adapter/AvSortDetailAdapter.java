package com.cxw.hv_lusir.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_lusir.R$id;
import com.cxw.hv_lusir.R$layout;
import com.cxw.hv_lusir.bean.BaseEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class AvSortDetailAdapter extends BaseQuickAdapter<BaseEntity.C1010T, BaseViewHolder> {
    public AvSortDetailAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ AvSortDetailAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.lusir_item_av_sort_detail_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, BaseEntity.C1010T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        baseViewHolder.setText(R$id.name, t.getTitle());
        RequestManager with = Glide.with(OooOOo());
        with.load("LuSir" + t.getCover_full()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public AvSortDetailAdapter(int i) {
        super(i, null, 2, null);
    }
}
