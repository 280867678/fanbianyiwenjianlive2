package com.cxw.hv_lusir.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_lusir.R$id;
import com.cxw.hv_lusir.R$layout;
import com.cxw.hv_lusir.bean.AvSortEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class AvSortAdapter extends BaseQuickAdapter<AvSortEntity.C1009T, BaseViewHolder> {
    public AvSortAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ AvSortAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.lusir_item_av_sort_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, AvSortEntity.C1009T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        baseViewHolder.setText(R$id.name, t.getName());
        RequestManager with = Glide.with(OooOOo());
        with.load("LuSir" + t.getIco()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public AvSortAdapter(int i) {
        super(i, null, 2, null);
    }
}
