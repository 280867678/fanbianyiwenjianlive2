package com.cxw.hv_hjt.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_hjt.R$id;
import com.cxw.hv_hjt.R$layout;
import com.cxw.hv_hjt.bean.ActorDetailEntity;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class ActorPicAdapter extends BaseQuickAdapter<ActorDetailEntity.BgImg, BaseViewHolder> {
    public ActorPicAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActorPicAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.hjt_item_actor_pic_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ActorDetailEntity.BgImg bgImg) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(bgImg, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("Hjt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "HjtImgUrl", null, 2, null) + bgImg.getUrl()).into((ImageView) baseViewHolder.getView(R$id.thumb));
    }

    public ActorPicAdapter(int i) {
        super(i, null, 2, null);
    }
}
