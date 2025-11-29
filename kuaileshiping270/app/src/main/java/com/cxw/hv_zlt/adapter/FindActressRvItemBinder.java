package com.cxw.hv_zlt.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.FindEntity;
import com.cxw.hv_zlt.bean.OriGod;
import com.cxw.hv_zlt.p027ui.activity.ActressDetailActivity;
import com.cxw.hv_zlt.p027ui.activity.ActressVideosActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.ooooO000;

/* loaded from: classes6.dex */
public final class FindActressRvItemBinder extends ooooO000<OriGod> {
    public final AbstractC1615ls OooO0o0 = C1687ns.OooO0O0(OooO0O0.OooO0Oo);

    /* loaded from: classes6.dex */
    public static final class OooO00o implements oOO {
        public final /* synthetic */ BaseViewHolder OooO00o;

        public OooO00o(FindActressRvItemBinder findActressRvItemBinder, OriGod oriGod, BaseViewHolder baseViewHolder) {
            this.OooO00o = baseViewHolder;
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                FindEntity.OriGod oriGod = (FindEntity.OriGod) item;
                View view2 = this.OooO00o.itemView;
                C1907tw.OooO0Oo(view2, "holder.itemView");
                Context context = view2.getContext();
                context.startActivity(new Intent(context, ActressDetailActivity.class).putExtra("AuthorId", oriGod.getAuthor_uuid()).putExtra("AuthorName", oriGod.getAuthor_name()).putExtra("AuthorImg", oriGod.getAuthor_img()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.FindEntity.OriGod");
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<FindActressAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final FindActressAdapter invoke() {
            return new FindActressAdapter(0, 1, null);
        }
    }

    public FindActressRvItemBinder() {
        OooO00o(R$id.more);
    }

    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, OriGod oriGod) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(oriGod, "data");
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f1070rv);
        recyclerView.setHasFixedSize(true);
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        }
        if (recyclerView.getAdapter() == null) {
            recyclerView.setAdapter(OooOo0O());
        }
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_zlt.adapter.FindActressRvItemBinder$convert$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) != 0) {
                    rect.left = C1257bp.OooO0O0(8);
                }
            }
        });
        OooOo0O().OoooOoo(oriGod.getOriGod());
        OooOo0O().OooooOo(new OooO00o(this, oriGod, baseViewHolder));
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.zlt_find_item_binder_actress_rv_layout;
    }

    public final FindActressAdapter OooOo0O() {
        return (FindActressAdapter) this.OooO0o0.getValue();
    }

    /* renamed from: OooOo0o */
    public void OooOO0(BaseViewHolder baseViewHolder, View view, OriGod oriGod, int i) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(view, "view");
        C1907tw.OooO0o0(oriGod, "data");
        super.OooOO0(baseViewHolder, view, oriGod, i);
        View view2 = baseViewHolder.itemView;
        C1907tw.OooO0Oo(view2, "holder.itemView");
        Context context = view2.getContext();
        context.startActivity(new Intent(context, ActressVideosActivity.class));
    }
}
