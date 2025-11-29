package com.google.android.exoplayer2.util;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$layout;
import com.cxw.hv_mhsp.adapter.SpecialAdapter;
import com.cxw.hv_mhsp.bean.SpecialBinderBean;
import com.cxw.hv_mhsp.p017ui.activity.TopicDetailActivity;

/* renamed from: com.google.android.exoplayer2.util.l5 */
/* loaded from: classes5.dex */
public final class C1594l5 extends ooooO000<SpecialBinderBean> {
    public final AbstractC1615ls OooO0o0 = C1687ns.OooO0O0(OooO0O0.OooO0Oo);

    /* renamed from: com.google.android.exoplayer2.util.l5$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements oOO {
        public final /* synthetic */ SpecialBinderBean OooO0O0;

        public OooO00o(SpecialBinderBean specialBinderBean) {
            this.OooO0O0 = specialBinderBean;
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "<anonymous parameter 0>");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            C1594l5.this.OooO0oo().startActivity(new Intent(C1594l5.this.OooO0oo(), TopicDetailActivity.class).putExtra("id", this.OooO0O0.getSpecial().get(i).getSpecial_cid()).putExtra("title", this.OooO0O0.getSpecial().get(i).getSpecial_name()));
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.l5$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<SpecialAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final SpecialAdapter invoke() {
            return new SpecialAdapter(0, 1, null);
        }
    }

    /* renamed from: OooOo0 */
    public void OooO0O0(BaseViewHolder baseViewHolder, SpecialBinderBean specialBinderBean) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(specialBinderBean, "data");
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f694rv);
        recyclerView.setHasFixedSize(true);
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(OooO0oo(), 0, false));
        }
        if (recyclerView.getAdapter() == null) {
            recyclerView.setAdapter(OooOo0O());
        }
        OooOo0O().OoooOoo(specialBinderBean.getSpecial());
        OooOo0O().OooooOo(new OooO00o(specialBinderBean));
    }

    @Override // com.google.android.exoplayer2.util.ooooO000
    public int OooOo00() {
        return R$layout.mhsp_item_binder_base_rv;
    }

    public final SpecialAdapter OooOo0O() {
        return (SpecialAdapter) this.OooO0o0.getValue();
    }
}
