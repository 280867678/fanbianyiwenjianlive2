package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$layout;
import com.cxw.hv_mhsp.adapter.HotColumnAdapter;
import com.cxw.hv_mhsp.bean.HotColumnBinderBean;
import com.cxw.hv_mhsp.p017ui.activity.TopicDetailActivity;

/* renamed from: com.google.android.exoplayer2.util.k5 */
/* loaded from: classes5.dex */
public final class C1559k5 extends ooooO000<HotColumnBinderBean> {
    public final AbstractC1615ls OooO0o0 = C1687ns.OooO0O0(OooO0O0.OooO0Oo);

    /* renamed from: com.google.android.exoplayer2.util.k5$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements oOO {
        public final /* synthetic */ BaseViewHolder OooO00o;
        public final /* synthetic */ HotColumnBinderBean OooO0O0;

        public OooO00o(BaseViewHolder baseViewHolder, HotColumnBinderBean hotColumnBinderBean) {
            this.OooO00o = baseViewHolder;
            this.OooO0O0 = hotColumnBinderBean;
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
            context.startActivity(new Intent(view3.getContext(), TopicDetailActivity.class).putExtra("id", this.OooO0O0.getHotColumn().get(i).getSpecial_cid()).putExtra("title", this.OooO0O0.getHotColumn().get(i).getSpecial_name()));
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.k5$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<HotColumnAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HotColumnAdapter invoke() {
            return new HotColumnAdapter(0, 1, null);
        }
    }

    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, HotColumnBinderBean hotColumnBinderBean) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(hotColumnBinderBean, "data");
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f694rv);
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(OooO0oo(), 4), OooOo0O(), false, 4, null);
        recyclerView.setHasFixedSize(true);
        OooOo0O().OoooOoo(hotColumnBinderBean.getHotColumn());
        OooOo0O().OooooOo(new OooO00o(baseViewHolder, hotColumnBinderBean));
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.mhsp_item_binder_base_rv;
    }

    public final HotColumnAdapter OooOo0O() {
        return (HotColumnAdapter) this.OooO0o0.getValue();
    }
}
