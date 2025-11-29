package com.cxw.hv_mhsp.p017ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mhsp.R$layout;
import com.cxw.hv_mhsp.adapter.HomeNavSectionAdapter;
import com.cxw.hv_mhsp.bean.HomeNavT;
import com.cxw.hv_mhsp.bean.NavEntity;
import com.cxw.hv_mhsp.databinding.MhspActivityNavTypeMoreBinding;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.cxw.hv_mhsp.ui.activity.NavTypeMoreActivity */
/* loaded from: classes5.dex */
public final class NavTypeMoreActivity extends BaseActivity<MhSpViewModel, MhspActivityNavTypeMoreBinding> {
    public final ArrayList<HomeNavT> OooO0oO = new ArrayList<>();
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO0OO());

    /* renamed from: com.cxw.hv_mhsp.ui.activity.NavTypeMoreActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements oOO {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                HomeNavT homeNavT = (HomeNavT) item;
                if (!homeNavT.isHeader()) {
                    NavTypeMoreActivity navTypeMoreActivity = NavTypeMoreActivity.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("NavName", homeNavT.getT().getNav_title()), C1976vs.OooO00o("vodCid", Integer.valueOf(homeNavT.getT().getNav_cid()))};
                    Intent intent = new Intent(navTypeMoreActivity, NavClassifyActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    navTypeMoreActivity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mhsp.bean.HomeNavT");
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.activity.NavTypeMoreActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            NavTypeMoreActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.activity.NavTypeMoreActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<HomeNavSectionAdapter> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HomeNavSectionAdapter invoke() {
            return new HomeNavSectionAdapter(R$layout.mhsp_item_home_nav_section_title_layout, R$layout.mhsp_item_home_nav_section_content_layout, NavTypeMoreActivity.this.OooO0oO);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooOO0o().OooooOo(new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        NavEntity navEntity = (NavEntity) getIntent().getParcelableExtra("Nav");
        if (navEntity != null) {
            for (NavEntity.Nav nav : navEntity.getNav()) {
                this.OooO0oO.add(new HomeNavT(nav.getNav_id(), nav.getNav_title(), nav.getNav_amount(), null, 8, null));
                for (NavEntity.Nav.Fnav fnav : nav.getFnav()) {
                    this.OooO0oO.add(new HomeNavT(0, null, 0, fnav, 7, null));
                }
            }
            OooOO0o().OoooOoo(this.OooO0oO);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        MhspActivityNavTypeMoreBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        RecyclerView recyclerView = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 4), OooOO0o(), false, 4, null);
    }

    public final HomeNavSectionAdapter OooOO0o() {
        return (HomeNavSectionAdapter) this.OooO0oo.getValue();
    }
}
