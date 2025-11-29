package com.cxw.hv_aq.p006ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_aq.R$id;
import com.cxw.hv_aq.R$layout;
import com.cxw.hv_aq.adapter.HomeClassifyAdapter;
import com.cxw.hv_aq.adapter.HomeSectionsAdapter;
import com.cxw.hv_aq.bean.ClassifyListEntity;
import com.cxw.hv_aq.bean.HomeSectionT;
import com.cxw.hv_aq.bean.SectionListEntity;
import com.cxw.hv_aq.net.AqViewModel;
import com.cxw.hv_aq.p006ui.activity.MovesActivity;
import com.cxw.hv_aq.p006ui.activity.PlayVideoActivity;
import com.cxw.hv_aq.p006ui.activity.SectionDetailActivity;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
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
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment */
/* loaded from: classes3.dex */
public final class HomeFragment extends BaseFragment<AqViewModel, BaseRefreshRvLayoutBinding> {
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final ArrayList<HomeSectionT> OooOO0 = new ArrayList<>();
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(new OooO());

    /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooO */
    /* loaded from: classes3.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<HomeSectionsAdapter> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HomeSectionsAdapter invoke() {
            return new HomeSectionsAdapter(R$layout.aq_item_home_section_title_layout, R$layout.aq_item_home_section_content_layout, HomeFragment.this.OooOO0);
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ClassifyListEntity>> {

        /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2792OooO00o extends AbstractC1943uw implements AbstractC2015wv<ClassifyListEntity, C2122zs> {
            public C2792OooO00o() {
                super(1);
            }

            public final void OooO0O0(ClassifyListEntity classifyListEntity) {
                C1907tw.OooO0o0(classifyListEntity, "d");
                if (HomeFragment.this.OooOo().OooOo() == 0) {
                    HomeFragment.this.OooOo0o();
                }
                HomeFragment.this.OooOo().OoooOoo(classifyListEntity);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ClassifyListEntity classifyListEntity) {
                OooO0O0(classifyListEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooO00o$OooO0O0 */
        /* loaded from: classes3.dex */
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
        public final void onChanged(AbstractC1948v0<ClassifyListEntity> v0Var) {
            HomeFragment homeFragment = HomeFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeFragment, v0Var, new C2792OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends SectionListEntity>> {

        /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooO0O0$OooO00o */
        /* loaded from: classes3.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<SectionListEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(SectionListEntity sectionListEntity) {
                C1907tw.OooO0o0(sectionListEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                HomeFragment.OooOOo(HomeFragment.this).OooO0OO.OooOOo0();
                for (SectionListEntity.Data data : sectionListEntity) {
                    HomeFragment.this.OooOO0.add(new HomeSectionT(data.getId(), data.getName(), null, null, null, 28, null));
                    for (SectionListEntity.Data.Movy movy : data.getMovies()) {
                        ArrayList arrayList = HomeFragment.this.OooOO0;
                        String name = movy.getName();
                        arrayList.add(new HomeSectionT(0, null, movy.getVideo_url(), movy.getCover(), name, 3, null));
                    }
                }
                HomeFragment.this.OooOoO0().OoooOoo(HomeFragment.this.OooOO0);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(SectionListEntity sectionListEntity) {
                OooO0O0(sectionListEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2793OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2793OooO0O0 OooO0Oo = new C2793OooO0O0();

            public C2793OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<SectionListEntity> v0Var) {
            HomeFragment homeFragment = HomeFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeFragment, v0Var, new OooO00o(), C2793OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HomeFragment.this.OooOoO();
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooO0o */
    /* loaded from: classes3.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<HomeClassifyAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HomeClassifyAdapter invoke() {
            return new HomeClassifyAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooOO0 */
    /* loaded from: classes3.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                HomeSectionT homeSectionT = (HomeSectionT) item;
                if (homeSectionT.isHeader()) {
                    HomeFragment homeFragment = HomeFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("id", Integer.valueOf(homeSectionT.getId()))};
                    FragmentActivity activity = homeFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, SectionDetailActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                HomeFragment homeFragment2 = HomeFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("VideoUrl", homeSectionT.getVideo_url()), C1976vs.OooO00o("VideoPic", homeSectionT.getVideo_thumb())};
                FragmentActivity activity2 = homeFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 2));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_aq.bean.HomeSectionT");
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.HomeFragment$OooOO0O */
    /* loaded from: classes3.dex */
    public static final class OooOO0O implements oOO {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ClassifyListEntity.C0981T t = (ClassifyListEntity.C0981T) item;
                HomeFragment homeFragment = HomeFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("id", Integer.valueOf(t.getId())), C1976vs.OooO00o("title", t.getName())};
                FragmentActivity activity = homeFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, MovesActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_aq.bean.ClassifyListEntity.T");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo(HomeFragment homeFragment) {
        return homeFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOO0().observe(this, new OooO00o());
        OooO().OooOOo0().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOoO0(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.OooOooO(false);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOoO0().OooooOo(new OooOO0());
        OooOo().OooooOo(new OooOO0O());
    }

    public final HomeClassifyAdapter OooOo() {
        return (HomeClassifyAdapter) this.OooOO0O.getValue();
    }

    public final void OooOo0o() {
        LayoutInflater layoutInflater = getLayoutInflater();
        int i = R$layout.aq_header_home_classify_layout;
        RecyclerView recyclerView = OooO0oO().OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "binding.rv");
        ViewParent parent = recyclerView.getParent();
        if (parent != null) {
            View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
            HomeSectionsAdapter OooOoO0 = OooOoO0();
            C1907tw.OooO0Oo(inflate, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
            BaseQuickAdapter.OooO0o(OooOoO0, inflate, 0, 0, 6, null);
            RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(R$id.f145rv);
            C1907tw.OooO0Oo(recyclerView2, "rv");
            CustomViewExtKt.OooO0Oo(recyclerView2, new GridLayoutManager(getContext(), 4), OooOo(), false, 4, null);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    public final void OooOoO() {
        this.OooO.clear();
        this.OooO.put("pid", 0);
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooO));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO().OooO0O0(OooO0OO2);
        OooO().OooO();
    }

    public final HomeSectionsAdapter OooOoO0() {
        return (HomeSectionsAdapter) this.OooOO0o.getValue();
    }
}
