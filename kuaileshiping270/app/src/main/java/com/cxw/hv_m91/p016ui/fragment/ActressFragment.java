package com.cxw.hv_m91.p016ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;
import com.cxw.hv_m91.adapter.ActressAdapter;
import com.cxw.hv_m91.adapter.HotActressAdapter;
import com.cxw.hv_m91.net.M91ViewModel;
import com.cxw.hv_m91.p016ui.activity.ActressVideosActivity;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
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
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1844s4;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1952v4;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment */
/* loaded from: classes4.dex */
public final class ActressFragment extends BaseFragment<M91ViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public final ArrayList<C1952v4> OooO = new ArrayList<>();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooO.OooO0Oo);
    public String OooOO0o = "";

    /* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<ActressAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActressAdapter invoke() {
            return new ActressAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final ActressFragment OooO00o() {
            return new ActressFragment();
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends C1844s4>> {

        /* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<C1844s4, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(C1844s4 s4Var) {
                C1907tw.OooO0o0(s4Var, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
                ActressFragment.this.OooOo();
                ActressFragment.this.OooOO0o = s4Var.OooO0O0();
                SmartRefreshLayout smartRefreshLayout = ActressFragment.OooOOo(ActressFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ActressFragment.this.OooOoO().OoooOoo(s4Var.OooO0OO());
                    ActressFragment.this.OooOoO0().OoooOoo(s4Var.OooO00o());
                } else if (s4Var.OooO00o().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ActressFragment.this.OooOoO0().OooO0Oo(s4Var.OooO00o());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C1844s4 s4Var) {
                OooO0O0(s4Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2895OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2895OooO0O0 OooO0Oo = new C2895OooO0O0();

            public C2895OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<C1844s4> v0Var) {
            ActressFragment actressFragment = ActressFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(actressFragment, v0Var, new OooO00o(), C2895OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActressFragment.this.OooO.clear();
            M91ViewModel.OooOOo(ActressFragment.this.OooO(), null, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActressFragment.this.OooO().OooOOo0(ActressFragment.this.OooOO0o);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<HotActressAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HotActressAdapter invoke() {
            return new HotActressAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O implements oOO {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                C1844s4.OooO00o oooO00o = (C1844s4.OooO00o) item;
                ActressFragment actressFragment = ActressFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ActressId", oooO00o.OooO0O0()), C1976vs.OooO00o("Name", oooO00o.OooO0OO())};
                FragmentActivity activity = actressFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ActressVideosActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.AvNavInActressEntity.AllActor");
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.ActressFragment$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 implements oOO {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.AvNavInActressEntity.PopularActor");
            }
            ((C1844s4.OooO0O0) item).OooO00o().OooO0O0();
            throw null;
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo(ActressFragment actressFragment) {
        return actressFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0Oo().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 4), OooOoO0(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOoO0().OooooOo(new OooOO0O());
        OooOoO().OooooOo(new OooOOO0());
    }

    public final void OooOo() {
        if (OooOoO0().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.base_rv_layout;
            RecyclerView recyclerView = OooO0oO().OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                ActressAdapter OooOoO0 = OooOoO0();
                C1907tw.OooO0Oo(inflate, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                BaseQuickAdapter.OooO0o(OooOoO0, inflate, 0, 0, 6, null);
                RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(R$id.f633rv);
                C1907tw.OooO0Oo(recyclerView2, "rv");
                CustomViewExtKt.OooO0Oo(recyclerView2, new LinearLayoutManager(getContext()), OooOoO(), false, 4, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    public final HotActressAdapter OooOoO() {
        return (HotActressAdapter) this.OooOO0.getValue();
    }

    public final ActressAdapter OooOoO0() {
        return (ActressAdapter) this.OooOO0O.getValue();
    }
}
