package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;
import com.cxw.hv_fulao2.adapter.RecPreemptLookAdapter;
import com.cxw.hv_fulao2.bean.Item3;
import com.cxw.hv_fulao2.bean.Video;
import com.cxw.hv_fulao2.p010ui.activity.PlayVideoActivity;

/* renamed from: com.google.android.exoplayer2.util.r3 */
/* loaded from: classes4.dex */
public final class C1807r3 extends ooooO000<Item3> {

    /* renamed from: com.google.android.exoplayer2.util.r3$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o implements oOO {
        public final /* synthetic */ RecyclerView OooO00o;

        public OooO00o(RecyclerView recyclerView) {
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

    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, Item3 item3) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(item3, "data");
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f298rv);
        recyclerView.setHasFixedSize(true);
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        }
        if (recyclerView.getAdapter() == null) {
            RecPreemptLookAdapter recPreemptLookAdapter = new RecPreemptLookAdapter(0, 1, null);
            recyclerView.setAdapter(recPreemptLookAdapter);
            recPreemptLookAdapter.OoooOoo(item3.getVideos());
            recPreemptLookAdapter.OooooOo(new OooO00o(recyclerView));
        }
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.fl2_binder_rec_preempt_look_layout;
    }
}
