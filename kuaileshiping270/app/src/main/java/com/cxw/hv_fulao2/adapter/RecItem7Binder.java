package com.cxw.hv_fulao2.adapter;

import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_fulao2.R$id;
import com.cxw.hv_fulao2.R$layout;
import com.cxw.hv_fulao2.bean.Item7;
import com.cxw.hv_fulao2.bean.Video;
import com.cxw.hv_fulao2.p010ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1510it;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.ooooO000;

/* loaded from: classes4.dex */
public final class RecItem7Binder extends ooooO000<Item7> {

    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ VideosAdapter OooO0Oo;
        public final /* synthetic */ Item7 OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(VideosAdapter videosAdapter, Item7 item7, BaseViewHolder baseViewHolder) {
            super(1);
            this.OooO0Oo = videosAdapter;
            this.OooO0o0 = item7;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            this.OooO0Oo.OoooOoo(C1832rt.OooOo0O(C1510it.OooO0OO(this.OooO0o0.getVideos()), 5));
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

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

    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, Item7 item7) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(item7, "data");
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f298rv);
        recyclerView.setHasFixedSize(true);
        if (recyclerView.getLayoutManager() == null) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), 2);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.cxw.hv_fulao2.adapter.RecItem7Binder$convert$1$1$1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    return i == 0 ? 2 : 1;
                }
            });
            C2122zs zsVar = C2122zs.OooO00o;
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_fulao2.adapter.RecItem7Binder$convert$1$2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                if (childAdapterPosition % 2 == 0 || childAdapterPosition == 0) {
                    rect.left = C1257bp.OooO0O0(2);
                } else {
                    rect.right = C1257bp.OooO0O0(2);
                }
            }
        });
        if (recyclerView.getAdapter() == null) {
            VideosAdapter videosAdapter = new VideosAdapter(0, 1, null);
            recyclerView.setAdapter(videosAdapter);
            videosAdapter.Ooooooo(true);
            videosAdapter.OoooOoo(C1832rt.OooOo0O(C1510it.OooO0OO(item7.getVideos()), 5));
            C1768q.OooO0O0(baseViewHolder.getView(R$id.change), 0L, new OooO00o(videosAdapter, item7, baseViewHolder), 1, null);
            videosAdapter.OooooOo(new OooO0O0(recyclerView));
        }
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.fl2_binder_rec_rv_layout;
    }
}
