package com.cxw.hv_lsj.p014ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.ViewPagerLayoutManager;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.adapter.HomeAdapter;
import com.cxw.hv_lsj.bean.C1005T;
import com.cxw.hv_lsj.bean.HomeRecommendBean;
import com.cxw.hv_lsj.databinding.LsjFragmentHomeBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.cxw.hv_lsj.p014ui.activity.ActorVodListActivity;
import com.cxw.hv_lsj.p014ui.activity.SearchActivity;
import com.google.android.exoplayer2.util.AbstractC1439gr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1732p;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o0000OO0;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.oOO0OoO0;
import com.google.android.exoplayer2.util.oOOOoo00;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;

/* renamed from: com.cxw.hv_lsj.ui.fragment.HomeFragment */
/* loaded from: classes4.dex */
public final class HomeFragment extends BaseFragment<LsjViewModel, LsjFragmentHomeBinding> {
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO0o.OooO0Oo);

    /* renamed from: com.cxw.hv_lsj.ui.fragment.HomeFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, SearchActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.HomeFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends HomeRecommendBean>> {

        /* renamed from: com.cxw.hv_lsj.ui.fragment.HomeFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2863OooO00o extends AbstractC1943uw implements AbstractC2015wv<HomeRecommendBean, C2122zs> {
            public C2863OooO00o() {
                super(1);
            }

            public final void OooO0O0(HomeRecommendBean homeRecommendBean) {
                C1907tw.OooO0o0(homeRecommendBean, "h");
                SmartRefreshLayout smartRefreshLayout = HomeFragment.OooOOo0(HomeFragment.this).OooO0o0;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    HomeFragment.this.OooOo00().OoooOoo(homeRecommendBean.getList());
                } else if (homeRecommendBean.getList().isEmpty()) {
                    oOOOoo00.OooOOoo(HomeFragment.this.OooOo00().OooOoo0(), false, 1, null);
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    HomeFragment.this.OooOo00().OooO0Oo(homeRecommendBean.getList());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HomeRecommendBean homeRecommendBean) {
                OooO0O0(homeRecommendBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.fragment.HomeFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<HomeRecommendBean> v0Var) {
            HomeFragment homeFragment = HomeFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeFragment, v0Var, new C2863OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.HomeFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements AbstractC1732p {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO00o(int i, boolean z) {
            HomeFragment.this.OooOo0(i);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0O0(boolean z, int i) {
            o000O00 o000o00;
            View Oooo0O0 = HomeFragment.this.OooOo00().Oooo0O0(i, R$id.vod);
            if (Oooo0O0 != null && (o000o00 = o000O00.CURRENT_JZVD) != null) {
                if (Oooo0O0 != null) {
                    o0000OO0 o0000oo0 = ((TikTokPlayer) Oooo0O0).jzDataSource;
                    o0000OO0 o0000oo02 = o000o00.jzDataSource;
                    C1907tw.OooO0Oo(o0000oo02, "Jzvd.CURRENT_JZVD.jzDataSource");
                    if (o0000oo0.OooO0O0(o0000oo02.OooO0Oo())) {
                        o000O00.releaseAllVideos();
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1732p
        public void OooO0OO() {
            HomeFragment.this.OooOo0(0);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.HomeFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1439gr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            HomeFragment.this.OooO().OooOOOo();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            HomeFragment.this.OooO().OooOOOo();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.HomeFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<HomeAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HomeAdapter invoke() {
            return new HomeAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.HomeFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 implements oOO0OoO0 {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO0OoO0
        public final void OooO00o(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                C1005T t = (C1005T) item;
                HomeFragment homeFragment = HomeFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ActorId", Integer.valueOf(t.getUserId())), C1976vs.OooO00o("NickName", t.getNickName())};
                FragmentActivity activity = homeFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ActorVodListActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.T");
        }
    }

    public static final /* synthetic */ LsjFragmentHomeBinding OooOOo0(HomeFragment homeFragment) {
        return homeFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0o().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.o00O0O();
        o00oO0o.Oooo00o();
        LsjFragmentHomeBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0OO;
        C1907tw.OooO0Oo(recyclerView, "rv");
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(getContext(), 1);
        viewPagerLayoutManager.OooO0Oo(new OooO0O0());
        C2122zs zsVar = C2122zs.OooO00o;
        CustomViewExtKt.OooO0Oo(recyclerView, viewPagerLayoutManager, OooOo00(), false, 4, null);
        OooO0oO.OooO0o0.Oooo0O0(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0o0.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        ImageView imageView = OooO0oO().OooO0Oo;
        C1907tw.OooO0Oo(imageView, "binding.search");
        C1768q.OooO0O0(imageView, 0L, new OooO(), 1, null);
        OooOo00().Ooooo0o(new OooOO0());
    }

    public final void OooOo0(int i) {
        View Oooo0O0 = OooOo00().Oooo0O0(i, R$id.vod);
        if (Oooo0O0 != null && o000O00.CURRENT_JZVD == null) {
            if (Oooo0O0 != null) {
                ((TikTokPlayer) Oooo0O0).startVideoAfterPreloading();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.comment.video.TikTokPlayer");
        }
    }

    public final HomeAdapter OooOo00() {
        return (HomeAdapter) this.OooO.getValue();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        o000O00.releaseAllVideos();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            o000O00.releaseAllVideos();
        }
    }
}
