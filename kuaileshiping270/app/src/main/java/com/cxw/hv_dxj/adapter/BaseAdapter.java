package com.cxw.hv_dxj.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_dxj.R$id;
import com.cxw.hv_dxj.R$layout;
import com.cxw.hv_dxj.bean.VideosEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class BaseAdapter extends BaseQuickAdapter<VideosEntity.VideosItem, BaseViewHolder> {
    public BaseAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ BaseAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.dxj_item_base_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, VideosEntity.VideosItem videosItem) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(videosItem, "item");
        Glide.with(OooOOo()).load(videosItem.getCoverimg()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.title, videosItem.getTitle());
    }

    public BaseAdapter(int i) {
        super(i, null, 2, null);
    }
}
