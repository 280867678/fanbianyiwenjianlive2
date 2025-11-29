package com.cxw.hv_mt.p020ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mt.adapter.CoverTitleAdapter;
import com.cxw.hv_mt.adapter.TagsByClassifyAdapter;
import com.cxw.hv_mt.bean.CoverTitleEntity;
import com.cxw.hv_mt.bean.CoverTitlesEntity;
import com.cxw.hv_mt.bean.PageEntity;
import com.cxw.hv_mt.databinding.MtFragmentHomeChildBinding;
import com.cxw.hv_mt.net.MtViewModel;
import com.cxw.hv_mt.p020ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.AbstractC1439gr;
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
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment */
/* loaded from: classes5.dex */
public final class HomeChildFragment extends BaseFragment<MtViewModel, MtFragmentHomeChildBinding> {
    public static final OooO00o OooOOOo = new OooO00o(null);
    public int OooOOO;
    public int OooOOO0;
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final ArrayList<Integer> OooOO0 = new ArrayList<>();
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(OooOO0.OooO0Oo);
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(OooO.OooO0Oo);
    public final AbstractC1615ls OooOOOO = C1687ns.OooO0O0(OooOOOO.OooO0Oo);

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<TagsByClassifyAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final TagsByClassifyAdapter invoke() {
            return new TagsByClassifyAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final HomeChildFragment OooO00o(int i) {
            HomeChildFragment homeChildFragment = new HomeChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("ClassifyId", i);
            C2122zs zsVar = C2122zs.OooO00o;
            homeChildFragment.setArguments(bundle);
            return homeChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends CoverTitlesEntity>> {

        /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<CoverTitlesEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(CoverTitlesEntity coverTitlesEntity) {
                C1907tw.OooO0o0(coverTitlesEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                SmartRefreshLayout smartRefreshLayout = HomeChildFragment.OooOOo0(HomeChildFragment.this).OooO0Oo;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    HomeChildFragment.this.OooOo().OoooOoo(coverTitlesEntity.getData());
                } else if (coverTitlesEntity.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    HomeChildFragment.this.OooOo().OooO0Oo(coverTitlesEntity.getData());
                }
                HomeChildFragment.this.OooOOO0 = ((CoverTitleEntity) C1832rt.OooOOo0(coverTitlesEntity.getData())).getVideoId();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(CoverTitlesEntity coverTitlesEntity) {
                OooO0O0(coverTitlesEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2938OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2938OooO0O0 OooO0Oo = new C2938OooO0O0();

            public C2938OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<CoverTitlesEntity> v0Var) {
            HomeChildFragment homeChildFragment = HomeChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeChildFragment, v0Var, new OooO00o(), C2938OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO<T> implements Observer<AbstractC1948v0<? extends PageEntity>> {

        /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooO0OO$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<PageEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(PageEntity pageEntity) {
                C1907tw.OooO0o0(pageEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                HomeChildFragment.this.OooOo0o().OoooOoo(pageEntity.getData());
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PageEntity pageEntity) {
                OooO0O0(pageEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooO0OO$OooO0O0 */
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

        public OooO0OO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<PageEntity> v0Var) {
            HomeChildFragment homeChildFragment = HomeChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeChildFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1439gr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            HomeChildFragment.this.OooOO0.clear();
            HomeChildFragment.this.OooOOO0 = 0;
            HomeChildFragment.this.OooOoO();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            HomeChildFragment.this.OooOoO();
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<CoverTitleAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final CoverTitleAdapter invoke() {
            return new CoverTitleAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O implements oOO {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                HomeChildFragment homeChildFragment = HomeChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VideoId", Integer.valueOf(((CoverTitleEntity) item).getVideoId()))};
                FragmentActivity activity = homeChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mt.bean.CoverTitleEntity");
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooOOO */
    /* loaded from: classes5.dex */
    public static final class OooOOO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooOOO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            boolean z = false;
            C1387f8.OooO0o("上面分类可以左右滑动哟", new Object[0]);
            RecyclerView recyclerView = HomeChildFragment.OooOOo0(HomeChildFragment.this).OooO0o0;
            C1907tw.OooO0Oo(recyclerView, "binding.tagRv");
            RecyclerView recyclerView2 = HomeChildFragment.OooOOo0(HomeChildFragment.this).OooO0o0;
            C1907tw.OooO0Oo(recyclerView2, "binding.tagRv");
            if (recyclerView2.getVisibility() == 8) {
                z = true;
            }
            C1768q.OooO(recyclerView, z);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooOOO0 */
    /* loaded from: classes5.dex */
    public static final class OooOOO0 implements oOO {
        public OooOOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                HomeChildFragment.this.OooOO0.clear();
                HomeChildFragment.this.OooOOO0 = 0;
                RecyclerView recyclerView = HomeChildFragment.OooOOo0(HomeChildFragment.this).OooO0o0;
                C1907tw.OooO0Oo(recyclerView, "binding.tagRv");
                C1768q.OooO0Oo(recyclerView);
                HomeChildFragment.this.OooOO0.add(Integer.valueOf(((PageEntity.Data) item).getTagsId()));
                HomeChildFragment.this.OooOoO();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mt.bean.PageEntity.Data");
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeChildFragment$OooOOOO */
    /* loaded from: classes5.dex */
    public static final class OooOOOO extends AbstractC1943uw implements AbstractC1618lv<PagerGridLayoutManager> {
        public static final OooOOOO OooO0Oo = new OooOOOO();

        public OooOOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final PagerGridLayoutManager invoke() {
            return new PagerGridLayoutManager(4, 5, 0);
        }
    }

    public static final /* synthetic */ MtFragmentHomeChildBinding OooOOo0(HomeChildFragment homeChildFragment) {
        return homeChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0O0().observe(this, new OooO0O0());
        OooO().OooOOoo().observe(this, new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        MtFragmentHomeChildBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0OO;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo(), false, 4, null);
        RecyclerView recyclerView2 = OooO0oO.OooO0o0;
        C1907tw.OooO0Oo(recyclerView2, "tagRv");
        CustomViewExtKt.OooO0Oo(recyclerView2, OooOoO0(), OooOo0o(), false, 4, null);
        OooO0oO.OooO0Oo.Oooo0O0(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO().OooOOO0(this.OooOOO);
        OooO0oO().OooO0Oo.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo().OooooOo(new OooOO0O());
        OooOo0o().OooooOo(new OooOOO0());
        ImageView imageView = OooO0oO().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.moreTags");
        C1768q.OooO0O0(imageView, 0L, new OooOOO(), 1, null);
    }

    public final CoverTitleAdapter OooOo() {
        return (CoverTitleAdapter) this.OooOO0O.getValue();
    }

    public final TagsByClassifyAdapter OooOo0o() {
        return (TagsByClassifyAdapter) this.OooOO0o.getValue();
    }

    public final void OooOoO() {
        this.OooO.clear();
        this.OooO.put("classifyId", Integer.valueOf(this.OooOOO));
        this.OooO.put("lastId", Integer.valueOf(this.OooOOO0));
        this.OooO.put("pageSize", 20);
        this.OooO.put("sortBy", 1);
        this.OooO.put("tags", this.OooOO0);
        String str = "====>" + this.OooOO0.size();
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooO));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO().OooOOOo(OooO0OO2);
    }

    public final PagerGridLayoutManager OooOoO0() {
        return (PagerGridLayoutManager) this.OooOOOO.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooOOO = arguments != null ? arguments.getInt("ClassifyId") : 0;
    }
}
