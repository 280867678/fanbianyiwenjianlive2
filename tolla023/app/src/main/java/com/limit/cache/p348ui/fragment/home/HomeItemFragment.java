package com.limit.cache.p348ui.fragment.home;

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
import com.limit.cache.adapter.p339y.C5432m;
import com.limit.cache.bean.Banner;
import com.limit.cache.bean.HomeItemDataEntity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ObGameData;
import com.limit.cache.bean.StarRecommend;
import com.limit.cache.bean.home.HomeItemEntity;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p341d.C5466c0;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.fragment.home.p349b.AbstractC5849a;
import com.limit.cache.p348ui.fragment.home.p349b.C5852c;
import com.limit.cache.p348ui.fragment.home.p349b.C5853d;
import com.limit.cache.p348ui.fragment.home.p349b.C5854e;
import com.limit.cache.p348ui.fragment.home.p349b.C5855f;
import com.limit.cache.p348ui.fragment.home.p349b.C5856g;
import com.limit.cache.p348ui.fragment.home.p349b.C5857h;
import com.limit.cache.p348ui.fragment.home.p349b.C5858i;
import com.limit.shortvideo.p352dc.MarqueeDataItem;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p430s.AbstractC7526y;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7614v;
import p426f.p446z.C7626c;

/* renamed from: com.limit.cache.ui.fragment.home.HomeItemFragment */
/* loaded from: classes.dex */
public final class HomeItemFragment extends LazyFragment implements AbstractC6545g, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5846a f23977f = new C5846a(null);

    /* renamed from: g */
    private View f23978g;

    /* renamed from: h */
    private SmartRefreshLayout f23979h;

    /* renamed from: i */
    private C5432m f23980i;

    /* renamed from: j */
    private int f23981j;

    /* renamed from: k */
    private LoadService<?> f23982k;

    /* renamed from: l */
    private boolean f23983l;

    /* renamed from: com.limit.cache.ui.fragment.home.HomeItemFragment$a */
    /* loaded from: classes.dex */
    public static final class C5846a {
        private C5846a() {
        }

        public /* synthetic */ C5846a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final HomeItemFragment m7029a(int i) {
            HomeItemFragment homeItemFragment = new HomeItemFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("categoryId", i);
            homeItemFragment.setArguments(bundle);
            return homeItemFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.HomeItemFragment$b */
    /* loaded from: classes.dex */
    public static final class C5847b extends AbstractC5583c<ListEntity<HomeItemEntity>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5847b(FragmentActivity fragmentActivity, boolean z) {
            super(fragmentActivity, z);
            HomeItemFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            SmartRefreshLayout smartRefreshLayout = HomeItemFragment.this.f23979h;
            C7603l.m1982c(smartRefreshLayout);
            smartRefreshLayout.m5242w();
            SmartRefreshLayout smartRefreshLayout2 = HomeItemFragment.this.f23979h;
            C7603l.m1982c(smartRefreshLayout2);
            smartRefreshLayout2.m5247r();
            SmartRefreshLayout smartRefreshLayout3 = HomeItemFragment.this.f23979h;
            C7603l.m1982c(smartRefreshLayout3);
            smartRefreshLayout3.m5269I(false);
            LoadService loadService = HomeItemFragment.this.f23982k;
            C7603l.m1982c(loadService);
            loadService.showCallback(C5447b.class);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<HomeItemEntity> listEntity) {
            LoadService loadService = HomeItemFragment.this.f23982k;
            C7603l.m1982c(loadService);
            loadService.showSuccess();
            SmartRefreshLayout smartRefreshLayout = HomeItemFragment.this.f23979h;
            C7603l.m1982c(smartRefreshLayout);
            smartRefreshLayout.m5242w();
            SmartRefreshLayout smartRefreshLayout2 = HomeItemFragment.this.f23979h;
            C7603l.m1982c(smartRefreshLayout2);
            smartRefreshLayout2.m5269I(false);
            C5432m c5432m = HomeItemFragment.this.f23980i;
            C7603l.m1982c(c5432m);
            HomeItemFragment homeItemFragment = HomeItemFragment.this;
            List<HomeItemEntity> list = listEntity == null ? null : listEntity.getList();
            Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.limit.cache.bean.home.HomeItemEntity?>");
            c5432m.m8520C(homeItemFragment.m7032X(C7614v.m1956b(list)));
        }
    }

    /* renamed from: V */
    private final Banner m7034V(HomeItemDataEntity homeItemDataEntity) {
        Banner banner = new Banner();
        banner.setId(Integer.parseInt(homeItemDataEntity.getId()));
        banner.setPic(homeItemDataEntity.getPic());
        banner.setUrl(homeItemDataEntity.getUrl());
        banner.setTitle(homeItemDataEntity.getTitle());
        return banner;
    }

    /* renamed from: W */
    private final Movies m7033W(HomeItemDataEntity homeItemDataEntity) {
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

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0116, code lost:
        r6 = p426f.p430s.C7512l.m2099h(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00af, code lost:
        r4 = p426f.p430s.C7512l.m2099h(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01c1, code lost:
        r4 = p426f.p430s.C7512l.m2099h(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0230, code lost:
        r3 = p426f.p430s.C7512l.m2099h(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x016a, code lost:
        r6 = p426f.p430s.C7512l.m2099h(r5);
     */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<AbstractC5849a> m7032X(List<HomeItemEntity> list) {
        AbstractC5849a c5855f;
        C7626c m2099h;
        C7626c m2099h2;
        C7626c m2099h3;
        C7626c m2099h4;
        AbstractC5849a c5854e;
        C7626c m2099h5;
        HomeItemFragment homeItemFragment = this;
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
                        C7603l.m1981d(homeItemDataEntity, "item");
                        arrayList2.add(homeItemFragment.m7034V(homeItemDataEntity));
                    }
                }
                c5854e = new C5852c(arrayList2);
            } else if (num != null && num.intValue() == 2) {
                ArrayList arrayList3 = new ArrayList();
                if (data != null) {
                    for (HomeItemDataEntity homeItemDataEntity2 : data) {
                        C7603l.m1981d(homeItemDataEntity2, "item");
                        arrayList3.add(homeItemFragment.m7034V(homeItemDataEntity2));
                    }
                }
                c5854e = new C5853d(arrayList3);
            } else if (num != null && num.intValue() == 3) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                if (data != null && m2099h5 != null) {
                    Iterator<Integer> it2 = m2099h5.iterator();
                    while (it2.hasNext()) {
                        int mo1932b = ((AbstractC7526y) it2).mo1932b();
                        HomeItemDataEntity homeItemDataEntity3 = data.get(mo1932b);
                        C7603l.m1981d(homeItemDataEntity3, "entityList[i]");
                        Movies m7033W = homeItemFragment.m7033W(homeItemDataEntity3);
                        if (mo1932b == 0) {
                            arrayList4.add(m7033W);
                        } else {
                            arrayList5.add(m7033W);
                        }
                    }
                }
                int pic_type = next.getPic_type();
                String title = next.getTitle();
                C7603l.m1981d(title, "bean.title");
                c5854e = new C5854e(arrayList4, arrayList5, pic_type, title, next.getId());
            } else {
                if ((num == null || num.intValue() != 4) && (num == null || num.intValue() != 5)) {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList6 = new ArrayList();
                    if (data != null && m2099h != null) {
                        Iterator<Integer> it3 = m2099h.iterator();
                        while (it3.hasNext()) {
                            HomeItemDataEntity homeItemDataEntity4 = data.get(((AbstractC7526y) it3).mo1932b());
                            C7603l.m1981d(homeItemDataEntity4, "entityList[i]");
                            arrayList6.add(homeItemFragment.m7033W(homeItemDataEntity4));
                        }
                    }
                    int pic_type2 = next.getPic_type();
                    String title2 = next.getTitle();
                    C7603l.m1981d(title2, "bean.title");
                    c5855f = new C5855f(arrayList6, pic_type2, title2, next.getId());
                } else if (num != null && num.intValue() == 6) {
                    ArrayList arrayList7 = new ArrayList();
                    if (data != null && m2099h4 != null) {
                        Iterator<Integer> it4 = m2099h4.iterator();
                        while (it4.hasNext()) {
                            HomeItemDataEntity homeItemDataEntity5 = data.get(((AbstractC7526y) it4).mo1932b());
                            arrayList7.add(new StarRecommend(homeItemDataEntity5.getId(), homeItemDataEntity5.getUname(), homeItemDataEntity5.getAvatar()));
                        }
                    }
                    String title3 = next.getTitle();
                    C7603l.m1981d(title3, "bean.title");
                    c5855f = new C5856g(title3, next.getMx_showmore(), arrayList7);
                } else {
                    if (num != null && num.intValue() == 7) {
                        ArrayList arrayList8 = new ArrayList();
                        if (data != null && m2099h3 != null) {
                            Iterator<Integer> it5 = m2099h3.iterator();
                            while (it5.hasNext()) {
                                HomeItemDataEntity homeItemDataEntity6 = data.get(((AbstractC7526y) it5).mo1932b());
                                arrayList8.add(new ObGameData(homeItemDataEntity6.getName(), homeItemDataEntity6.getImg_index(), homeItemDataEntity6.getImg_res(), homeItemDataEntity6.getImg_res_pick(), homeItemDataEntity6.getImg_logo(), homeItemDataEntity6.getImg_logo_pick(), homeItemDataEntity6.getType(), homeItemDataEntity6.getCode(), homeItemDataEntity6.getSub()));
                            }
                        }
                        arrayList.add(new C5857h(arrayList8));
                    } else if (num != null && num.intValue() == 8) {
                        ArrayList arrayList9 = new ArrayList();
                        if (data != null && m2099h2 != null) {
                            Iterator<Integer> it6 = m2099h2.iterator();
                            while (it6.hasNext()) {
                                HomeItemDataEntity homeItemDataEntity7 = data.get(((AbstractC7526y) it6).mo1932b());
                                arrayList9.add(new MarqueeDataItem(homeItemDataEntity7.getId(), homeItemDataEntity7.getMsg(), "", homeItemDataEntity7.getUrl(), 0));
                            }
                        }
                        arrayList.add(new C5858i(arrayList9));
                    }
                    homeItemFragment = this;
                }
                arrayList.add(c5855f);
            }
            arrayList.add(c5854e);
        }
        return arrayList;
    }

    /* renamed from: Y */
    private final C7487r m7031Y() {
        C5594i.m7839b().m7905f1(this.f23981j).m2583k(C1493w.m21633g(this)).mo2505d(new C5847b(getActivity(), this.f23983l));
        return C7487r.f29901a;
    }

    /* renamed from: Z */
    private final void m7030Z() {
        this.f23981j = requireArguments().getInt("categoryId");
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = this.f23978g;
        C7603l.m1982c(view);
        View findViewById = view.findViewById(R.id.recyclerView);
        C7603l.m1981d(findViewById, "mViewRoot!!.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        View view2 = this.f23978g;
        C7603l.m1982c(view2);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        this.f23979h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5268J(false);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23979h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5269I(false);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f23979h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.m5264N(this);
        }
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f13691b, 1, false));
        recyclerView.setHasFixedSize(true);
        C5432m c5432m = new C5432m(this);
        this.f23980i = c5432m;
        recyclerView.setAdapter(c5432m);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7030Z();
        m7031Y();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f23978g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f23978g, this);
        this.f23982k = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        this.f23983l = true;
        m7031Y();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        m7031Y();
        this.f23983l = false;
        C8162c.m177c().m168l(new C5466c0());
    }
}
