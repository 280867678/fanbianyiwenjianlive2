package com.cxw.hv_lsj.p014ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_lsj.R$layout;
import com.cxw.hv_lsj.adapter.V6Adapter;
import com.cxw.hv_lsj.bean.C1005T;
import com.cxw.hv_lsj.bean.V6Entity;
import com.cxw.hv_lsj.bean.V6T;
import com.cxw.hv_lsj.databinding.LsjFragmentV6Binding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.cxw.hv_lsj.p014ui.activity.PlayVideoActivity;
import com.cxw.hv_lsj.p014ui.activity.V6MoreActivity;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.animationInterpolatorC1650mr;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_lsj.ui.fragment.V6Fragment */
/* loaded from: classes4.dex */
public final class V6Fragment extends BaseFragment<LsjViewModel, LsjFragmentV6Binding> {
    public int OooO = 1;
    public boolean OooOO0 = true;
    public List<V6T> OooOO0O = new ArrayList();
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(new OooO0OO());

    /* renamed from: com.cxw.hv_lsj.ui.fragment.V6Fragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends V6Entity>> {

        /* renamed from: com.cxw.hv_lsj.ui.fragment.V6Fragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2871OooO00o extends AbstractC1943uw implements AbstractC2015wv<V6Entity, C2122zs> {
            public C2871OooO00o() {
                super(1);
            }

            public final void OooO0O0(V6Entity v6Entity) {
                C1907tw.OooO0o0(v6Entity, "s");
                for (V6Entity.Data data : v6Entity.getData()) {
                    V6Fragment.this.OooOO0O.add(new V6T(data.getStationId(), data.getStationName(), 0, null, null, 28, null));
                    for (C1005T t : data.getVideos()) {
                        V6Fragment.this.OooOO0O.add(new V6T(0, null, t.getVideoId(), t.getCoverImg().get(0), t.getTitle(), 3, null));
                    }
                    LsjFragmentV6Binding OooOOo0 = V6Fragment.OooOOo0(V6Fragment.this);
                    if (OooOOo0 != null) {
                        SmartRefreshLayout smartRefreshLayout = OooOOo0.OooO0OO;
                        if (smartRefreshLayout.OooOoO()) {
                            smartRefreshLayout.OooOOo0();
                        }
                    }
                    V6Fragment.this.OooOo00().OoooOoo(V6Fragment.this.OooOO0O);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(V6Entity v6Entity) {
                OooO0O0(v6Entity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.fragment.V6Fragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<V6Entity> v0Var) {
            V6Fragment v6Fragment = V6Fragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(v6Fragment, v0Var, new C2871OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.V6Fragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            V6Fragment.this.OooOO0O.clear();
            V6Fragment.this.OooO().OooOoo();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.V6Fragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<V6Adapter> {
        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final V6Adapter invoke() {
            return new V6Adapter(R$layout.lsj_item_base_section_title_layout, R$layout.lsj_item_base_section_content_layout, V6Fragment.this.OooOO0O);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.V6Fragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements oOO {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                V6T v6t = (V6T) item;
                if (v6t.isHeader()) {
                    V6Fragment v6Fragment = V6Fragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("StationId", Integer.valueOf(v6t.getStationId())), C1976vs.OooO00o("title", v6t.getStationName())};
                    FragmentActivity activity = v6Fragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, V6MoreActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                V6Fragment v6Fragment2 = V6Fragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VodId", Integer.valueOf(v6t.getVodId()))};
                FragmentActivity activity2 = v6Fragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.V6T");
        }
    }

    public static final /* synthetic */ LsjFragmentV6Binding OooOOo0(V6Fragment v6Fragment) {
        return v6Fragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().Oooo0o().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        LsjFragmentV6Binding OooO0oO = OooO0oO();
        if (OooO0oO != null) {
            RecyclerView recyclerView = OooO0oO.OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "rv");
            CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo00(), false, 4, null);
            recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(animationInterpolatorC1650mr.OooO0OO(2.0f), 0.0f, 0.0f, 0.0f));
            OooO0oO.OooO0OO.Oooo0(new OooO0O0());
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO().OooOOO0(this.OooO, this.OooOO0);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo00().OooooOo(new OooO0o());
    }

    public final V6Adapter OooOo00() {
        return (V6Adapter) this.OooOO0o.getValue();
    }
}
