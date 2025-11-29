package com.cxw.hv_xz.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_xz.R$id;
import com.cxw.hv_xz.R$layout;
import com.cxw.hv_xz.bean.ActorsEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class ActorsAdapter extends BaseQuickAdapter<ActorsEntity.Actor, BaseViewHolder> {
    public ActorsAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActorsAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.xz_item_actors_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ActorsEntity.Actor actor) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(actor, "item");
        RequestManager with = Glide.with(OooOOo());
        with.load("https://api.butavdo.com/" + actor.getAvatarPath()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.name, actor.getName());
    }

    public ActorsAdapter(int i) {
        super(i, null, 2, null);
    }
}
