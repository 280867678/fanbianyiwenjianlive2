package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;
import com.cxw.hv_fulao2.adapter.RecPreemptLookAdapter;
import com.cxw.hv_fulao2.bean.Item6;
import com.cxw.hv_fulao2.bean.Video;
import com.cxw.hv_fulao2.p010ui.activity.PlayVideoActivity;

/* renamed from: com.google.android.exoplayer2.util.t3 */
/* loaded from: classes4.dex */
public final class C1880t3 extends ooooO000<Item6> {
    public int OooO0o0;

    /* renamed from: com.google.android.exoplayer2.util.t3$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ RecPreemptLookAdapter OooO0Oo;
        public final /* synthetic */ Item6 OooO0o;
        public final /* synthetic */ C1880t3 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(RecPreemptLookAdapter recPreemptLookAdapter, C1880t3 t3Var, Item6 item6, BaseViewHolder baseViewHolder) {
            super(1);
            this.OooO0Oo = recPreemptLookAdapter;
            this.OooO0o0 = t3Var;
            this.OooO0o = item6;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0o0.OooO0o0++;
            if (this.OooO0o0.OooO0o0 == 3) {
                this.OooO0o0.OooO0o0 = 0;
            }
            this.OooO0Oo.OoooOoo(this.OooO0o.getVideos().get(this.OooO0o0.OooO0o0));
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.t3$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements oOO {
        public final /* synthetic */ RecyclerView OooO00o;

        public OooO0O0(RecyclerView recyclerView) {
            this.OooO00o = recyclerView;
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                Video video = (Video) item;
                this.OooO00o.getContext().startActivity(new Intent(this.OooO00o.getContext(), PlayVideoActivity.class).putExtra("VideoId", video.getVideo_id()).putExtra("Title", video.getName()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_fulao2.bean.Video");
        }
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.fl2_binder_rec_preempt_look_layout;
    }

    /* renamed from: OooOo0o */
    public void OooO0O0(BaseViewHolder baseViewHolder, Item6 item6) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(item6, "data");
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f298rv);
        recyclerView.setHasFixedSize(true);
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        }
        if (recyclerView.getAdapter() == null) {
            RecPreemptLookAdapter recPreemptLookAdapter = new RecPreemptLookAdapter(0, 1, null);
            recyclerView.setAdapter(recPreemptLookAdapter);
            recPreemptLookAdapter.OoooOoo(item6.getVideos().get(this.OooO0o0));
            TextView textView = (TextView) baseViewHolder.getView(R$id.change);
            C1768q.OooO0oo(textView);
            C1768q.OooO00o(textView, 0L, new OooO00o(recPreemptLookAdapter, this, item6, baseViewHolder));
            recPreemptLookAdapter.OooooOo(new OooO0O0(recyclerView));
        }
    }
}
