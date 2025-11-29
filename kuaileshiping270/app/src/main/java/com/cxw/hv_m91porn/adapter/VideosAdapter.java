package com.cxw.hv_m91porn.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_m91porn.R$id;
import com.cxw.hv_m91porn.R$layout;
import com.cxw.hv_m91porn.bean.M91PornEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes7.dex */
public final class VideosAdapter extends BaseQuickAdapter<M91PornEntity, BaseViewHolder> {
    public VideosAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ VideosAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.m91porn_item_videos_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, M91PornEntity m91PornEntity) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(m91PornEntity, "item");
        baseViewHolder.setText(R$id.title, m91PornEntity.getTitle()).setText(R$id.time, m91PornEntity.getDuration());
        Glide.with(OooOOo()).load(m91PornEntity.getImgUrl()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public VideosAdapter(int i) {
        super(i, null, 2, null);
    }
}
