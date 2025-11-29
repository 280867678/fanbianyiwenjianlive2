package com.cxw.hv_mhsp.p017ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mhsp.adapter.ColumnActorListAdapter;
import com.cxw.hv_mhsp.bean.ColumnActorBean;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.cxw.hv_mhsp.p017ui.activity.ColumnActorVodActivity;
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
import com.google.android.gms.ads.RequestConfiguration;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnActorChildFragment */
/* loaded from: classes5.dex */
public final class ColumnActorChildFragment extends BaseFragment<MhSpViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO = new OooO00o(null);
    public int OooO;
    public int OooOO0 = 1;
    public final String[] OooOO0O = {ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "NativeAdUtil", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "I", "J", "K"};
    public final Map<String, Object> OooOO0o = new LinkedHashMap();
    public final AbstractC1615ls OooOOO0 = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnActorChildFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<ColumnActorListAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ColumnActorListAdapter invoke() {
            return new ColumnActorListAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnActorChildFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final ColumnActorChildFragment OooO00o(int i) {
            ColumnActorChildFragment columnActorChildFragment = new ColumnActorChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            columnActorChildFragment.setArguments(bundle);
            return columnActorChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnActorChildFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends ColumnActorBean>> {

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnActorChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ColumnActorBean, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ColumnActorBean columnActorBean) {
                C1907tw.OooO0o0(columnActorBean, "d");
                SmartRefreshLayout smartRefreshLayout = ColumnActorChildFragment.OooOOo0(ColumnActorChildFragment.this).OooO0OO;
                if (columnActorBean.isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ColumnActorChildFragment.this.OooOo0O().OoooOoo(columnActorBean);
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ColumnActorChildFragment.this.OooOo0O().OooO0Oo(columnActorBean);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ColumnActorBean columnActorBean) {
                OooO0O0(columnActorBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnActorChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2911OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2911OooO0O0 OooO0Oo = new C2911OooO0O0();

            public C2911OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<ColumnActorBean> v0Var) {
            ColumnActorChildFragment columnActorChildFragment = ColumnActorChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(columnActorChildFragment, v0Var, new OooO00o(), C2911OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnActorChildFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ColumnActorChildFragment.this.OooOO0 = 1;
            ColumnActorChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnActorChildFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ColumnActorChildFragment.this.OooOO0++;
            ColumnActorChildFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.ColumnActorChildFragment$OooOO0 */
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
                ColumnActorBean.ColumnActorBeanItem columnActorBeanItem = (ColumnActorBean.ColumnActorBeanItem) item;
                ColumnActorChildFragment columnActorChildFragment = ColumnActorChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("actorId", Integer.valueOf(columnActorBeanItem.getActor_id())), C1976vs.OooO00o("actorIntro", columnActorBeanItem.getActor_intro()), C1976vs.OooO00o("actorBwh", columnActorBeanItem.getActor_bwh()), C1976vs.OooO00o("actorHead", columnActorBeanItem.getActor_head()), C1976vs.OooO00o("actorName", columnActorBeanItem.getActor_name())};
                FragmentActivity activity = columnActorChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ColumnActorVodActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 5));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mhsp.bean.ColumnActorBean.ColumnActorBeanItem");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(ColumnActorChildFragment columnActorChildFragment) {
        return columnActorChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0OO().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo0O(), false, 4, null);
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

    public final ColumnActorListAdapter OooOo0O() {
        return (ColumnActorListAdapter) this.OooOOO0.getValue();
    }

    public final void OooOo0o() {
        this.OooOO0o.clear();
        this.OooOO0o.put("sort", "actor_addtime");
        this.OooOO0o.put("actor_cup", this.OooOO0O[this.OooO]);
        this.OooOO0o.put("pageNum", Integer.valueOf(this.OooOO0));
        this.OooOO0o.put("pageSize", 18);
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1660n0.OooO0O0(C1623m.OooO00o(this.OooOO0o)));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …m.toJson())\n            )");
        OooO().OooOO0(OooO0OO2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooO = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
