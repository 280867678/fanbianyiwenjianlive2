package com.cxw.hv_hhlz.p011ui.activity;

import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_hhlz.adapter.HotSearchRankAdapter;
import com.cxw.hv_hhlz.adapter.HotWordAdapter;
import com.cxw.hv_hhlz.bean.BaseSearchEntity;
import com.cxw.hv_hhlz.databinding.HhlzActivityBaseSearchBinding;
import com.cxw.hv_hhlz.net.HhLzViewModel;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;

/* renamed from: com.cxw.hv_hhlz.ui.activity.BaseSearchActivity */
/* loaded from: classes4.dex */
public final class BaseSearchActivity extends BaseActivity<HhLzViewModel, HhlzActivityBaseSearchBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(OooO0OO.OooO0Oo);
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(OooO0O0.OooO0Oo);

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseSearchActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends BaseSearchEntity>> {

        /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseSearchActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2824OooO00o extends AbstractC1943uw implements AbstractC2015wv<BaseSearchEntity, C2122zs> {
            public C2824OooO00o() {
                super(1);
            }

            public final void OooO0O0(BaseSearchEntity baseSearchEntity) {
                C1907tw.OooO0o0(baseSearchEntity, "search");
                BaseSearchActivity.this.OooOOO().OoooOoo(baseSearchEntity.getHot_word());
                BaseSearchActivity.this.OooOOO0().OoooOoo(baseSearchEntity.getList());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(BaseSearchEntity baseSearchEntity) {
                OooO0O0(baseSearchEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseSearchActivity$OooO00o$OooO0O0 */
        /* loaded from: classes4.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final OooO0O0 OooO0Oo = new OooO0O0();

            public OooO0O0() {
                super(1);
            }

            public final void OooO0O0(C2057y yVar) {
                C1907tw.OooO0o0(yVar, "it");
                C1387f8.OooO0o(yVar.OooO00o(), new Object[0]);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C2057y yVar) {
                OooO0O0(yVar);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<BaseSearchEntity> v0Var) {
            BaseSearchActivity baseSearchActivity = BaseSearchActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(baseSearchActivity, v0Var, new C2824OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseSearchActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<HotSearchRankAdapter> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HotSearchRankAdapter invoke() {
            return new HotSearchRankAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.activity.BaseSearchActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<HotWordAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HotWordAdapter invoke() {
            return new HotWordAdapter(0, 1, null);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooOOo0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        OooO0o0().OooO0oO("book/search-index");
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        HhlzActivityBaseSearchBinding OooO0Oo = OooO0Oo();
        RecyclerView recyclerView = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "hot");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(this, 2), OooOOO(), false, 4, null);
        RecyclerView recyclerView2 = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(recyclerView2, "rankRv");
        CustomViewExtKt.OooO0Oo(recyclerView2, new GridLayoutManager(this, 3), OooOOO0(), false, 4, null);
    }

    public final HotWordAdapter OooOOO() {
        return (HotWordAdapter) this.OooO0oO.getValue();
    }

    public final HotSearchRankAdapter OooOOO0() {
        return (HotSearchRankAdapter) this.OooO0oo.getValue();
    }
}
