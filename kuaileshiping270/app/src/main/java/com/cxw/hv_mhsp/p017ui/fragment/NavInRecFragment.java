package com.cxw.hv_mhsp.p017ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mhsp.adapter.NavInRecAdapter;
import com.cxw.hv_mhsp.bean.NavInRecEntity;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.cxw.hv_mhsp.p017ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1660n0;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_mhsp.ui.fragment.NavInRecFragment */
/* loaded from: classes5.dex */
public final class NavInRecFragment extends BaseFragment<MhSpViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOO0o = new OooO00o(null);
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO.OooO0Oo);
    public int OooOO0 = 1;
    public final Map<String, Object> OooOO0O = new LinkedHashMap();

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.NavInRecFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<NavInRecAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final NavInRecAdapter invoke() {
            return new NavInRecAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.NavInRecFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final NavInRecFragment OooO00o() {
            return new NavInRecFragment();
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.NavInRecFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends NavInRecEntity>> {

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.NavInRecFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<NavInRecEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(NavInRecEntity navInRecEntity) {
                C1907tw.OooO0o0(navInRecEntity, GoogleApiAvailabilityLight.TRACKING_SOURCE_NOTIFICATION);
                SmartRefreshLayout smartRefreshLayout = NavInRecFragment.OooOOo0(NavInRecFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    NavInRecFragment.this.OooOo0O().OoooOoo(navInRecEntity);
                } else if (navInRecEntity.isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    NavInRecFragment.this.OooOo0O().OooO0Oo(navInRecEntity);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(NavInRecEntity navInRecEntity) {
                OooO0O0(navInRecEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.NavInRecFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2915OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2915OooO0O0 OooO0Oo = new C2915OooO0O0();

            public C2915OooO0O0() {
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

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<NavInRecEntity> v0Var) {
            NavInRecFragment navInRecFragment = NavInRecFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(navInRecFragment, v0Var, new OooO00o(), C2915OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.NavInRecFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            NavInRecFragment.this.OooOO0 = 1;
            NavInRecFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.NavInRecFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            NavInRecFragment.this.OooOO0++;
            NavInRecFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.NavInRecFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                NavInRecFragment navInRecFragment = NavInRecFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("vodId", Integer.valueOf(((NavInRecEntity.NavInRecEntityItem) item).getVod_id()))};
                FragmentActivity activity = navInRecFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mhsp.bean.NavInRecEntity.NavInRecEntityItem");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(NavInRecFragment navInRecFragment) {
        return navInRecFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOo00().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0O(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0());
    }

    public final NavInRecAdapter OooOo0O() {
        return (NavInRecAdapter) this.OooO.getValue();
    }

    public final void OooOo0o() {
        this.OooOO0O.clear();
        this.OooOO0O.put("pageNum", Integer.valueOf(this.OooOO0));
        this.OooOO0O.put("pageSize", 20);
        this.OooOO0O.put("vod_addtime", 0);
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1660n0.OooO0O0(C1623m.OooO00o(this.OooOO0O)));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …m.toJson())\n            )");
        OooO().OooO0oO(OooO0OO2);
    }
}
