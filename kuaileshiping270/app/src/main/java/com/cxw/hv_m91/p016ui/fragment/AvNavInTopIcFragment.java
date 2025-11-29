package com.cxw.hv_m91.p016ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_m91.R$layout;
import com.cxw.hv_m91.adapter.SectionsAdapter;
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
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1916u4;
import com.google.android.exoplayer2.util.C1952v4;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInTopIcFragment */
/* loaded from: classes4.dex */
public final class AvNavInTopIcFragment extends BaseFragment<M91ViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOO0o = new OooO00o(null);
    public final ArrayList<C1952v4> OooO = new ArrayList<>();
    public String OooOO0 = "";
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooO());

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInTopIcFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<SectionsAdapter> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final SectionsAdapter invoke() {
            return new SectionsAdapter(R$layout.m91_item_section_title_layout, R$layout.m91_item_section_content_layout, AvNavInTopIcFragment.this.OooO);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInTopIcFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final AvNavInTopIcFragment OooO00o() {
            return new AvNavInTopIcFragment();
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInTopIcFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends C1916u4>> {

        /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInTopIcFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<C1916u4, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(C1916u4 u4Var) {
                C1907tw.OooO0o0(u4Var, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
                for (C1916u4.OooO00o oooO00o : u4Var.OooO0O0()) {
                    AvNavInTopIcFragment.this.OooO.add(new C1952v4(oooO00o.OooO0OO(), false, oooO00o.OooO0O0(), null, null, null, 58, null));
                    List<C1311d5> OooO00o = oooO00o.OooO00o();
                    ArrayList<C1311d5> arrayList = new ArrayList();
                    for (T t : OooO00o) {
                        String OooO0O0 = ((C1311d5) t).OooO0O0();
                        if (!(OooO0O0 == null || OooO0O0.length() == 0)) {
                            arrayList.add(t);
                        }
                    }
                    for (C1311d5 d5Var : arrayList) {
                        AvNavInTopIcFragment.this.OooO.add(new C1952v4(null, false, null, d5Var.OooO0O0(), d5Var.OooO0OO(), d5Var.OooO0o0() ? d5Var.OooO0Oo() : d5Var.OooO00o(), 7, null));
                    }
                }
                SmartRefreshLayout smartRefreshLayout = AvNavInTopIcFragment.OooOOo0(AvNavInTopIcFragment.this).OooO0OO;
                if (u4Var.OooO0O0().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                }
                AvNavInTopIcFragment.this.OooOo0O().OoooOoo(AvNavInTopIcFragment.this.OooO);
                AvNavInTopIcFragment.this.OooOO0 = u4Var.OooO00o();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(C1916u4 u4Var) {
                OooO0O0(u4Var);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInTopIcFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2898OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2898OooO0O0 OooO0Oo = new C2898OooO0O0();

            public C2898OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<C1916u4> v0Var) {
            AvNavInTopIcFragment avNavInTopIcFragment = AvNavInTopIcFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(avNavInTopIcFragment, v0Var, new OooO00o(), C2898OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInTopIcFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AvNavInTopIcFragment.this.OooO.clear();
            AvNavInTopIcFragment.this.OooOO0 = "";
            M91ViewModel.OooOo0O(AvNavInTopIcFragment.this.OooO(), null, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInTopIcFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AvNavInTopIcFragment.this.OooO().OooOo0(AvNavInTopIcFragment.this.OooOO0);
        }
    }

    /* renamed from: com.cxw.hv_m91.ui.fragment.AvNavInTopIcFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                C1952v4 v4Var = (C1952v4) item;
                if (v4Var.isHeader()) {
                    if (v4Var.OooO0O0().length() > 0) {
                        AvNavInTopIcFragment avNavInTopIcFragment = AvNavInTopIcFragment.this;
                        C1795qs[] qsVarArr = {C1976vs.OooO00o("Cursor", v4Var.OooO0O0()), C1976vs.OooO00o("Name", v4Var.OooO0Oo())};
                        FragmentActivity activity = avNavInTopIcFragment.getActivity();
                        if (activity != null) {
                            Intent intent = new Intent(activity, SectionMoreVideosActivity.class);
                            C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                            activity.startActivity(intent);
                            return;
                        }
                        return;
                    }
                    return;
                }
                AvNavInTopIcFragment avNavInTopIcFragment2 = AvNavInTopIcFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("SnsId", v4Var.OooO0OO())};
                FragmentActivity activity2 = avNavInTopIcFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 1));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.AvSection");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(AvNavInTopIcFragment avNavInTopIcFragment) {
        return avNavInTopIcFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0o().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo0O(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(2), 0.0f, 0.0f, 0.0f));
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

    public final SectionsAdapter OooOo0O() {
        return (SectionsAdapter) this.OooOO0O.getValue();
    }
}
