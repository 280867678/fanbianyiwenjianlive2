package com.limit.cache.p342ui.fragment.home;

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
import com.limit.cache.adapter.p334u.C5339l;
import com.limit.cache.bean.Banner;
import com.limit.cache.bean.HomeItemDataEntity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.StarRecommend;
import com.limit.cache.bean.home.HomeItemEntity;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p336d.C5404x;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.fragment.home.p343b.AbstractC5649a;
import com.limit.cache.p342ui.fragment.home.p343b.C5652c;
import com.limit.cache.p342ui.fragment.home.p343b.C5653d;
import com.limit.cache.p342ui.fragment.home.p343b.C5654e;
import com.limit.cache.p342ui.fragment.home.p343b.C5655f;
import com.limit.cache.p342ui.fragment.home.p343b.C5656g;
import com.limit.cache.p342ui.fragment.home.p343b.C5657h;
import com.limit.shortvideo.p347dc.MarqueeDataItem;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import com.umeng.analytics.pro.C6475am;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.C7145r;
import p421f.p425s.AbstractC7184y;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7271u;
import p421f.p441z.C7283c;

/* renamed from: com.limit.cache.ui.fragment.home.HomeItemFragment */
/* loaded from: classes.dex */
public final class HomeItemFragment extends LazyFragment implements AbstractC6203g, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5646a f23507f = new C5646a(null);

    /* renamed from: g */
    private View f23508g;

    /* renamed from: h */
    private SmartRefreshLayout f23509h;

    /* renamed from: i */
    private C5339l f23510i;

    /* renamed from: j */
    private int f23511j;

    /* renamed from: k */
    private LoadService<?> f23512k;

    /* renamed from: l */
    private boolean f23513l;

    /* renamed from: com.limit.cache.ui.fragment.home.HomeItemFragment$a */
    /* loaded from: classes.dex */
    public static final class C5646a {
        private C5646a() {
        }

        public /* synthetic */ C5646a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final HomeItemFragment m6540a(int i) {
            HomeItemFragment homeItemFragment = new HomeItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("categoryId", i);
            homeItemFragment.setArguments(bundle);
            return homeItemFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.HomeItemFragment$b */
    /* loaded from: classes.dex */
    public static final class C5647b extends AbstractC5471c<ListEntity<HomeItemEntity>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5647b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            HomeItemFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            SmartRefreshLayout smartRefreshLayout = HomeItemFragment.this.f23509h;
            C7261l.m1865c(smartRefreshLayout);
            smartRefreshLayout.m5115w();
            SmartRefreshLayout smartRefreshLayout2 = HomeItemFragment.this.f23509h;
            C7261l.m1865c(smartRefreshLayout2);
            smartRefreshLayout2.m5120r();
            SmartRefreshLayout smartRefreshLayout3 = HomeItemFragment.this.f23509h;
            C7261l.m1865c(smartRefreshLayout3);
            smartRefreshLayout3.m5142I(false);
            LoadService loadService = HomeItemFragment.this.f23512k;
            C7261l.m1865c(loadService);
            loadService.showCallback(C5354b.class);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<HomeItemEntity> listEntity) {
            LoadService loadService = HomeItemFragment.this.f23512k;
            C7261l.m1865c(loadService);
            loadService.showSuccess();
            SmartRefreshLayout smartRefreshLayout = HomeItemFragment.this.f23509h;
            C7261l.m1865c(smartRefreshLayout);
            smartRefreshLayout.m5115w();
            SmartRefreshLayout smartRefreshLayout2 = HomeItemFragment.this.f23509h;
            C7261l.m1865c(smartRefreshLayout2);
            smartRefreshLayout2.m5142I(false);
            C5339l c5339l = HomeItemFragment.this.f23510i;
            C7261l.m1865c(c5339l);
            HomeItemFragment homeItemFragment = HomeItemFragment.this;
            List<HomeItemEntity> list = listEntity == null ? null : listEntity.getList();
            Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.limit.cache.bean.home.HomeItemEntity?>");
            c5339l.m7706B(homeItemFragment.m6543S(C7271u.m1839b(list)));
        }
    }

    /* renamed from: Q */
    private final Banner m6545Q(HomeItemDataEntity homeItemDataEntity) {
        Banner banner = new Banner();
        banner.setId(Integer.parseInt(homeItemDataEntity.getId()));
        banner.setPic(homeItemDataEntity.getPic());
        banner.setUrl(homeItemDataEntity.getUrl());
        banner.setTitle(homeItemDataEntity.getTitle());
        return banner;
    }

    /* renamed from: R */
    private final Movies m6544R(HomeItemDataEntity homeItemDataEntity) {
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
        r6 = p421f.p425s.C7170l.m1980g(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00af, code lost:
        r4 = p421f.p425s.C7170l.m1980g(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x016a, code lost:
        r6 = p421f.p425s.C7170l.m1980g(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01c2, code lost:
        r4 = p421f.p425s.C7170l.m1980g(r5);
     */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<AbstractC5649a> m6543S(List<HomeItemEntity> list) {
        AbstractC5649a c5655f;
        C7283c m1980g;
        AbstractC5649a c5657h;
        C7283c m1980g2;
        C7283c m1980g3;
        C7283c m1980g4;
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
                        C7261l.m1864d(homeItemDataEntity, "item");
                        arrayList2.add(m6545Q(homeItemDataEntity));
                    }
                }
                c5657h = new C5652c(arrayList2);
            } else if (num != null && num.intValue() == 2) {
                ArrayList arrayList3 = new ArrayList();
                if (data != null) {
                    for (HomeItemDataEntity homeItemDataEntity2 : data) {
                        C7261l.m1864d(homeItemDataEntity2, "item");
                        arrayList3.add(m6545Q(homeItemDataEntity2));
                    }
                }
                c5657h = new C5653d(arrayList3);
            } else if (num != null && num.intValue() == 3) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                if (data != null && m1980g4 != null) {
                    Iterator<Integer> it2 = m1980g4.iterator();
                    while (it2.hasNext()) {
                        int mo1815b = ((AbstractC7184y) it2).mo1815b();
                        HomeItemDataEntity homeItemDataEntity3 = data.get(mo1815b);
                        C7261l.m1864d(homeItemDataEntity3, "entityList[i]");
                        Movies m6544R = m6544R(homeItemDataEntity3);
                        if (mo1815b == 0) {
                            arrayList4.add(m6544R);
                        } else {
                            arrayList5.add(m6544R);
                        }
                    }
                }
                int pic_type = next.getPic_type();
                String title = next.getTitle();
                C7261l.m1864d(title, "bean.title");
                c5657h = new C5654e(arrayList4, arrayList5, pic_type, title, next.getId());
            } else {
                if ((num == null || num.intValue() != 4) && (num == null || num.intValue() != 5)) {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList6 = new ArrayList();
                    if (data != null && m1980g != null) {
                        Iterator<Integer> it3 = m1980g.iterator();
                        while (it3.hasNext()) {
                            HomeItemDataEntity homeItemDataEntity4 = data.get(((AbstractC7184y) it3).mo1815b());
                            C7261l.m1864d(homeItemDataEntity4, "entityList[i]");
                            arrayList6.add(m6544R(homeItemDataEntity4));
                        }
                    }
                    int pic_type2 = next.getPic_type();
                    String title2 = next.getTitle();
                    C7261l.m1864d(title2, "bean.title");
                    c5655f = new C5655f(arrayList6, pic_type2, title2, next.getId());
                } else if (num != null && num.intValue() == 6) {
                    ArrayList arrayList7 = new ArrayList();
                    if (data != null && m1980g3 != null) {
                        Iterator<Integer> it4 = m1980g3.iterator();
                        while (it4.hasNext()) {
                            HomeItemDataEntity homeItemDataEntity5 = data.get(((AbstractC7184y) it4).mo1815b());
                            arrayList7.add(new StarRecommend(homeItemDataEntity5.getId(), homeItemDataEntity5.getUname(), homeItemDataEntity5.getAvatar()));
                        }
                    }
                    String title3 = next.getTitle();
                    C7261l.m1864d(title3, "bean.title");
                    c5655f = new C5656g(title3, next.getMx_showmore(), arrayList7);
                } else if (num != null && num.intValue() == 8) {
                    ArrayList arrayList8 = new ArrayList();
                    if (data != null && m1980g2 != null) {
                        Iterator<Integer> it5 = m1980g2.iterator();
                        while (it5.hasNext()) {
                            HomeItemDataEntity homeItemDataEntity6 = data.get(((AbstractC7184y) it5).mo1815b());
                            arrayList8.add(new MarqueeDataItem(homeItemDataEntity6.getId(), homeItemDataEntity6.getMsg(), "", homeItemDataEntity6.getUrl(), 0));
                        }
                    }
                    c5657h = new C5657h(arrayList8);
                }
                arrayList.add(c5655f);
            }
            arrayList.add(c5657h);
        }
        return arrayList;
    }

    /* renamed from: T */
    private final C7145r m6542T() {
        C5482i.m7101b().m7194J0(this.f23511j).m2454k(C1477v.m20620g(this)).mo2376d(new C5647b(getActivity(), this.f23513l));
        return C7145r.f29143a;
    }

    /* renamed from: U */
    private final void m6541U() {
        this.f23511j = requireArguments().getInt("categoryId");
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        View view = this.f23508g;
        C7261l.m1865c(view);
        View findViewById = view.findViewById(R.id.recyclerView);
        C7261l.m1864d(findViewById, "mViewRoot!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        View view2 = this.f23508g;
        C7261l.m1865c(view2);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        this.f23509h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5141J(false);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23509h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5142I(false);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f23509h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.m5137N(this);
        }
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f13549b, 1, false));
        recyclerView.setHasFixedSize(true);
        C5339l c5339l = new C5339l(this);
        this.f23510i = c5339l;
        recyclerView.setAdapter(c5339l);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6541U();
        m6542T();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        m6542T();
        this.f23513l = false;
        C7786c.m177c().m168l(new C5404x());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        this.f23508g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f23508g, this);
        this.f23512k = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        this.f23513l = true;
        m6542T();
    }
}
