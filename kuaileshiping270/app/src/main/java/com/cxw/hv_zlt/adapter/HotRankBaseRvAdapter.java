package com.cxw.hv_zlt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.HotRankEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class HotRankBaseRvAdapter extends BaseQuickAdapter<HotRankEntity.VodList, BaseViewHolder> {
    public HotRankBaseRvAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HotRankBaseRvAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zlt_hot_rank_item_base_rv_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, HotRankEntity.VodList vodList) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(vodList, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("Zlt" + vodList.getImg().get(0).getImg()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public HotRankBaseRvAdapter(int i) {
        super(i, null, 2, null);
    }
}
