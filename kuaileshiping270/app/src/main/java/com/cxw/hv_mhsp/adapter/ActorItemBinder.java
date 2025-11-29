package com.cxw.hv_mhsp.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$layout;
import com.cxw.hv_mhsp.bean.ColumnBean;
import com.cxw.hv_mhsp.p017ui.activity.ColumnActorVodActivity;
import com.cxw.hv_mhsp.p017ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.animationInterpolatorC1650mr;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.ooooO000;

/* loaded from: classes7.dex */
public final class ActorItemBinder extends ooooO000<ColumnBean.Actor> {

    /* loaded from: classes7.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ ColumnBean.Actor OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(ColumnBean.Actor actor) {
            super(1);
            this.OooO0o0 = actor;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ActorItemBinder.this.OooO0oo().startActivity(new Intent(ActorItemBinder.this.OooO0oo(), ColumnActorVodActivity.class).putExtra("actorName", this.OooO0o0.getActor_name()).putExtra("actorBwh", this.OooO0o0.getActor_bwh()).putExtra("actorId", this.OooO0o0.getActor_id()).putExtra("actorHead", this.OooO0o0.getActor_head()).putExtra("actorIntro", this.OooO0o0.getActor_intro()));
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* loaded from: classes7.dex */
    public static final class OooO0O0 implements oOO {
        public final /* synthetic */ BaseViewHolder OooO00o;
        public final /* synthetic */ ColumnBean.Actor OooO0O0;

        public OooO0O0(BaseViewHolder baseViewHolder, ColumnBean.Actor actor) {
            this.OooO00o = baseViewHolder;
            this.OooO0O0 = actor;
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "<anonymous parameter 0>");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            View view2 = this.OooO00o.itemView;
            C1907tw.OooO0Oo(view2, "holder.itemView");
            Context context = view2.getContext();
            View view3 = this.OooO00o.itemView;
            C1907tw.OooO0Oo(view3, "holder.itemView");
            context.startActivity(new Intent(view3.getContext(), PlayVideoActivity.class).putExtra("vodId", this.OooO0O0.getFvod().get(i).getVod_id()));
        }
    }

    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, ColumnBean.Actor actor) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(actor, "data");
        baseViewHolder.setText(R$id.actor_name, actor.getActor_name()).setText(R$id.actor_intro, actor.getActor_intro());
        RequestManager with = Glide.with(OooO0oo());
        with.load("MhSp" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MhSpImageUrl", null, 2, null) + actor.getActor_head()).into((ImageView) baseViewHolder.getView(R$id.f691ci));
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f694rv);
        recyclerView.setHasFixedSize(true);
        recyclerView.setRecycledViewPool(OooO0Oo().Oooo0().getRecycledViewPool());
        C1768q.OooO0O0(baseViewHolder.getView(R$id.actor_layout), 0L, new OooO00o(actor), 1, null);
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(OooO0oo(), 0, false));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mhsp.adapter.ActorItemBinder$convert$2
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                    C1907tw.OooO0o0(rect, "outRect");
                    C1907tw.OooO0o0(view, "view");
                    C1907tw.OooO0o0(recyclerView2, "parent");
                    C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                    if (recyclerView2.getChildAdapterPosition(view) != 0) {
                        rect.left = animationInterpolatorC1650mr.OooO0OO(8.0f);
                    }
                }
            });
        }
        if (recyclerView.getAdapter() == null) {
            VideoAdapter videoAdapter = new VideoAdapter(0, 1, null);
            recyclerView.setAdapter(videoAdapter);
            videoAdapter.OoooOoo(actor.getFvod());
            videoAdapter.OooooOo(new OooO0O0(baseViewHolder, actor));
        }
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.mhsp_item_actor_layout;
    }
}
