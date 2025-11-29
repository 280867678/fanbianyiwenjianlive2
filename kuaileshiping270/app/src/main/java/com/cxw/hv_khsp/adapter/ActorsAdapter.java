package com.cxw.hv_khsp.adapter;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.R$layout;
import com.cxw.hv_khsp.bean.ActorEntity;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class ActorsAdapter extends BaseQuickAdapter<ActorEntity.ActorEntityItem, BaseViewHolder> {
    public ActorsAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActorsAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.khsp_item_actors_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ActorEntity.ActorEntityItem actorEntityItem) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(actorEntityItem, "item");
        baseViewHolder.setText(R$id.name, actorEntityItem.getActorName());
        Glide.with(OooOOo()).load(C1766py.OooOOOO(actorEntityItem.getActorUrl(), C1519j1.OooO00o.OooO00o(actorEntityItem.getActorUrl()), C1450h1.OooO0Oo(C1450h1.OooO0O0, "KhSpImgUrl", null, 2, null), false, 4, null)).into((ImageView) baseViewHolder.getView(R$id.civ));
    }

    public ActorsAdapter(int i) {
        super(i, null, 2, null);
    }
}
