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
public final class HotActressVideosAdapter extends BaseQuickAdapter<C1844s4.OooO0O0.C3033OooO0O0, BaseViewHolder> {
    public HotActressVideosAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HotActressVideosAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.m91_item_hot_actress_videos_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, C1844s4.OooO0O0.C3033OooO0O0 oooO0O0) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(oooO0O0, "item");
        baseViewHolder.setText(R$id.title, oooO0O0.OooO00o());
        RequestManager with = Glide.with(OooOOo());
        with.load("M91" + oooO0O0.OooO0O0()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public HotActressVideosAdapter(int i) {
        super(i, null, 2, null);
    }
}
