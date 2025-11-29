package com.cxw.hv_zlt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.Vod;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class BaseVideosAdapter extends BaseQuickAdapter<Vod, BaseViewHolder> {
    public BaseVideosAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ BaseVideosAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zlt_item_base_videos_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, Vod vod) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(vod, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("Zlt" + vod.getImg().get(0).getImg()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.title, vod.getTitle());
    }

    public BaseVideosAdapter(int i) {
        super(i, null, 2, null);
    }
}
