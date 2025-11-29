package com.cxw.hv_zlt.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aliyun.utils.DeviceInfoUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_zlt.R$id;
import com.cxw.hv_zlt.R$layout;
import com.cxw.hv_zlt.bean.FindEntity;
import com.cxw.hv_zlt.p027ui.activity.VideosInTagActivity;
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
public final class FindChoiceRvItemBinder extends ooooO000<FindEntity.Select> {
    public final AbstractC1615ls OooO0o0 = C1687ns.OooO0O0(OooO0O0.OooO0Oo);

    /* loaded from: classes6.dex */
    public static final class OooO00o implements oOO {
        public final /* synthetic */ BaseViewHolder OooO00o;

        public OooO00o(FindChoiceRvItemBinder findChoiceRvItemBinder, FindEntity.Select select, BaseViewHolder baseViewHolder) {
            this.OooO00o = baseViewHolder;
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            View view2 = this.OooO00o.itemView;
            C1907tw.OooO0Oo(view2, "holder.itemView");
            Context context = view2.getContext();
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                context.startActivity(new Intent(context, VideosInTagActivity.class).putExtra(DeviceInfoUtils.UUID_PROP, ((FindEntity.Select.C1036T) item).getSelect_uuid()).putExtra("CategoryName", "AV女优").putExtra("SelectType", 2));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zlt.bean.FindEntity.Select.T");
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<FindChoiceAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final FindChoiceAdapter invoke() {
            return new FindChoiceAdapter(0, 1, null);
        }
    }

    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, FindEntity.Select select) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(select, "data");
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f1070rv);
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_zlt.adapter.FindChoiceRvItemBinder$convert$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                if (!(childAdapterPosition == 0 || childAdapterPosition == 1)) {
                    rect.top = C1257bp.OooO0O0(8);
                }
                if (childAdapterPosition % 2 == 0) {
                    rect.right = C1257bp.OooO0O0(4);
                } else {
                    rect.left = C1257bp.OooO0O0(4);
                }
            }
        });
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 2));
        }
        if (recyclerView.getAdapter() == null) {
            recyclerView.setAdapter(OooOo0O());
        }
        OooOo0O().OoooOoo(select.getList());
        OooOo0O().OooooOo(new OooO00o(this, select, baseViewHolder));
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.zlt_find_item_binder_choice_rv_layout;
    }

    public final FindChoiceAdapter OooOo0O() {
        return (FindChoiceAdapter) this.OooO0o0.getValue();
    }
}
