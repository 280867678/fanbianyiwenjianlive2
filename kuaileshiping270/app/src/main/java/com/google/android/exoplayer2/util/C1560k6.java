package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.adapter.HotRankNavMenuAdapter;
import com.cxw.hv_zlt.bean.HotRankEntity;
import com.cxw.hv_zlt.bean.NavMenu;
import com.cxw.hv_zlt.p027ui.activity.HotRankNavMenuClassifyActivity;

/* renamed from: com.google.android.exoplayer2.util.k6 */
/* loaded from: classes6.dex */
public final class C1560k6 extends ooooO000<NavMenu> {
    public final AbstractC1615ls OooO0o0 = C1687ns.OooO0O0(OooO0O0.OooO0Oo);

    /* renamed from: com.google.android.exoplayer2.util.k6$OooO00o */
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
                HotRankEntity.Rank rank = (HotRankEntity.Rank) item;
                this.OooO00o.getContext().startActivity(new Intent(this.OooO00o.getContext(), HotRankNavMenuClassifyActivity.class).putExtra("Sign", rank.getTypeSign()).putExtra("Title", rank.getName()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.HotRankEntity.Rank");
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.k6$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<HotRankNavMenuAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HotRankNavMenuAdapter invoke() {
            return new HotRankNavMenuAdapter(0, 1, null);
        }
    }

    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, NavMenu navMenu) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(navMenu, "data");
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f1070rv);
        recyclerView.setHasFixedSize(true);
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
        }
        if (recyclerView.getAdapter() == null) {
            recyclerView.setAdapter(OooOo0O());
        }
        OooOo0O().OoooOoo(navMenu.getRankList());
        OooOo0O().OooooOo(new OooO00o(recyclerView));
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.zlt_hot_rank_item_binder_nav_menu_item_layout;
    }

    public final HotRankNavMenuAdapter OooOo0O() {
        return (HotRankNavMenuAdapter) this.OooO0o0.getValue();
    }
}
