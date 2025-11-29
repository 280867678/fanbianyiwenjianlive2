package com.cxw.hv_sgp.p022ui.fragment;

import android.content.Intent;
import android.graphics.Rect;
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
import com.cxw.hv_sgp.adapter.HomeAdapter;
import com.cxw.hv_sgp.bean.C1027T;
import com.cxw.hv_sgp.bean.HomeEntity;
import com.cxw.hv_sgp.net.SgpViewModel;
import com.cxw.hv_sgp.p022ui.activity.ArticleActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.upstream.cache.CacheFileMetadataIndex;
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
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_sgp.ui.fragment.HomeChildFragment */
/* loaded from: classes5.dex */
public final class HomeChildFragment extends BaseFragment<SgpViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public int OooOO0;
    public final Map<String, Object> OooO = new LinkedHashMap();
    public int OooOO0O = 1;
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* renamed from: com.cxw.hv_sgp.ui.fragment.HomeChildFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<HomeAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HomeAdapter invoke() {
            return new HomeAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.HomeChildFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final HomeChildFragment OooO00o(int i) {
            HomeChildFragment homeChildFragment = new HomeChildFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            homeChildFragment.setArguments(bundle);
            return homeChildFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.HomeChildFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends HomeEntity>> {

        /* renamed from: com.cxw.hv_sgp.ui.fragment.HomeChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<HomeEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(HomeEntity homeEntity) {
                C1907tw.OooO0o0(homeEntity, "h");
                SmartRefreshLayout smartRefreshLayout = HomeChildFragment.OooOOo0(HomeChildFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    HomeChildFragment.this.OooOo0o().OoooOoo(homeEntity.getList());
                } else if (homeEntity.getHasNextPage() != 1) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    HomeChildFragment.this.OooOo0o().OooO0Oo(homeEntity.getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HomeEntity homeEntity) {
                OooO0O0(homeEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_sgp.ui.fragment.HomeChildFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2956OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2956OooO0O0 OooO0Oo = new C2956OooO0O0();

            public C2956OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<HomeEntity> v0Var) {
            HomeChildFragment homeChildFragment = HomeChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeChildFragment, v0Var, new OooO00o(), C2956OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.HomeChildFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HomeChildFragment.this.OooOO0O = 1;
            HomeChildFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.HomeChildFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HomeChildFragment.this.OooOO0O++;
            HomeChildFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_sgp.ui.fragment.HomeChildFragment$OooOO0 */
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
                HomeChildFragment homeChildFragment = HomeChildFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("Id", Integer.valueOf(((C1027T) item).getLibrary_id())), C1976vs.OooO00o("LType", Integer.valueOf(HomeChildFragment.this.OooOO0 + 1))};
                FragmentActivity activity = homeChildFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ArticleActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_sgp.bean.T");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(HomeChildFragment homeChildFragment) {
        return homeChildFragment.OooO0oO();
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
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0o(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_sgp.ui.fragment.HomeChildFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) != 0) {
                    rect.top = C1257bp.OooO0O0(4);
                }
            }
        });
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0o().OooooOo(new OooOO0());
    }

    public final void OooOo() {
        this.OooO.clear();
        this.OooO.put("page", Integer.valueOf(this.OooOO0O));
        this.OooO.put(CacheFileMetadataIndex.COLUMN_LENGTH, 10);
        this.OooO.put("ltype", Integer.valueOf(this.OooOO0 + 1));
        OooO().OooOOo0(this.OooO);
    }

    public final HomeAdapter OooOo0o() {
        return (HomeAdapter) this.OooOO0o.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooOO0 = arguments != null ? arguments.getInt("PageIndex") : 0;
    }
}
