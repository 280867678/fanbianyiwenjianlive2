package com.cxw.hv_zlt.adapter;

import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.HotRankEntity;
import com.cxw.hv_zlt.bean.VodList;
import com.cxw.hv_zlt.p027ui.activity.PlayShortVideoActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.ooooO000;

/* loaded from: classes6.dex */
public final class HotRankBaseRvItemBinder extends ooooO000<VodList> {

    /* loaded from: classes6.dex */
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
                this.OooO00o.getContext().startActivity(new Intent(this.OooO00o.getContext(), PlayShortVideoActivity.class).putExtra("VideoId", ((HotRankEntity.VodList) item).getVideo_uuid()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.HotRankEntity.VodList");
        }
    }

    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, VodList vodList) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(vodList, "data");
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f1070rv);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_zlt.adapter.HotRankBaseRvItemBinder$convert$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                    C1907tw.OooO0o0(rect, "outRect");
                    C1907tw.OooO0o0(view, "view");
                    C1907tw.OooO0o0(recyclerView2, "parent");
                    C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                    if (recyclerView2.getChildAdapterPosition(view) != 0) {
                        rect.left = C1257bp.OooO0O0(4);
                    }
                }
            });
        }
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        }
        HotRankBaseRvAdapter hotRankBaseRvAdapter = new HotRankBaseRvAdapter(0, 1, null);
        recyclerView.setAdapter(hotRankBaseRvAdapter);
        hotRankBaseRvAdapter.OoooOoo(vodList.getVod());
        hotRankBaseRvAdapter.OooooOo(new OooO00o(recyclerView));
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.zlt_hot_rank_item_binder_base_rv_layout;
    }
}
