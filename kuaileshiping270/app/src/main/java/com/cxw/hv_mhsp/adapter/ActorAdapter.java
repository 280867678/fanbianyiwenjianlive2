package com.cxw.hv_mhsp.adapter;

import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$layout;
import com.cxw.hv_mhsp.bean.ColumnBean;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes7.dex */
public final class ActorAdapter extends BaseQuickAdapter<ColumnBean.Actor, BaseViewHolder> {
    public final AbstractC1615ls OooOoOO;

    /* loaded from: classes7.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<VideoAdapter> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideoAdapter invoke() {
            return new VideoAdapter(0, 1, null);
        }
    }

    public ActorAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActorAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mhsp_item_actor_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ColumnBean.Actor actor) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(actor, "item");
        baseViewHolder.setText(R$id.actor_name, actor.getActor_name()).setText(R$id.actor_intro, actor.getActor_intro());
        RequestManager with = Glide.with(OooOOo());
        with.load("MhSp" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MhSpImageUrl", null, 2, null) + actor.getActor_head()).into((ImageView) baseViewHolder.getView(R$id.f691ci));
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f694rv);
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(OooOOo(), 0, false), Ooooooo(), false, 4, null);
        recyclerView.setHasFixedSize(true);
        recyclerView.setRecycledViewPool(new RecyclerView.RecycledViewPool());
        Ooooooo().OoooOoo(actor.getFvod());
    }

    public final VideoAdapter Ooooooo() {
        return (VideoAdapter) this.OooOoOO.getValue();
    }

    public ActorAdapter(int i) {
        super(i, null, 2, null);
        this.OooOoOO = C1687ns.OooO0O0(OooO00o.OooO0Oo);
    }
}
