package com.cxw.hv_mhsp.p017ui.fragment;

import android.content.Intent;
import android.graphics.Rect;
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
import com.cxw.hv_mhsp.R$id;
import com.cxw.hv_mhsp.R$layout;
import com.cxw.hv_mhsp.adapter.BannerPicAdapter;
import com.cxw.hv_mhsp.adapter.HomeNavStateTwoAdapter;
import com.cxw.hv_mhsp.bean.HomeVodEntity;
import com.cxw.hv_mhsp.bean.NavEntity;
import com.cxw.hv_mhsp.bean.Video;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.cxw.hv_mhsp.p017ui.activity.PlayVideoActivity;
import com.cxw.hv_mhsp.p017ui.activity.TopicDetailActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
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
import com.google.android.exoplayer2.util.animationInterpolatorC1650mr;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment */
/* loaded from: classes5.dex */
public final class HomeNavStateTwoFragment extends BaseFragment<MhSpViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO.OooO0Oo);
    public int OooOO0 = 1;
    public final Map<String, Object> OooOO0O = new LinkedHashMap();
    public NavEntity.Nav OooOO0o;

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<HomeNavStateTwoAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final HomeNavStateTwoAdapter invoke() {
            return new HomeNavStateTwoAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final HomeNavStateTwoFragment OooO00o(int i, NavEntity.Nav nav) {
            C1907tw.OooO0o0(nav, "nav");
            HomeNavStateTwoFragment homeNavStateTwoFragment = new HomeNavStateTwoFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("Nav", nav);
            bundle.putInt("PageIndex", i);
            C2122zs zsVar = C2122zs.OooO00o;
            homeNavStateTwoFragment.setArguments(bundle);
            return homeNavStateTwoFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends HomeVodEntity>> {

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment$OooO0O0$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<HomeVodEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(HomeVodEntity homeVodEntity) {
                C1907tw.OooO0o0(homeVodEntity, "T");
                if (!homeVodEntity.getAds().isEmpty()) {
                    HomeNavStateTwoFragment.this.OooOoO0(homeVodEntity.getAds());
                }
                SmartRefreshLayout smartRefreshLayout = HomeNavStateTwoFragment.OooOOo0(HomeNavStateTwoFragment.this).OooO0OO;
                if (homeVodEntity.getVodlist().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    HomeNavStateTwoFragment.this.OooOo0o().OoooOoo(homeVodEntity.getVodlist());
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    HomeNavStateTwoFragment.this.OooOo0o().OooO0Oo(homeVodEntity.getVodlist());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(HomeVodEntity homeVodEntity) {
                OooO0O0(homeVodEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2914OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2914OooO0O0 OooO0Oo = new C2914OooO0O0();

            public C2914OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<HomeVodEntity> v0Var) {
            HomeNavStateTwoFragment homeNavStateTwoFragment = HomeNavStateTwoFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(homeNavStateTwoFragment, v0Var, new OooO00o(), C2914OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HomeNavStateTwoFragment.this.OooOO0 = 1;
            HomeNavStateTwoFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            HomeNavStateTwoFragment.this.OooOO0++;
            HomeNavStateTwoFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment$OooOO0 */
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
                HomeNavStateTwoFragment homeNavStateTwoFragment = HomeNavStateTwoFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("vodId", Integer.valueOf(((Video) item).getVod_id()))};
                FragmentActivity activity = homeNavStateTwoFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mhsp.bean.Video");
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment$OooOO0O */
    /* loaded from: classes5.dex */
    public static final class OooOO0O<T> implements OnBannerListener<Object> {
        public OooOO0O() {
        }

        @Override // com.youth.banner.listener.OnBannerListener
        public final void OnBannerClick(Object obj, int i) {
            if (obj != null) {
                HomeVodEntity.C1016Ad ad = (HomeVodEntity.C1016Ad) obj;
                if (ad.getAds_state() == 2) {
                    HomeNavStateTwoFragment homeNavStateTwoFragment = HomeNavStateTwoFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("vodId", ad.getAds_url())};
                    FragmentActivity activity = homeNavStateTwoFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, PlayVideoActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                HomeNavStateTwoFragment homeNavStateTwoFragment2 = HomeNavStateTwoFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("id", Integer.valueOf(ad.getAds_id())), C1976vs.OooO00o("title", ad.getAds_name())};
                FragmentActivity activity2 = homeNavStateTwoFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, TopicDetailActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 2));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mhsp.bean.HomeVodEntity.Ad");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(HomeNavStateTwoFragment homeNavStateTwoFragment) {
        return homeNavStateTwoFragment.OooO0oO();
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
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 2), OooOo0o(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mhsp.ui.fragment.HomeNavStateTwoFragment$initView$$inlined$with$lambda$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                rect.top = animationInterpolatorC1650mr.OooO0OO(8.0f);
                if (HomeNavStateTwoFragment.this.OooOo0o().OooOo() == 0) {
                    if (childAdapterPosition % 2 == 0) {
                        rect.right = animationInterpolatorC1650mr.OooO0OO(2.0f);
                    } else {
                        rect.left = animationInterpolatorC1650mr.OooO0OO(2.0f);
                    }
                } else if (childAdapterPosition - 1 == 0) {
                    rect.right = animationInterpolatorC1650mr.OooO0OO(2.0f);
                } else {
                    rect.left = animationInterpolatorC1650mr.OooO0OO(2.0f);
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
        NavEntity.Nav nav = this.OooOO0o;
        if (nav != null) {
            this.OooOO0O.clear();
            this.OooOO0O.put("pageNum", Integer.valueOf(this.OooOO0));
            this.OooOO0O.put("pageSize", 24);
            this.OooOO0O.put("nav_uid", 10291341);
            this.OooOO0O.put("nav_random", Integer.valueOf(nav.getNav_random()));
            this.OooOO0O.put("nav_state", Integer.valueOf(nav.getNav_state()));
            this.OooOO0O.put("nav_cid", Integer.valueOf(nav.getNav_cid()));
            this.OooOO0O.put("nav_pid", Integer.valueOf(nav.getNav_id()));
            a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1660n0.OooO0O0(C1623m.OooO00o(this.OooOO0O)));
            C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …Json())\n                )");
            OooO().OooOOO0(OooO0OO2);
        }
    }

    public final HomeNavStateTwoAdapter OooOo0o() {
        return (HomeNavStateTwoAdapter) this.OooO.getValue();
    }

    public final void OooOoO0(List<HomeVodEntity.C1016Ad> list) {
        if (OooOo0o().OooOo() == 0) {
            LayoutInflater layoutInflater = getLayoutInflater();
            int i = R$layout.banner_layout;
            RecyclerView recyclerView = OooO0oO().OooO0O0;
            C1907tw.OooO0Oo(recyclerView, "binding.rv");
            ViewParent parent = recyclerView.getParent();
            if (parent != null) {
                View inflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
                Banner banner = (Banner) inflate.findViewById(R$id.banner);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    boolean z = true;
                    if (((HomeVodEntity.C1016Ad) obj).getAds_state() == 1) {
                        z = false;
                    }
                    if (z) {
                        arrayList.add(obj);
                    }
                }
                Banner addBannerLifecycleObserver = banner.setAdapter(new BannerPicAdapter(arrayList)).setOnBannerListener(new OooOO0O()).addBannerLifecycleObserver(this);
                C1907tw.OooO0Oo(addBannerLifecycleObserver, "banner.setAdapter(Banner…erLifecycleObserver(this)");
                addBannerLifecycleObserver.setIndicator(new CircleIndicator(getContext()));
                HomeNavStateTwoAdapter OooOo0o = OooOo0o();
                C1907tw.OooO0Oo(inflate, TtmlNode.TAG_HEAD);
                BaseQuickAdapter.OooO0o(OooOo0o, inflate, 0, 0, 6, null);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.OooOO0o = arguments != null ? (NavEntity.Nav) arguments.getParcelable("Nav") : null;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.getInt("PageIndex");
        }
    }
}
