package com.cxw.hv_xj.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_xj.R$id;
import com.cxw.hv_xj.R$layout;
import com.cxw.hv_xj.bean.ChannelEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class ActressAdapter extends BaseQuickAdapter<ChannelEntity.Actorrow, BaseViewHolder> {
    public ActressAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActressAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.xj_item_actress_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ChannelEntity.Actorrow actorrow) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(actorrow, "item");
        Glide.with(OooOOo()).load(actorrow.getAvatar()).into((ImageView) baseViewHolder.getView(R$id.actress_header_Img));
        baseViewHolder.setText(R$id.name, actorrow.getSpname());
    }

    public ActressAdapter(int i) {
        super(i, null, 2, null);
    }
}
