package com.limit.cache.p343ui.fragment.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.Movies;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.adapter.p335u.C5314l;
import com.limit.cache.bean.Banner;
import com.limit.cache.bean.HomeItemDataEntity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.StarRecommend;
import com.limit.cache.bean.home.HomeItemEntity;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p337d.C5379x;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.fragment.home.p344b.AbstractC5623a;
import com.limit.cache.p343ui.fragment.home.p344b.C5626c;
import com.limit.cache.p343ui.fragment.home.p344b.C5627d;
import com.limit.cache.p343ui.fragment.home.p344b.C5628e;
import com.limit.cache.p343ui.fragment.home.p344b.C5629f;
import com.limit.cache.p343ui.fragment.home.p344b.C5630g;
import com.limit.cache.p343ui.fragment.home.p344b.C5631h;
import com.limit.shortvideo.p348dc.MarqueeDataItem;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.C7118r;
import p423f.p427s.AbstractC7157y;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7244u;
import p423f.p443z.C7256c;

/* renamed from: com.limit.cache.ui.fragment.home.HomeItemFragment */
/* loaded from: classes.dex */
public final class HomeItemFragment extends LazyFragment implements AbstractC6176g, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5620a f21355f = new C5620a(null);

    /* renamed from: g */
    private View f21356g;

    /* renamed from: h */
    private SmartRefreshLayout f21357h;

    /* renamed from: i */
    private C5314l f21358i;

    /* renamed from: j */
    private int f21359j;

    /* renamed from: k */
    private LoadService<?> f21360k;

    /* renamed from: l */
    private boolean f21361l;

    /* renamed from: com.limit.cache.ui.fragment.home.HomeItemFragment$a */
    /* loaded from: classes.dex */
    public static final class C5620a {
        private C5620a() {
        }

        public /* synthetic */ C5620a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final HomeItemFragment mo21312a(int i) {
            HomeItemFragment homeItemFragment = new HomeItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("categoryId", i);
            homeItemFragment.setArguments(bundle);
            return homeItemFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.HomeItemFragment$b */
    /* loaded from: classes.dex */
    public static final class C5621b extends AbstractC5445c<ListEntity<HomeItemEntity>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5621b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            HomeItemFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            SmartRefreshLayout smartRefreshLayout = HomeItemFragment.this.f21357h;
            C7234l.m30615c(smartRefreshLayout);
            smartRefreshLayout.mo22393w();
            SmartRefreshLayout smartRefreshLayout2 = HomeItemFragment.this.f21357h;
            C7234l.m30615c(smartRefreshLayout2);
            smartRefreshLayout2.mo22382r();
            SmartRefreshLayout smartRefreshLayout3 = HomeItemFragment.this.f21357h;
            C7234l.m30615c(smartRefreshLayout3);
            smartRefreshLayout3.mo22350I(false);
            LoadService loadService = HomeItemFragment.this.f21360k;
            C7234l.m30615c(loadService);
            loadService.showCallback(C5329b.class);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<HomeItemEntity> listEntity) {
            LoadService loadService = HomeItemFragment.this.f21360k;
            C7234l.m30615c(loadService);
            loadService.showSuccess();
            SmartRefreshLayout smartRefreshLayout = HomeItemFragment.this.f21357h;
            C7234l.m30615c(smartRefreshLayout);
            smartRefreshLayout.mo22393w();
            SmartRefreshLayout smartRefreshLayout2 = HomeItemFragment.this.f21357h;
            C7234l.m30615c(smartRefreshLayout2);
            smartRefreshLayout2.mo22350I(false);
            C5314l c5314l = HomeItemFragment.this.f21358i;
            C7234l.m30615c(c5314l);
            HomeItemFragment homeItemFragment = HomeItemFragment.this;
            List<HomeItemEntity> list = listEntity == null ? null : listEntity.getList();
            Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.limit.cache.bean.home.HomeItemEntity?>");
            c5314l.mo19351B(homeItemFragment.m25055S(C7244u.m30641b(list)));
        }
    }

    /* renamed from: Q */
    private final Banner m25053Q(HomeItemDataEntity homeItemDataEntity) {
        Banner banner = new Banner();
        banner.setId(Integer.parseInt(homeItemDataEntity.getId()));
        banner.setPic(homeItemDataEntity.getPic());
        banner.setUrl(homeItemDataEntity.getUrl());
        banner.setTitle(homeItemDataEntity.getTitle());
        return banner;
    }

    /* renamed from: R */
    private final Movies m25054R(HomeItemDataEntity homeItemDataEntity) {
        Movies movies = new Movies();
        movies.setId(homeItemDataEntity.getId());
        movies.setCover(homeItemDataEntity.getCover());
        movies.setIs_buy(homeItemDataEntity.is_buy());
        movies.setPrice(homeItemDataEntity.getPrice());
        movies.setTitle(homeItemDataEntity.getTitle());
        movies.setType(homeItemDataEntity.getType());
        movies.setScore(homeItemDataEntity.getScore());
        movies.setDuration(homeItemDataEntity.getDuration());
        movies.setCover_vertical(homeItemDataEntity.getCover_vertical());
        return movies;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0116, code lost:
        r6 = p423f.p427s.C7143l.m30486g(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00af, code lost:
        r4 = p423f.p427s.C7143l.m30486g(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x016a, code lost:
        r6 = p423f.p427s.C7143l.m30486g(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01c2, code lost:
        r4 = p423f.p427s.C7143l.m30486g(r5);
     */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<AbstractC5623a> m25055S(List<HomeItemEntity> list) {
        AbstractC5623a c5629f;
        C7256c m30486g;
        AbstractC5623a c5631h;
        C7256c m30486g2;
        C7256c m30486g3;
        C7256c m30486g4;
        ArrayList arrayList = new ArrayList();
        Iterator<HomeItemEntity> it = list.iterator();
        while (it.hasNext()) {
            HomeItemEntity next = it.next();
            Integer num = null;
            List<HomeItemDataEntity> data = next == null ? null : next.getData();
            if (next != null) {
                num = Integer.valueOf(next.getType());
            }
            boolean z = true;
            if (num != null && num.intValue() == 1) {
                ArrayList arrayList2 = new ArrayList();
                if (data != null) {
                    for (HomeItemDataEntity homeItemDataEntity : data) {
                        C7234l.m30616d(homeItemDataEntity, "item");
                        arrayList2.add(m25053Q(homeItemDataEntity));
                    }
                }
                c5631h = new C5626c(arrayList2);
            } else if (num != null && num.intValue() == 2) {
                ArrayList arrayList3 = new ArrayList();
                if (data != null) {
                    for (HomeItemDataEntity homeItemDataEntity2 : data) {
                        C7234l.m30616d(homeItemDataEntity2, "item");
                        arrayList3.add(m25053Q(homeItemDataEntity2));
                    }
                }
                c5631h = new C5627d(arrayList3);
            } else if (num != null && num.intValue() == 3) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                if (data != null && m30486g4 != null) {
                    Iterator<Integer> it2 = m30486g4.iterator();
                    while (it2.hasNext()) {
                        int mo24980b = ((AbstractC7157y) it2).mo24980b();
                        HomeItemDataEntity homeItemDataEntity3 = data.get(mo24980b);
                        C7234l.m30616d(homeItemDataEntity3, "entityList[i]");
                        Movies m25054R = m25054R(homeItemDataEntity3);
                        if (mo24980b == 0) {
                            arrayList4.add(m25054R);
                        } else {
                            arrayList5.add(m25054R);
                        }
                    }
                }
                int pic_type = next.getPic_type();
                String title = next.getTitle();
                C7234l.m30616d(title, "bean.title");
                c5631h = new C5628e(arrayList4, arrayList5, pic_type, title, next.getId());
            } else {
                if ((num == null || num.intValue() != 4) && (num == null || num.intValue() != 5)) {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList6 = new ArrayList();
                    if (data != null && m30486g != null) {
                        Iterator<Integer> it3 = m30486g.iterator();
                        while (it3.hasNext()) {
                            HomeItemDataEntity homeItemDataEntity4 = data.get(((AbstractC7157y) it3).mo24980b());
                            C7234l.m30616d(homeItemDataEntity4, "entityList[i]");
                            arrayList6.add(m25054R(homeItemDataEntity4));
                        }
                    }
                    int pic_type2 = next.getPic_type();
                    String title2 = next.getTitle();
                    C7234l.m30616d(title2, "bean.title");
                    c5629f = new C5629f(arrayList6, pic_type2, title2, next.getId());
                } else if (num != null && num.intValue() == 6) {
                    ArrayList arrayList7 = new ArrayList();
                    if (data != null && m30486g3 != null) {
                        Iterator<Integer> it4 = m30486g3.iterator();
                        while (it4.hasNext()) {
                            HomeItemDataEntity homeItemDataEntity5 = data.get(((AbstractC7157y) it4).mo24980b());
                            arrayList7.add(new StarRecommend(homeItemDataEntity5.getId(), homeItemDataEntity5.getUname(), homeItemDataEntity5.getAvatar()));
                        }
                    }
                    String title3 = next.getTitle();
                    C7234l.m30616d(title3, "bean.title");
                    c5629f = new C5630g(title3, next.getMx_showmore(), arrayList7);
                } else if (num != null && num.intValue() == 8) {
                    ArrayList arrayList8 = new ArrayList();
                    if (data != null && m30486g2 != null) {
                        Iterator<Integer> it5 = m30486g2.iterator();
                        while (it5.hasNext()) {
                            HomeItemDataEntity homeItemDataEntity6 = data.get(((AbstractC7157y) it5).mo24980b());
                            arrayList8.add(new MarqueeDataItem(homeItemDataEntity6.getId(), homeItemDataEntity6.getMsg(), "", homeItemDataEntity6.getUrl(), 0));
                        }
                    }
                    c5631h = new C5631h(arrayList8);
                }
                arrayList.add(c5629f);
            }
            arrayList.add(c5631h);
        }
        return arrayList;
    }

    /* renamed from: T */
    private final C7118r m25056T() {
        C5456i.m24297b().mo20997J0(this.f21359j).mo24599k(C1459v.m7425g(this)).mo24598d(new C5621b(getActivity(), this.f21361l));
        return C7118r.f26294a;
    }

    /* renamed from: U */
    private final void m25057U() {
        this.f21359j = requireArguments().getInt("categoryId");
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        View view = this.f21356g;
        C7234l.m30615c(view);
        View findViewById = view.findViewById(R.id.recyclerView);
        C7234l.m30616d(findViewById, "mViewRoot!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        View view2 = this.f21356g;
        C7234l.m30615c(view2);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        this.f21357h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo22351J(false);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f21357h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.mo22350I(false);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f21357h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.mo22355N(this);
        }
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f13543b, 1, false));
        recyclerView.setHasFixedSize(true);
        C5314l c5314l = new C5314l(this);
        this.f21358i = c5314l;
        recyclerView.setAdapter(c5314l);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m25057U();
        m25056T();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        m25056T();
        this.f21361l = false;
        C7759c.m32683c().mo26425l(new C5379x());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        this.f21356g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f21356g, this);
        this.f21360k = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        this.f21361l = true;
        m25056T();
    }
}
