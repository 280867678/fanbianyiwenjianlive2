package com.limit.cache.p342ui.fragment.home.more;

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
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p336d.C5378j;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p336d.C5404x;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.C7145r;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7283c;

/* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreTwoFragment */
/* loaded from: classes.dex */
public final class HomeMoreTwoFragment extends LazyFragment implements AbstractC6204h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5675a f23588f = new C5675a(null);

    /* renamed from: g */
    private View f23589g;

    /* renamed from: h */
    private SmartRefreshLayout f23590h;

    /* renamed from: i */
    private BaseQuickAdapter<Movies, BaseViewHolder> f23591i;

    /* renamed from: j */
    private String f23592j = "";

    /* renamed from: k */
    private int f23593k = 1;

    /* renamed from: l */
    private final int f23594l = 16;

    /* renamed from: m */
    private LoadService<?> f23595m;

    /* renamed from: n */
    private boolean f23596n;

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreTwoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5675a {
        private C5675a() {
        }

        public /* synthetic */ C5675a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final HomeMoreTwoFragment m6469a(String str, Integer num) {
            C7261l.m1863e(str, "id");
            HomeMoreTwoFragment homeMoreTwoFragment = new HomeMoreTwoFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            C7261l.m1865c(num);
            bundle.putInt("pic_type", num.intValue());
            homeMoreTwoFragment.setArguments(bundle);
            return homeMoreTwoFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreTwoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5676b extends AbstractC5471c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5676b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            HomeMoreTwoFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            LoadService loadService;
            List data;
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            SmartRefreshLayout smartRefreshLayout = HomeMoreTwoFragment.this.f23590h;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            SmartRefreshLayout smartRefreshLayout2 = HomeMoreTwoFragment.this.f23590h;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.m5120r();
            }
            SmartRefreshLayout smartRefreshLayout3 = HomeMoreTwoFragment.this.f23590h;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.m5142I(false);
            }
            if (HomeMoreTwoFragment.this.f23593k == 1) {
                BaseQuickAdapter baseQuickAdapter = HomeMoreTwoFragment.this.f23591i;
                if (baseQuickAdapter != null && (data = baseQuickAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = HomeMoreTwoFragment.this.f23595m) == null) {
                    return;
                }
                loadService.showCallback(C5354b.class);
            }
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            List data;
            LoadService loadService;
            SmartRefreshLayout smartRefreshLayout;
            List<Movies> list;
            LoadService loadService2 = HomeMoreTwoFragment.this.f23595m;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            Integer num = null;
            boolean z = true;
            if (HomeMoreTwoFragment.this.f23593k == 1) {
                SmartRefreshLayout smartRefreshLayout2 = HomeMoreTwoFragment.this.f23590h;
                if (smartRefreshLayout2 != null) {
                    smartRefreshLayout2.m5115w();
                }
                SmartRefreshLayout smartRefreshLayout3 = HomeMoreTwoFragment.this.f23590h;
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.m5142I(true);
                }
                BaseQuickAdapter baseQuickAdapter = HomeMoreTwoFragment.this.f23591i;
                if (baseQuickAdapter != null) {
                    baseQuickAdapter.setNewData(listEntity == null ? null : listEntity.getList());
                }
            } else {
                SmartRefreshLayout smartRefreshLayout4 = HomeMoreTwoFragment.this.f23590h;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.m5120r();
                }
                BaseQuickAdapter baseQuickAdapter2 = HomeMoreTwoFragment.this.f23591i;
                if (baseQuickAdapter2 != null) {
                    List<Movies> list2 = listEntity == null ? null : listEntity.getList();
                    C7261l.m1865c(list2);
                    baseQuickAdapter2.addData((Collection) list2);
                }
            }
            if (listEntity != null && (list = listEntity.getList()) != null) {
                num = Integer.valueOf(list.size());
            }
            C7261l.m1865c(num);
            if (num.intValue() < HomeMoreTwoFragment.this.f23594l && (smartRefreshLayout = HomeMoreTwoFragment.this.f23590h) != null) {
                smartRefreshLayout.m5116v();
            }
            BaseQuickAdapter baseQuickAdapter3 = HomeMoreTwoFragment.this.f23591i;
            if (baseQuickAdapter3 == null || (data = baseQuickAdapter3.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = HomeMoreTwoFragment.this.f23595m) == null) {
                return;
            }
            loadService.showCallback(C5353a.class);
        }
    }

    /* renamed from: R */
    private final C7145r m6474R() {
        C5482i.m7101b().m7176S0(this.f23592j, SdkVersion.MINI_VERSION, this.f23593k, this.f23594l).m2454k(C1477v.m20620g(this)).mo2376d(new C5676b(getActivity(), this.f23596n));
        return C7145r.f29143a;
    }

    /* renamed from: S */
    private final void m6473S() {
        AdData m7469a = C5379k.m7469a();
        C5378j.m7481g((XBanner) requireView().findViewById(R.id.banner1), m7469a == null ? null : m7469a.getZ_list_top(), 0, 4, null);
        C5378j.m7481g((XBanner) requireView().findViewById(R.id.banner2), m7469a == null ? null : m7469a.getZ_list_under(), 0, 4, null);
    }

    /* renamed from: T */
    private final void m6472T() {
        this.f23592j = requireArguments().getString("id");
    }

    /* renamed from: U */
    public static final void m6471U(HomeMoreTwoFragment homeMoreTwoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(homeMoreTwoFragment, "this$0");
        MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
        FragmentActivity activity = homeMoreTwoFragment.getActivity();
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = homeMoreTwoFragment.f23591i;
        C7261l.m1865c(baseQuickAdapter2);
        Movies item = baseQuickAdapter2.getItem(i);
        C7261l.m1865c(item);
        c5789a.m6184a(activity, item.getId());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        m6473S();
        View view = this.f23589g;
        C7261l.m1865c(view);
        View findViewById = view.findViewById(R.id.recyclerView);
        C7261l.m1864d(findViewById, "mViewRoot!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        View view2 = this.f23589g;
        C7261l.m1865c(view2);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        this.f23590h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5141J(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23590h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5142I(true);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f23590h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.m5136O(this);
        }
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        recyclerView.setHasFixedSize(true);
        BaseQuickAdapter<Movies, BaseViewHolder> movieAdapterVertical = requireArguments().getInt("pic_type", 0) == 2 ? new MovieAdapterVertical() : new MovieAdapter();
        this.f23591i = movieAdapterVertical;
        movieAdapterVertical.bindToRecyclerView(recyclerView);
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter = this.f23591i;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.openLoadAnimation();
        }
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = this.f23591i;
        if (baseQuickAdapter2 == null) {
            return;
        }
        baseQuickAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.home.more.d
            {
                HomeMoreTwoFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view3, int i) {
                HomeMoreTwoFragment.m6471U(HomeMoreTwoFragment.this, baseQuickAdapter3, view3, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6472T();
        m6474R();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23593k = 1;
        m6474R();
        this.f23596n = false;
        C7786c.m177c().m168l(new C5404x());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        this.f23589g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f23595m = LoadSir.getDefault().register(this.f23589g, this);
        if (!C7786c.m177c().m170j(this)) {
            C7786c.m177c().m164p(this);
        }
        LoadService<?> loadService = this.f23595m;
        if (loadService == null) {
            return null;
        }
        return loadService.getLoadLayout();
    }

    @AbstractC7802m
    public final void onMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        List<Movies> data;
        List<Movies> data2;
        C7261l.m1863e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter = this.f23591i;
        C7283c m1980g = (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) ? null : C7170l.m1980g(data);
        C7261l.m1865c(m1980g);
        int m1820b = m1980g.m1820b();
        int m1819c = m1980g.m1819c();
        if (m1820b <= m1819c) {
            while (true) {
                int i = m1820b + 1;
                BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = this.f23591i;
                Movies movies = (baseQuickAdapter2 == null || (data2 = baseQuickAdapter2.getData()) == null) ? null : data2.get(m1820b);
                if (C7261l.m1867a(movies == null ? null : movies.getId(), id)) {
                    if (movies != null) {
                        movies.setIs_buy(1);
                    }
                    BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter3 = this.f23591i;
                    if (baseQuickAdapter3 != null) {
                        baseQuickAdapter3.notifyItemChanged(m1820b);
                    }
                }
                if (m1820b == m1819c) {
                    return;
                }
                m1820b = i;
            }
        }
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        List<Movies> data;
        C7261l.m1863e(updateUserClearInfoEvent, "e");
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter = this.f23591i;
        C7283c m1980g = (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) ? null : C7170l.m1980g(data);
        C7261l.m1865c(m1980g);
        int m1820b = m1980g.m1820b();
        int m1819c = m1980g.m1819c();
        if (m1820b <= m1819c) {
            while (true) {
                int i = m1820b + 1;
                BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = this.f23591i;
                List<Movies> data2 = baseQuickAdapter2 == null ? null : baseQuickAdapter2.getData();
                C7261l.m1865c(data2);
                Movies movies = data2.get(m1820b);
                if (movies.getIs_buy() == 1) {
                    movies.setIs_buy(0);
                    BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter3 = this.f23591i;
                    if (baseQuickAdapter3 != null) {
                        baseQuickAdapter3.notifyItemChanged(m1820b);
                    }
                }
                if (m1820b == m1819c) {
                    return;
                }
                m1820b = i;
            }
        }
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        this.f23596n = true;
        m6474R();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23593k++;
        this.f23596n = false;
        m6474R();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f23593k = 1;
    }
}
