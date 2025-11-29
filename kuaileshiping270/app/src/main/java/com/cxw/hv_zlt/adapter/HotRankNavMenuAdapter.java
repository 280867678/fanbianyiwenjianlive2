package com.cxw.hv_zlt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.HotRankEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class HotRankNavMenuAdapter extends BaseQuickAdapter<HotRankEntity.Rank, BaseViewHolder> {
    public HotRankNavMenuAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HotRankNavMenuAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zlt_item_hot_rank_nav_menu_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, HotRankEntity.Rank rank) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(rank, "item");
        Glide.with(OooOOo()).load(rank.getThumb()).into((ImageView) baseViewHolder.getView(R$id.menu_icon));
        baseViewHolder.setText(R$id.menu_name, rank.getName());
    }

    public HotRankNavMenuAdapter(int i) {
        super(i, null, 2, null);
    }
}
