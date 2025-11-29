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
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;
import com.cxw.hv_m91.adapter.SectionsAdapter;
import com.cxw.hv_m91.adapter.VideosAdapter;
import com.cxw.hv_m91.net.M91ViewModel;
import com.cxw.hv_m91.p016ui.activity.PlayVideoActivity;
import com.cxw.hv_m91.p016ui.activity.SectionMoreVideosActivity;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1311d5;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1881t4;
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
import java.util.List;

/* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment */
/* loaded from: classes4.dex */
public final class AvNavInRecFragment extends BaseFragment<M91ViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public final ArrayList<C1952v4> OooO = new ArrayList<>();
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public String OooOO0O = "";
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(new OooO());

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<SectionsAdapter> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final SectionsAdapter invoke() {
            return new SectionsAdapter(R$layout.m91_item_section_title_layout, R$layout.m91_item_section_content_layout, AvNavInRecFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final AvNavInRecFragment OooO00o() {
            return new AvNavInRecFragment();
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends C1881t4>> {

        /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<C1881t4, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(C1881t4 t4Var) {
                C1907tw.OooO0o0(t4Var, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
                AvNavInRecFragment.this.OooOo();
                AvNavInRecFragment.this.OooOO0O = t4Var.OooO00o();
                SmartRefreshLayout smartRefreshLayout = AvNavInRecFragment.OooOOo(AvNavInRecFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    for (C1881t4.OooO00o oooO00o : t4Var.OooO0OO()) {
                        ArrayList arrayList = AvNavInRecFragment.this.OooO;
                        String OooO0OO = oooO00o.OooO0OO();
                        String OooO0O0 = oooO00o.OooO0O0();
                        arrayList.add(new C1952v4(OooO0OO, false, !(OooO0O0 == null || OooO0O0.length() == 0) ? oooO00o.OooO0O0() : "", null, null, null, 58, null));
                        List<C1311d5> OooO00o = oooO00o.OooO00o();
                        ArrayList<C1311d5> arrayList2 = new ArrayList();
                        for (T t : OooO00o) {
                            String OooO0O02 = ((C1311d5) t).OooO0O0();
                            if (!(OooO0O02 == null || OooO0O02.length() == 0)) {
                                arrayList2.add(t);
                            }
                        }
                        for (C1311d5 d5Var : arrayList2) {
                            AvNavInRecFragment.this.OooO.add(new C1952v4(null, false, null, d5Var.OooO0O0(), d5Var.OooO0OO(), d5Var.OooO0o0() ? d5Var.OooO0Oo() : d5Var.OooO00o(), 7, null));
                        }
                    }
                    AvNavInRecFragment.this.OooO.add(new C1952v4("为你推荐", false, null, null, null, null, 60, null));
                    AvNavInRecFragment.this.OooOoO0().OoooOoo(AvNavInRecFragment.this.OooO);
                    VideosAdapter OooOoO = AvNavInRecFragment.this.OooOoO();
                    List<C1311d5> OooO0O03 = t4Var.OooO0O0();
                    ArrayList arrayList3 = new ArrayList();
                    for (T t2 : OooO0O03) {
                        String OooO0O04 = ((C1311d5) t2).OooO0O0();
                        if (!(OooO0O04 == null || OooO0O04.length() == 0)) {
                            arrayList3.add(t2);
                        }
                    }
                    OooOoO.OoooOoo(arrayList3);
                } else if (t4Var.OooO0O0().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    AvNavInRecFragment.this.OooOoO().OooO0Oo(t4Var.OooO0O0());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C1881t4 t4Var) {
                OooO0O0(t4Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2897OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2897OooO0O0 OooO0Oo = new C2897OooO0O0();

            public C2897OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<C1881t4> v0Var) {
            AvNavInRecFragment avNavInRecFragment = AvNavInRecFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(avNavInRecFragment, v0Var, new OooO00o(), C2897OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AvNavInRecFragment.this.OooO.clear();
            M91ViewModel.OooOo00(AvNavInRecFragment.this.OooO(), null, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AvNavInRecFragment.this.OooO().OooOOoo(AvNavInRecFragment.this.OooOO0O);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<VideosAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final VideosAdapter invoke() {
            return new VideosAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment$OooOO0O */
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
                C1952v4 v4Var = (C1952v4) item;
                if (!v4Var.isHeader()) {
                    AvNavInRecFragment avNavInRecFragment = AvNavInRecFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("SnsId", v4Var.OooO0OO())};
                    FragmentActivity activity = avNavInRecFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, PlayVideoActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                        activity.startActivity(intent);
                    }
                } else if (!C1907tw.OooO00o(v4Var.OooO0O0(), "为你推荐")) {
                    AvNavInRecFragment avNavInRecFragment2 = AvNavInRecFragment.this;
                    C1795qs[] qsVarArr2 = {C1976vs.OooO00o("Cursor", v4Var.OooO0O0()), C1976vs.OooO00o("Name", v4Var.OooO0Oo())};
                    FragmentActivity activity2 = avNavInRecFragment2.getActivity();
                    if (activity2 != null) {
                        Intent intent2 = new Intent(activity2, SectionMoreVideosActivity.class);
                        C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 2));
                        activity2.startActivity(intent2);
                    }
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.AvSection");
            }
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInRecFragment$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0 implements oOO {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                AvNavInRecFragment avNavInRecFragment = AvNavInRecFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("SnsId", ((C1311d5) item).OooO0O0())};
                FragmentActivity activity = avNavInRecFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.VideosEntity");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo(AvNavInRecFragment avNavInRecFragment) {
        return avNavInRecFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0o0().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOoO(), false, 4, null);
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
        if (OooOoO().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.base_rv_layout;
            RecyclerView recyclerView = OooO0oO().OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                VideosAdapter OooOoO = OooOoO();
                C1907tw.OooO0Oo(inflate, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
                BaseQuickAdapter.OooO0o(OooOoO, inflate, 0, 0, 6, null);
                RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(R$id.f633rv);
                C1907tw.OooO0Oo(recyclerView2, "rv");
                CustomViewExtKt.OooO0Oo(recyclerView2, new GridLayoutManager(getContext(), 2), OooOoO0(), false, 4, null);
                recyclerView2.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(2), 0.0f, 0.0f, 0.0f));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    public final VideosAdapter OooOoO() {
        return (VideosAdapter) this.OooOO0.getValue();
    }

    public final SectionsAdapter OooOoO0() {
        return (SectionsAdapter) this.OooOO0o.getValue();
    }
}
