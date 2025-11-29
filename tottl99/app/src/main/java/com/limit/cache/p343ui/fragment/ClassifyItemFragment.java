package com.limit.cache.p343ui.fragment;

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
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AdDataItem;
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
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.C7118r;
import p423f.p426c0.C7095p;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7256c;

/* renamed from: com.limit.cache.ui.fragment.ClassifyItemFragment */
/* loaded from: classes.dex */
public final class ClassifyItemFragment extends LazyFragment implements AbstractC6177h, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5535a f21082f = new C5535a(null);

    /* renamed from: g */
    private View f21083g;

    /* renamed from: h */
    private SmartRefreshLayout f21084h;

    /* renamed from: i */
    private MovieAdapter f21085i;

    /* renamed from: l */
    private int f21088l;

    /* renamed from: o */
    private LoadService<?> f21091o;

    /* renamed from: p */
    private boolean f21092p;

    /* renamed from: j */
    private String f21086j = "";

    /* renamed from: k */
    private int f21087k = 2;

    /* renamed from: m */
    private int f21089m = 1;

    /* renamed from: n */
    private final int f21090n = 16;

    /* renamed from: com.limit.cache.ui.fragment.ClassifyItemFragment$a */
    /* loaded from: classes.dex */
    public static final class C5535a {
        private C5535a() {
        }

        public /* synthetic */ C5535a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final ClassifyItemFragment mo21206a(int i, String str, int i2) {
            ClassifyItemFragment classifyItemFragment = new ClassifyItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("subCategoryId", i);
            bundle.putInt("typeId", i2);
            bundle.putString("categoryId", str);
            classifyItemFragment.setArguments(bundle);
            return classifyItemFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.ClassifyItemFragment$b */
    /* loaded from: classes.dex */
    public static final class C5536b extends AbstractC5445c<ListEntity<Movies>> {
        C5536b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            LoadService loadService;
            List<Movies> data;
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            SmartRefreshLayout smartRefreshLayout = ClassifyItemFragment.this.f21084h;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            SmartRefreshLayout smartRefreshLayout2 = ClassifyItemFragment.this.f21084h;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.mo22382r();
            }
            SmartRefreshLayout smartRefreshLayout3 = ClassifyItemFragment.this.f21084h;
            boolean z = false;
            if (smartRefreshLayout3 != null) {
                smartRefreshLayout3.mo22350I(false);
            }
            if (ClassifyItemFragment.this.f21089m == 1) {
                MovieAdapter movieAdapter = ClassifyItemFragment.this.f21085i;
                if (movieAdapter != null && (data = movieAdapter.getData()) != null && data.isEmpty()) {
                    z = true;
                }
                if (!z || (loadService = ClassifyItemFragment.this.f21091o) == null) {
                    return;
                }
                loadService.showCallback(C5329b.class);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            List<Movies> data;
            LoadService loadService;
            SmartRefreshLayout smartRefreshLayout;
            List<Movies> list;
            LoadService loadService2 = ClassifyItemFragment.this.f21091o;
            if (loadService2 != null) {
                loadService2.showSuccess();
            }
            Integer num = null;
            boolean z = true;
            if (ClassifyItemFragment.this.f21089m == 1) {
                SmartRefreshLayout smartRefreshLayout2 = ClassifyItemFragment.this.f21084h;
                if (smartRefreshLayout2 != null) {
                    smartRefreshLayout2.mo22393w();
                }
                SmartRefreshLayout smartRefreshLayout3 = ClassifyItemFragment.this.f21084h;
                if (smartRefreshLayout3 != null) {
                    smartRefreshLayout3.mo22350I(true);
                }
                MovieAdapter movieAdapter = ClassifyItemFragment.this.f21085i;
                if (movieAdapter != null) {
                    movieAdapter.setNewData(listEntity == null ? null : listEntity.getList());
                }
            } else {
                SmartRefreshLayout smartRefreshLayout4 = ClassifyItemFragment.this.f21084h;
                if (smartRefreshLayout4 != null) {
                    smartRefreshLayout4.mo22382r();
                }
                MovieAdapter movieAdapter2 = ClassifyItemFragment.this.f21085i;
                if (movieAdapter2 != null) {
                    List<Movies> list2 = listEntity == null ? null : listEntity.getList();
                    C7234l.m30615c(list2);
                    movieAdapter2.addData((Collection) list2);
                }
            }
            if (listEntity != null && (list = listEntity.getList()) != null) {
                num = Integer.valueOf(list.size());
            }
            C7234l.m30615c(num);
            if (num.intValue() < ClassifyItemFragment.this.f21090n && (smartRefreshLayout = ClassifyItemFragment.this.f21084h) != null) {
                smartRefreshLayout.mo22392v();
            }
            MovieAdapter movieAdapter3 = ClassifyItemFragment.this.f21085i;
            if (movieAdapter3 == null || (data = movieAdapter3.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = ClassifyItemFragment.this.f21091o) == null) {
                return;
            }
            loadService.showCallback(C5328a.class);
        }
    }

    /* renamed from: R */
    private final C7118r m24555R() {
        C5456i.m24297b().mo21053o0(this.f21086j, this.f21088l + "", this.f21087k + "", "", this.f21089m, this.f21090n).mo24599k(C1459v.m7425g(this)).mo24598d(new C5536b(getActivity(), this.f21092p));
        return C7118r.f26294a;
    }

    /* renamed from: S */
    private final void m24556S(View view) {
        AdData m23863a = C5354k.m23863a();
        C5353j.m23855g((XBanner) view.findViewById(R$id.banner), m24561X(m23863a == null ? null : m23863a.getZ_top()), 0, 4, null);
        View view2 = getView();
        C5353j.m23855g((XBanner) (view2 == null ? null : view2.findViewById(R$id.banner2)), m24561X(m23863a == null ? null : m23863a.getZ_under()), 0, 4, null);
    }

    /* renamed from: T */
    private final void m24557T() {
        this.f21087k = requireArguments().getInt("subCategoryId");
        this.f21086j = requireArguments().getString("categoryId");
        this.f21088l = requireArguments().getInt("typeId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public static final void m24558U(ClassifyItemFragment classifyItemFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(classifyItemFragment, "this$0");
        MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
        FragmentActivity activity = classifyItemFragment.getActivity();
        MovieAdapter movieAdapter = classifyItemFragment.f21085i;
        C7234l.m30615c(movieAdapter);
        Movies item = movieAdapter.getItem(i);
        C7234l.m30615c(item);
        c5763a.mo21475a(activity, item.getId());
    }

    /* renamed from: W */
    private final void m24560W() {
        List<Movies> data;
        MovieAdapter movieAdapter = this.f21085i;
        C7256c m30486g = (movieAdapter == null || (data = movieAdapter.getData()) == null) ? null : C7143l.m30486g(data);
        C7234l.m30615c(m30486g);
        int mo25046b = m30486g.mo25046b();
        int mo25047c = m30486g.mo25047c();
        if (mo25046b <= mo25047c) {
            while (true) {
                int i = mo25046b + 1;
                MovieAdapter movieAdapter2 = this.f21085i;
                List<Movies> data2 = movieAdapter2 == null ? null : movieAdapter2.getData();
                C7234l.m30615c(data2);
                Movies movies = data2.get(mo25046b);
                if (movies.getIs_buy() == 1) {
                    movies.setIs_buy(0);
                    MovieAdapter movieAdapter3 = this.f21085i;
                    if (movieAdapter3 != null) {
                        movieAdapter3.notifyItemChanged(mo25046b);
                    }
                }
                if (mo25046b == mo25047c) {
                    return;
                }
                mo25046b = i;
            }
        }
    }

    /* renamed from: X */
    private final List<AdDataItem> m24561X(List<AdDataItem> list) {
        boolean z;
        boolean m30315m;
        boolean m30315m2;
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (AdDataItem adDataItem : list) {
            if (!ApplicationC5319b.f20658h.mo12206i()) {
                m30315m2 = C7095p.m30315m("4", adDataItem.getRestriction(), true);
                if (m30315m2) {
                    z = true;
                    m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, adDataItem.getRestriction(), true);
                    if (!m30315m || z) {
                        arrayList.add(adDataItem);
                    }
                }
            }
            z = false;
            m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, adDataItem.getRestriction(), true);
            if (!m30315m) {
            }
            arrayList.add(adDataItem);
        }
        return arrayList;
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        View view = this.f21083g;
        C7234l.m30615c(view);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.mRefresh);
        this.f21084h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo22351J(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f21084h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.mo22350I(true);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f21084h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.mo22356O(this);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        View view2 = getView();
        ((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.recyclerView))).setLayoutManager(gridLayoutManager);
        View view3 = getView();
        ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).setHasFixedSize(true);
        MovieAdapter movieAdapter = new MovieAdapter();
        this.f21085i = movieAdapter;
        if (movieAdapter != null) {
            View view4 = getView();
            movieAdapter.bindToRecyclerView((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView)));
        }
        MovieAdapter movieAdapter2 = this.f21085i;
        if (movieAdapter2 != null) {
            movieAdapter2.openLoadAnimation();
        }
        View inflate = LayoutInflater.from(requireContext()).inflate(R.layout.list_top_banner, (ViewGroup) null);
        C7234l.m30616d(inflate, "headerView");
        m24556S(inflate);
        MovieAdapter movieAdapter3 = this.f21085i;
        if (movieAdapter3 != null) {
            movieAdapter3.addHeaderView(inflate);
        }
        MovieAdapter movieAdapter4 = this.f21085i;
        if (movieAdapter4 == null) {
            return;
        }
        movieAdapter4.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view5, int i) {
                ClassifyItemFragment.m24558U(ClassifyItemFragment.this, baseQuickAdapter, view5, i);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m24557T();
        m24555R();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21089m = 1;
        m24555R();
        this.f21092p = false;
        C7759c.m32683c().mo26425l(new C5379x());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        this.f21083g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f21091o = LoadSir.getDefault().register(this.f21083g, this);
        if (!C7759c.m32683c().mo26424j(this)) {
            C7759c.m32683c().mo26426p(this);
        }
        LoadService<?> loadService = this.f21091o;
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
        MovieAdapter movieAdapter = this.f21085i;
        C7256c m30486g = (movieAdapter == null || (data = movieAdapter.getData()) == null) ? null : C7143l.m30486g(data);
        C7234l.m30615c(m30486g);
        int mo25046b = m30486g.mo25046b();
        int mo25047c = m30486g.mo25047c();
        if (mo25046b <= mo25047c) {
            while (true) {
                int i = mo25046b + 1;
                MovieAdapter movieAdapter2 = this.f21085i;
                Movies movies = (movieAdapter2 == null || (data2 = movieAdapter2.getData()) == null) ? null : data2.get(mo25046b);
                if (C7234l.m30613a(movies == null ? null : movies.getId(), id)) {
                    if (movies != null) {
                        movies.setIs_buy(1);
                    }
                    MovieAdapter movieAdapter3 = this.f21085i;
                    if (movieAdapter3 != null) {
                        movieAdapter3.notifyItemChanged(mo25046b);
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
        C7234l.m30617e(updateUserClearInfoEvent, "e");
        m24560W();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7234l.m30617e(updateUserLocalDataEvent, "e");
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m24560W();
        } else {
            this.f21089m = 1;
        }
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        this.f21092p = true;
        m24555R();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21089m++;
        this.f21092p = false;
        m24555R();
    }
}
