package com.limit.cache.p343ui.fragment.home.more;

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
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p337d.C5353j;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p337d.C5379x;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.C7118r;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7256c;

/* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreTwoFragment */
/* loaded from: classes.dex */
public final class HomeMoreTwoFragment extends LazyFragment implements AbstractC6177h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5649a f21436f = new C5649a(null);

    /* renamed from: g */
    private View f21437g;

    /* renamed from: h */
    private SmartRefreshLayout f21438h;

    /* renamed from: i */
    private BaseQuickAdapter<Movies, BaseViewHolder> f21439i;

    /* renamed from: j */
    private String f21440j = "";

    /* renamed from: k */
    private int f21441k = 1;

    /* renamed from: l */
    private final int f21442l = 16;

    /* renamed from: m */
    private LoadService<?> f21443m;

    /* renamed from: n */
    private boolean f21444n;

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreTwoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5649a {
        private C5649a() {
        }

        public /* synthetic */ C5649a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final HomeMoreTwoFragment mo21358a(String str, Integer num) {
            C7234l.m30617e(str, "id");
            HomeMoreTwoFragment homeMoreTwoFragment = new HomeMoreTwoFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            C7234l.m30615c(num);
            bundle.putInt("pic_type", num.intValue());
            homeMoreTwoFragment.setArguments(bundle);
            return homeMoreTwoFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreTwoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5650b extends AbstractC5445c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5650b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            HomeMoreTwoFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            LoadService loadService;
            List data;
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            SmartRefreshLayout smartRefreshLayout = HomeMoreTwoFragment.this.f21438h;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            SmartRefreshLayout smartRefreshLayout2 = HomeMoreTwoFragment.this.f21438h;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.mo22382r();
            }
            SmartRefreshLayout smartRefreshLayout3 = HomeMoreTwoFragment.this.f21438h;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.mo22350I(false);
            }
            if (HomeMoreTwoFragment.this.f21441k == 1) {
                BaseQuickAdapter baseQuickAdapter = HomeMoreTwoFragment.this.f21439i;
                if (baseQuickAdapter != null && (data = baseQuickAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = HomeMoreTwoFragment.this.f21443m) == null) {
                    return;
                }
                loadService.showCallback(C5329b.class);
            }
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            List data;
            LoadService loadService;
            SmartRefreshLayout smartRefreshLayout;
            List<Movies> list;
            LoadService loadService2 = HomeMoreTwoFragment.this.f21443m;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            Integer num = null;
            boolean z = true;
            if (HomeMoreTwoFragment.this.f21441k == 1) {
                SmartRefreshLayout smartRefreshLayout2 = HomeMoreTwoFragment.this.f21438h;
                if (smartRefreshLayout2 != null) {
                    smartRefreshLayout2.mo22393w();
                }
                SmartRefreshLayout smartRefreshLayout3 = HomeMoreTwoFragment.this.f21438h;
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.mo22350I(true);
                }
                BaseQuickAdapter baseQuickAdapter = HomeMoreTwoFragment.this.f21439i;
                if (baseQuickAdapter != null) {
                    baseQuickAdapter.setNewData(listEntity == null ? null : listEntity.getList());
                }
            } else {
                SmartRefreshLayout smartRefreshLayout4 = HomeMoreTwoFragment.this.f21438h;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.mo22382r();
                }
                BaseQuickAdapter baseQuickAdapter2 = HomeMoreTwoFragment.this.f21439i;
                if (baseQuickAdapter2 != null) {
                    List<Movies> list2 = listEntity == null ? null : listEntity.getList();
                    C7234l.m30615c(list2);
                    baseQuickAdapter2.addData((Collection) list2);
                }
            }
            if (listEntity != null && (list = listEntity.getList()) != null) {
                num = Integer.valueOf(list.size());
            }
            C7234l.m30615c(num);
            if (num.intValue() < HomeMoreTwoFragment.this.f21442l && (smartRefreshLayout = HomeMoreTwoFragment.this.f21438h) != null) {
                smartRefreshLayout.mo22392v();
            }
            BaseQuickAdapter baseQuickAdapter3 = HomeMoreTwoFragment.this.f21439i;
            if (baseQuickAdapter3 == null || (data = baseQuickAdapter3.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = HomeMoreTwoFragment.this.f21443m) == null) {
                return;
            }
            loadService.showCallback(C5328a.class);
        }
    }

    /* renamed from: R */
    private final C7118r m25152R() {
        C5456i.m24297b().mo21015S0(this.f21440j, SdkVersion.MINI_VERSION, this.f21441k, this.f21442l).mo24599k(C1459v.m7425g(this)).mo24598d(new C5650b(getActivity(), this.f21444n));
        return C7118r.f26294a;
    }

    /* renamed from: S */
    private final void m25153S() {
        AdData m23863a = C5354k.m23863a();
        C5353j.m23855g((XBanner) requireView().findViewById(R.id.banner1), m23863a == null ? null : m23863a.getZ_list_top(), 0, 4, null);
        C5353j.m23855g((XBanner) requireView().findViewById(R.id.banner2), m23863a == null ? null : m23863a.getZ_list_under(), 0, 4, null);
    }

    /* renamed from: T */
    private final void m25154T() {
        this.f21440j = requireArguments().getString("id");
    }

    /* renamed from: U */
    public static final void m25155U(HomeMoreTwoFragment homeMoreTwoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(homeMoreTwoFragment, "this$0");
        MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
        FragmentActivity activity = homeMoreTwoFragment.getActivity();
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = homeMoreTwoFragment.f21439i;
        C7234l.m30615c(baseQuickAdapter2);
        Movies item = baseQuickAdapter2.getItem(i);
        C7234l.m30615c(item);
        c5763a.mo21475a(activity, item.getId());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        m25153S();
        View view = this.f21437g;
        C7234l.m30615c(view);
        View findViewById = view.findViewById(R.id.recyclerView);
        C7234l.m30616d(findViewById, "mViewRoot!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        View view2 = this.f21437g;
        C7234l.m30615c(view2);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        this.f21438h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo22351J(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f21438h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.mo22350I(true);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f21438h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.mo22356O(this);
        }
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        recyclerView.setHasFixedSize(true);
        BaseQuickAdapter<Movies, BaseViewHolder> movieAdapterVertical = requireArguments().getInt("pic_type", 0) == 2 ? new MovieAdapterVertical() : new MovieAdapter();
        this.f21439i = movieAdapterVertical;
        movieAdapterVertical.bindToRecyclerView(recyclerView);
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter = this.f21439i;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.openLoadAnimation();
        }
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = this.f21439i;
        if (baseQuickAdapter2 == null) {
            return;
        }
        baseQuickAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.home.more.d
            {
                HomeMoreTwoFragment.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter3, View view3, int i) {
                HomeMoreTwoFragment.m25155U(HomeMoreTwoFragment.this, baseQuickAdapter3, view3, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m25154T();
        m25152R();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21441k = 1;
        m25152R();
        this.f21444n = false;
        C7759c.m32683c().mo26425l(new C5379x());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        this.f21437g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f21443m = LoadSir.getDefault().register(this.f21437g, this);
        if (!C7759c.m32683c().mo26424j(this)) {
            C7759c.m32683c().mo26426p(this);
        }
        LoadService<?> loadService = this.f21443m;
        if (loadService == null) {
            return null;
        }
        return loadService.getLoadLayout();
    }

    @AbstractC7775m
    public final void onMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        List<Movies> data;
        List<Movies> data2;
        C7234l.m30617e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter = this.f21439i;
        C7256c m30486g = (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) ? null : C7143l.m30486g(data);
        C7234l.m30615c(m30486g);
        int mo25046b = m30486g.mo25046b();
        int mo25047c = m30486g.mo25047c();
        if (mo25046b <= mo25047c) {
            while (true) {
                int i = mo25046b + 1;
                BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = this.f21439i;
                Movies movies = (baseQuickAdapter2 == null || (data2 = baseQuickAdapter2.getData()) == null) ? null : data2.get(mo25046b);
                if (C7234l.m30613a(movies == null ? null : movies.getId(), id)) {
                    if (movies != null) {
                        movies.setIs_buy(1);
                    }
                    BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter3 = this.f21439i;
                    if (baseQuickAdapter3 != null) {
                        baseQuickAdapter3.notifyItemChanged(mo25046b);
                    }
                }
                if (mo25046b == mo25047c) {
                    return;
                }
                mo25046b = i;
            }
        }
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserClearInfoEvent updateUserClearInfoEvent) {
        List<Movies> data;
        C7234l.m30617e(updateUserClearInfoEvent, "e");
        BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter = this.f21439i;
        C7256c m30486g = (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) ? null : C7143l.m30486g(data);
        C7234l.m30615c(m30486g);
        int mo25046b = m30486g.mo25046b();
        int mo25047c = m30486g.mo25047c();
        if (mo25046b <= mo25047c) {
            while (true) {
                int i = mo25046b + 1;
                BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter2 = this.f21439i;
                List<Movies> data2 = baseQuickAdapter2 == null ? null : baseQuickAdapter2.getData();
                C7234l.m30615c(data2);
                Movies movies = data2.get(mo25046b);
                if (movies.getIs_buy() == 1) {
                    movies.setIs_buy(0);
                    BaseQuickAdapter<Movies, BaseViewHolder> baseQuickAdapter3 = this.f21439i;
                    if (baseQuickAdapter3 != null) {
                        baseQuickAdapter3.notifyItemChanged(mo25046b);
                    }
                }
                if (mo25046b == mo25047c) {
                    return;
                }
                mo25046b = i;
            }
        }
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        this.f21444n = true;
        m25152R();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21441k++;
        this.f21444n = false;
        m25152R();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f21441k = 1;
    }
}
