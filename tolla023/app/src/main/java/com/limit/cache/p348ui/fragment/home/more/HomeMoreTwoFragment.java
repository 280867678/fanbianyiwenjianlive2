package com.limit.cache.p348ui.fragment.home.more;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.adapter.MovieAdapterVertical;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MovieBuyEvent;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p341d.C5466c0;
import com.limit.cache.p341d.C5478k;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7626c;

/* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreTwoFragment */
/* loaded from: classes.dex */
public final class HomeMoreTwoFragment extends LazyFragment implements AbstractC6546h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5877a f24060f = new C5877a(null);

    /* renamed from: g */
    private View f24061g;

    /* renamed from: h */
    private SmartRefreshLayout f24062h;

    /* renamed from: i */
    private BaseQuickAdapter<Movies, BaseViewHolder> f24063i;

    /* renamed from: j */
    private String f24064j = "";

    /* renamed from: k */
    private int f24065k = 1;

    /* renamed from: l */
    private final int f24066l = 16;

    /* renamed from: m */
    private LoadService<?> f24067m;

    /* renamed from: n */
    private boolean f24068n;

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreTwoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5877a {
        private C5877a() {
        }

        public /* synthetic */ C5877a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final HomeMoreTwoFragment m6956a(String str, Integer num) {
            C7603l.m1980e(str, "id");
            HomeMoreTwoFragment homeMoreTwoFragment = new HomeMoreTwoFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            C7603l.m1982c(num);
            bundle.putInt("pic_type", num.intValue());
            homeMoreTwoFragment.setArguments(bundle);
            return homeMoreTwoFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreTwoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5878b extends AbstractC5583c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5878b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            HomeMoreTwoFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            LoadService loadService;
            List data;
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            SmartRefreshLayout smartRefreshLayout = HomeMoreTwoFragment.this.f24062h;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            SmartRefreshLayout smartRefreshLayout2 = HomeMoreTwoFragment.this.f24062h;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5247r();
            }
            SmartRefreshLayout smartRefreshLayout3 = HomeMoreTwoFragment.this.f24062h;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.m5269I(false);
            }
            if (HomeMoreTwoFragment.this.f24065k == 1) {
                BaseQuickAdapter baseQuickAdapter = HomeMoreTwoFragment.this.f24063i;
                if (baseQuickAdapter != null && (data = baseQuickAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = HomeMoreTwoFragment.this.f24067m) == null) {
                    return;
                }
                loadService.showCallback(C5447b.class);
            }
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            List data;
            LoadService loadService;
            SmartRefreshLayout smartRefreshLayout;
            List<Movies> list;
            LoadService loadService2 = HomeMoreTwoFragment.this.f24067m;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            Integer num = null;
            boolean z = true;
            if (HomeMoreTwoFragment.this.f24065k == 1) {
                SmartRefreshLayout smartRefreshLayout2 = HomeMoreTwoFragment.this.f24062h;
                if (smartRefreshLayout2 != null) {
                    smartRefreshLayout2.m5242w();
                }
                SmartRefreshLayout smartRefreshLayout3 = HomeMoreTwoFragment.this.f24062h;
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.m5269I(true);
                }
                BaseQuickAdapter baseQuickAdapter = HomeMoreTwoFragment.this.f24063i;
                if (baseQuickAdapter != null) {
                    baseQuickAdapter.setNewData(listEntity == null ? null : listEntity.getList());
                }
            } else {
                SmartRefreshLayout smartRefreshLayout4 = HomeMoreTwoFragment.this.f24062h;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.m5247r();
                }
                BaseQuickAdapter baseQuickAdapter2 = HomeMoreTwoFragment.this.f24063i;
                if (baseQuickAdapter2 != null) {
                    List<Movies> list2 = listEntity == null ? null : listEntity.getList();
                    C7603l.m1982c(list2);
                    baseQuickAdapter2.addData((Collection) list2);
                }
            }
            if (listEntity != null && (list = listEntity.getList()) != null) {
                num = Integer.valueOf(list.size());
            }
            C7603l.m1982c(num);
            if (num.intValue() < HomeMoreTwoFragment.this.f24066l && (smartRefreshLayout = HomeMoreTwoFragment.this.f24062h) != null) {
                smartRefreshLayout.m5243v();
            }
            BaseQuickAdapter baseQuickAdapter3 = HomeMoreTwoFragment.this.f24063i;
            if (baseQuickAdapter3 == null || (data = baseQuickAdapter3.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = HomeMoreTwoFragment.this.f24067m) == null) {
                return;
            }
            loadService.showCallback(C5446a.class);
        }
    }

    /* renamed from: W */
    private final C7487r m6961W() {
        C5594i.m7839b().m7875p1(this.f24064j, SdkVersion.MINI_VERSION, this.f24065k, this.f24066l).m2583k(C1493w.m21633g(this)).mo2505d(new C5878b(getActivity(), this.f24068n));
        return C7487r.f29901a;
    }

    /* renamed from: X */
    private final void m6960X() {
        AdData m8261a = C5479l.m8261a();
        C5478k.m8280g((XBanner) requireView().findViewById(R.id.banner1), m8261a == null ? null : m8261a.getZ_list_top(), 0, 4, null);
        C5478k.m8280g((XBanner) requireView().findViewById(R.id.banner2), m8261a == null ? null : m8261a.getZ_list_under(), 0, 4, null);
    }

    /* renamed from: Y */
    private final void m6959Y() {
        this.f24064j = requireArguments().getString("id");
    }

    /* renamed from: Z */
    public static final void m6958Z(HomeMoreTwoFragment homeMoreTwoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(homeMoreTwoFragment, "this$0");
        MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
        FragmentActivity activity = homeMoreTwoFragment.getActivity();
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = homeMoreTwoFragment.f24063i;
        C7603l.m1982c(baseQuickAdapter2);
        Movies item = baseQuickAdapter2.getItem(i);
        C7603l.m1982c(item);
        c6067a.m6491a(activity, item.getId());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        m6960X();
        View view = this.f24061g;
        C7603l.m1982c(view);
        View findViewById = view.findViewById(R.id.recyclerView);
        C7603l.m1981d(findViewById, "mViewRoot!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        View view2 = this.f24061g;
        C7603l.m1982c(view2);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        this.f24062h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5268J(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f24062h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5269I(true);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f24062h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.m5263O(this);
        }
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        recyclerView.setHasFixedSize(true);
        BaseQuickAdapter<Movies, BaseViewHolder> movieAdapterVertical = requireArguments().getInt("pic_type", 0) == 2 ? new MovieAdapterVertical() : new MovieAdapter();
        this.f24063i = movieAdapterVertical;
        movieAdapterVertical.bindToRecyclerView(recyclerView);
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter = this.f24063i;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.openLoadAnimation();
        }
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = this.f24063i;
        if (baseQuickAdapter2 == null) {
            return;
        }
        baseQuickAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.home.more.d
            {
                HomeMoreTwoFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view3, int i) {
                HomeMoreTwoFragment.m6958Z(HomeMoreTwoFragment.this, baseQuickAdapter3, view3, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m6959Y();
        m6961W();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24065k++;
        this.f24068n = false;
        m6961W();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f24061g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f24067m = LoadSir.getDefault().register(this.f24061g, this);
        if (!C8162c.m177c().m170j(this)) {
            C8162c.m177c().m164p(this);
        }
        LoadService<?> loadService = this.f24067m;
        if (loadService == null) {
            return null;
        }
        return loadService.getLoadLayout();
    }

    @AbstractC8178m
    public final void onMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        List<Movies> data;
        List<Movies> data2;
        C7603l.m1980e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter = this.f24063i;
        C7626c m2099h = (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) ? null : C7512l.m2099h(data);
        C7603l.m1982c(m2099h);
        int m1937b = m2099h.m1937b();
        int m1936c = m2099h.m1936c();
        if (m1937b <= m1936c) {
            while (true) {
                int i = m1937b + 1;
                BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = this.f24063i;
                Movies movies = (baseQuickAdapter2 == null || (data2 = baseQuickAdapter2.getData()) == null) ? null : data2.get(m1937b);
                if (C7603l.m1984a(movies == null ? null : movies.getId(), id)) {
                    if (movies != null) {
                        movies.setIs_buy(1);
                    }
                    BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter3 = this.f24063i;
                    if (baseQuickAdapter3 != null) {
                        baseQuickAdapter3.notifyItemChanged(m1937b);
                    }
                }
                if (m1937b == m1936c) {
                    return;
                }
                m1937b = i;
            }
        }
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        List<Movies> data;
        C7603l.m1980e(updateUserClearInfoEvent, "e");
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter = this.f24063i;
        C7626c m2099h = (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) ? null : C7512l.m2099h(data);
        C7603l.m1982c(m2099h);
        int m1937b = m2099h.m1937b();
        int m1936c = m2099h.m1936c();
        if (m1937b <= m1936c) {
            while (true) {
                int i = m1937b + 1;
                BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = this.f24063i;
                List<Movies> data2 = baseQuickAdapter2 == null ? null : baseQuickAdapter2.getData();
                C7603l.m1982c(data2);
                Movies movies = data2.get(m1937b);
                if (movies.getIs_buy() == 1) {
                    movies.setIs_buy(0);
                    BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter3 = this.f24063i;
                    if (baseQuickAdapter3 != null) {
                        baseQuickAdapter3.notifyItemChanged(m1937b);
                    }
                }
                if (m1937b == m1936c) {
                    return;
                }
                m1937b = i;
            }
        }
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        this.f24068n = true;
        m6961W();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24065k = 1;
        m6961W();
        this.f24068n = false;
        C8162c.m177c().m168l(new C5466c0());
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f24065k = 1;
    }
}
