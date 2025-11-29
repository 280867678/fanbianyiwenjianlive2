package com.cxw.hv_mhsp.p017ui.fragment;

import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mhsp.adapter.ActorItemBinder;
import com.cxw.hv_mhsp.bean.ColumnBean;
import com.cxw.hv_mhsp.bean.HotColumnBinderBean;
import com.cxw.hv_mhsp.bean.SpecialBinderBean;
import com.cxw.hv_mhsp.bean.TitleItemBinderBean;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1559k5;
import com.google.android.exoplayer2.util.C1594l5;
import com.google.android.exoplayer2.util.C1629m5;
import com.google.android.exoplayer2.util.C1660n0;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnFragment */
/* loaded from: classes5.dex */
public final class ColumnFragment extends BaseFragment<MhSpViewModel, BaseRefreshRvLayoutBinding> {
    public final List<Object> OooO = new ArrayList();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0OO.OooO0Oo);

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ColumnBean>> {

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2912OooO00o extends AbstractC1943uw implements AbstractC2015wv<ColumnBean, C2122zs> {
            public C2912OooO00o() {
                super(1);
            }

            public final void OooO0O0(ColumnBean columnBean) {
                C1907tw.OooO0o0(columnBean, "T");
                ColumnFragment.this.OooO.add(new TitleItemBinderBean("必看专题", false));
                ColumnFragment.this.OooO.add(new SpecialBinderBean(columnBean.getSpecial()));
                ColumnFragment.this.OooO.add(new TitleItemBinderBean("热门专题", false));
                ColumnFragment.this.OooO.add(new HotColumnBinderBean(columnBean.getColumn()));
                ColumnFragment.this.OooO.add(new TitleItemBinderBean("人气女优", true));
                for (ColumnBean.Actor actor : columnBean.getActor()) {
                    ColumnFragment.this.OooO.add(actor);
                }
                SmartRefreshLayout smartRefreshLayout = ColumnFragment.OooOOo0(ColumnFragment.this).OooO0OO;
                C1907tw.OooO0Oo(smartRefreshLayout, "binding.srl");
                if (smartRefreshLayout.OooOoO()) {
                    ColumnFragment.OooOOo0(ColumnFragment.this).OooO0OO.OooOOo0();
                }
                ColumnFragment.this.OooOo00().OoooOoo(ColumnFragment.this.OooO);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ColumnBean columnBean) {
                OooO0O0(columnBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnFragment$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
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
        public final void onChanged(AbstractC1948v0<ColumnBean> v0Var) {
            ColumnFragment columnFragment = ColumnFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(columnFragment, v0Var, new C2912OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ColumnFragment.this.OooO.clear();
            ColumnFragment.this.OooOO0o();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<BaseBinderAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseBinderAdapter invoke() {
            return new BaseBinderAdapter(null, 1, null);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(ColumnFragment columnFragment) {
        return columnFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0O0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.OooOO0O(true);
        o00oO0o.Oooooo(true);
        o00oO0o.Oooo00o();
        BaseBinderAdapter OooOo00 = OooOo00();
        OooOo00.Ooooooo(TitleItemBinderBean.class, new C1629m5(), null);
        OooOo00.Ooooooo(SpecialBinderBean.class, new C1594l5(), null);
        OooOo00.Ooooooo(HotColumnBinderBean.class, new C1559k5(), null);
        OooOo00.Ooooooo(ColumnBean.Actor.class, new ActorItemBinder(), null);
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo00(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1660n0.OooO0O0(new JSONObject().toString()));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …toString())\n            )");
        OooO().OooO(OooO0OO2);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }

    public final BaseBinderAdapter OooOo00() {
        return (BaseBinderAdapter) this.OooOO0.getValue();
    }
}
