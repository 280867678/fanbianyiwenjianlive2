package com.limit.cache.adapter.p339y;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.GameAdapter;
import com.limit.cache.adapter.HomeActressAdapter;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.adapter.MovieAdapterVertical;
import com.limit.cache.bean.Banner;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ObGameData;
import com.limit.cache.bean.StarRecommend;
import com.limit.cache.dialog.GameDialogFragment;
import com.limit.cache.p341d.C5475i;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5584d;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.fragment.home.C5848a;
import com.limit.cache.p348ui.fragment.home.p349b.AbstractC5849a;
import com.limit.cache.p348ui.fragment.home.p349b.C5852c;
import com.limit.cache.p348ui.fragment.home.p349b.C5853d;
import com.limit.cache.p348ui.fragment.home.p349b.C5854e;
import com.limit.cache.p348ui.fragment.home.p349b.C5855f;
import com.limit.cache.p348ui.fragment.home.p349b.C5856g;
import com.limit.cache.p348ui.fragment.home.p349b.C5857h;
import com.limit.cache.p348ui.fragment.home.p349b.C5858i;
import com.limit.cache.p348ui.fragment.home.p349b.EnumC5850b;
import com.limit.cache.p348ui.fragment.home.p350c.AbstractC5859a;
import com.limit.cache.p348ui.fragment.home.p350c.C5860b;
import com.limit.cache.p348ui.fragment.home.p350c.C5861c;
import com.limit.cache.p348ui.fragment.home.p350c.C5862d;
import com.limit.cache.p348ui.fragment.home.p350c.C5863e;
import com.limit.cache.p348ui.fragment.home.p350c.C5864f;
import com.limit.cache.p348ui.fragment.home.p350c.C5865g;
import com.limit.cache.p348ui.fragment.home.p350c.C5866h;
import com.limit.cache.p348ui.fragment.home.p350c.C5867i;
import com.limit.cache.p348ui.page.main.HomeMoreActivity;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.page.main.StarDetailActivity;
import com.limit.cache.p348ui.page.main.StarsActivity;
import com.p490wr.p491xf0493707.R;
import com.stx.xhb.xbanner.XBanner;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7476i;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7626c;

/* renamed from: com.limit.cache.adapter.y.m */
/* loaded from: classes.dex */
public final class C5432m extends RecyclerView.AbstractC0679h<AbstractC5859a> {

    /* renamed from: a */
    private final Fragment f23049a;

    /* renamed from: b */
    private List<? extends AbstractC5849a> f23050b = new ArrayList();

    /* renamed from: com.limit.cache.adapter.y.m$a */
    /* loaded from: classes.dex */
    public /* synthetic */ class C5433a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23051a;

        static {
            int[] iArr = new int[EnumC5850b.values().length];
            iArr[EnumC5850b.VIEW_1.ordinal()] = 1;
            iArr[EnumC5850b.VIEW_2.ordinal()] = 2;
            iArr[EnumC5850b.VIEW_3.ordinal()] = 3;
            iArr[EnumC5850b.VIEW_4.ordinal()] = 4;
            iArr[EnumC5850b.VIEW_6.ordinal()] = 5;
            iArr[EnumC5850b.VIEW_7.ordinal()] = 6;
            iArr[EnumC5850b.VIEW_8.ordinal()] = 7;
            iArr[EnumC5850b.VIEW_0_EMPTY.ordinal()] = 8;
            f23051a = iArr;
        }
    }

    /* renamed from: com.limit.cache.adapter.y.m$b */
    /* loaded from: classes.dex */
    public static final class C5434b extends AbstractC5583c<ListEntity<Movies>> {

        /* renamed from: d */
        final /* synthetic */ C5854e f23052d;

        /* renamed from: e */
        final /* synthetic */ C5432m f23053e;

        /* renamed from: f */
        final /* synthetic */ C5863e f23054f;

        /* renamed from: g */
        final /* synthetic */ Context f23055g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5434b(C5854e c5854e, C5432m c5432m, C5863e c5863e, Context context) {
            super((Activity) context, true);
            this.f23052d = c5854e;
            this.f23053e = c5432m;
            this.f23054f = c5863e;
            this.f23055g = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            if (listEntity != null) {
                List<Movies> list = listEntity.getList();
                if (!(list != null && list.isEmpty())) {
                    List<Movies> list2 = listEntity.getList();
                    ArrayList<Movies> arrayList = new ArrayList<>();
                    ArrayList arrayList2 = new ArrayList();
                    C7626c m2099h = list2 == null ? null : C7512l.m2099h(list2);
                    C7603l.m1982c(m2099h);
                    int m1937b = m2099h.m1937b();
                    int m1936c = m2099h.m1936c();
                    if (m1937b <= m1936c) {
                        while (true) {
                            int i = m1937b + 1;
                            Movies movies = list2.get(m1937b);
                            C7603l.m1982c(movies);
                            if (m1937b == 0) {
                                arrayList.add(movies);
                            } else {
                                arrayList2.add(movies);
                            }
                            if (m1937b == m1936c) {
                                break;
                            }
                            m1937b = i;
                        }
                    }
                    this.f23052d.m7015j(arrayList);
                    this.f23052d.m7017h(arrayList2);
                    C5854e c5854e = this.f23052d;
                    c5854e.m7016i(c5854e.m7021d() + 1);
                    this.f23053e.m8517F(this.f23054f.f24010d, this.f23052d.m7018g(), 0, 1);
                    this.f23053e.m8517F(this.f23054f.f24011e, this.f23052d.m7022c(), this.f23052d.m7020e(), 2);
                    return;
                }
            }
            this.f23052d.m7016i(1);
        }
    }

    /* renamed from: com.limit.cache.adapter.y.m$c */
    /* loaded from: classes.dex */
    public static final class C5435c extends AbstractC5583c<ListEntity<Movies>> {

        /* renamed from: d */
        final /* synthetic */ C5855f f23056d;

        /* renamed from: e */
        final /* synthetic */ C5432m f23057e;

        /* renamed from: f */
        final /* synthetic */ C5864f f23058f;

        /* renamed from: g */
        final /* synthetic */ Context f23059g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5435c(C5855f c5855f, C5432m c5432m, C5864f c5864f, Context context) {
            super((Activity) context, true);
            this.f23056d = c5855f;
            this.f23057e = c5432m;
            this.f23058f = c5864f;
            this.f23059g = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            if (listEntity != null) {
                List<Movies> list = listEntity.getList();
                boolean z = false;
                if (list != null && list.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    List<Movies> list2 = listEntity.getList();
                    ArrayList arrayList = new ArrayList();
                    C7626c m2099h = list2 == null ? null : C7512l.m2099h(list2);
                    C7603l.m1982c(m2099h);
                    int m1937b = m2099h.m1937b();
                    int m1936c = m2099h.m1936c();
                    if (m1937b <= m1936c) {
                        while (true) {
                            int i = m1937b + 1;
                            Movies movies = list2.get(m1937b);
                            C7603l.m1982c(movies);
                            arrayList.add(movies);
                            if (m1937b == m1936c) {
                                break;
                            }
                            m1937b = i;
                        }
                    }
                    this.f23056d.m7009g(arrayList);
                    C5855f c5855f = this.f23056d;
                    c5855f.m7008h(c5855f.m7012d() + 1);
                    this.f23057e.m8517F(this.f23058f.f24015d, this.f23056d.m7013c(), this.f23056d.m7011e(), 2);
                    return;
                }
            }
            this.f23056d.m7008h(1);
        }
    }

    /* renamed from: com.limit.cache.adapter.y.m$d */
    /* loaded from: classes.dex */
    public static final class C5436d implements ViewPager.AbstractC0835j {
        C5436d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: b */
        public void mo5002b(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: c */
        public void mo5001c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
        /* renamed from: d */
        public void mo5000d(int i) {
        }
    }

    public C5432m(Fragment fragment) {
        C7603l.m1980e(fragment, "fragment");
        this.f23049a = fragment;
    }

    /* renamed from: A */
    public static final void m8522A(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        C5477j.m8322U((Activity) view.getContext(), StarsActivity.class);
    }

    /* renamed from: D */
    private final void m8519D(final RecyclerView recyclerView, C5857h c5857h) {
        final List<ObGameData> m7004b = c5857h.m7004b();
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 3));
        final GameAdapter gameAdapter = new GameAdapter();
        recyclerView.setAdapter(gameAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        gameAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.adapter.y.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                C5432m.m8518E(gameAdapter, m7004b, this, recyclerView, baseQuickAdapter, view, i);
            }
        });
        gameAdapter.setNewData(m7004b);
    }

    /* renamed from: E */
    public static final void m8518E(GameAdapter gameAdapter, List list, C5432m c5432m, RecyclerView recyclerView, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(gameAdapter, "$gameAdapter");
        C7603l.m1980e(list, "$obGameList");
        C7603l.m1980e(c5432m, "this$0");
        C7603l.m1980e(recyclerView, "$recyclerView");
        ObGameData item = gameAdapter.getItem(i);
        GameDialogFragment.C5513a c5513a = GameDialogFragment.f23243a;
        String code = item == null ? null : item.getCode();
        C7603l.m1982c(code);
        c5513a.m8115a(code, (ArrayList) list).show(c5432m.f23049a.getChildFragmentManager(), "gameDialog");
        C5475i c5475i = C5475i.f23173a;
        Context context = recyclerView.getContext();
        C7603l.m1981d(context, "recyclerView.context");
        c5475i.m8343a(context);
    }

    /* renamed from: F */
    public final void m8517F(final RecyclerView recyclerView, List<? extends Movies> list, int i, int i2) {
        Context context = recyclerView.getContext();
        if (i == 2) {
            i2 = 3;
        }
        RecyclerView.LayoutManager gridLayoutManager = new GridLayoutManager(context, i2);
        final BaseQuickAdapter movieAdapterVertical = i == 2 ? new MovieAdapterVertical() : new MovieAdapter();
        recyclerView.setAdapter(movieAdapterVertical);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setHasFixedSize(true);
        recyclerView.setNestedScrollingEnabled(false);
        movieAdapterVertical.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.adapter.y.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                C5432m.m8516G(movieAdapterVertical, recyclerView, baseQuickAdapter, view, i3);
            }
        });
        movieAdapterVertical.setNewData(list);
    }

    /* renamed from: G */
    public static final void m8516G(BaseQuickAdapter baseQuickAdapter, RecyclerView recyclerView, BaseQuickAdapter baseQuickAdapter2, View view, int i) {
        C7603l.m1980e(baseQuickAdapter, "$quickAdapter");
        C7603l.m1980e(recyclerView, "$recyclerView");
        Object obj = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Movies");
        MoviesDetailActivity.f24428A.m6491a(recyclerView.getContext(), ((Movies) obj).getId());
    }

    /* renamed from: H */
    private final void m8515H(final RecyclerView recyclerView, List<StarRecommend> list) {
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        HomeActressAdapter homeActressAdapter = new HomeActressAdapter(R.layout.item_actress_hor, new ArrayList());
        recyclerView.setAdapter(homeActressAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        homeActressAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.adapter.y.j
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                C5432m.m8514I(recyclerView, baseQuickAdapter, view, i);
            }
        });
        homeActressAdapter.setNewData(list);
    }

    /* renamed from: I */
    public static final void m8514I(RecyclerView recyclerView, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(recyclerView, "$recyclerView");
        C7603l.m1980e(baseQuickAdapter, "adapter");
        StarRecommend starRecommend = (StarRecommend) baseQuickAdapter.getItem(i);
        Bundle bundle = new Bundle();
        String str = null;
        bundle.putString("id", starRecommend == null ? null : starRecommend.getId());
        if (starRecommend != null) {
            str = starRecommend.getAvatar();
        }
        bundle.putString("avatar", str);
        C5477j.m8321V(recyclerView.getContext(), StarDetailActivity.class, bundle);
    }

    /* renamed from: b */
    private final void m8512b(Context context, int i, int i2, C5863e c5863e, C5854e c5854e) {
        C5594i.m7839b().m7941Q0(i2, i).m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5434b(c5854e, this, c5863e, context));
    }

    /* renamed from: c */
    private final void m8511c(Context context, int i, int i2, C5864f c5864f, C5855f c5855f) {
        C5594i.m7839b().m7941Q0(i2, i).m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5435c(c5855f, this, c5864f, context));
    }

    /* renamed from: d */
    private final void m8510d(Context context, String str, int i, Integer num) {
        Intent intent = new Intent(context, HomeMoreActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("id", i);
        intent.putExtra("pic_type", num);
        context.startActivity(intent);
    }

    /* renamed from: e */
    private final void m8509e(Activity activity, Object obj) {
        Banner banner = (Banner) obj;
        C5477j.m8297p(activity, banner.getUrl(), banner.getTitle(), true);
        C5584d.f23406a.m7850a(activity, String.valueOf(banner.getId()));
    }

    /* renamed from: s */
    public static final void m8495s(C5432m c5432m, XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(c5432m, "this$0");
        C7603l.m1980e(xBanner, "banner");
        C7603l.m1980e(obj, "model");
        c5432m.m8509e((Activity) xBanner.getContext(), obj);
    }

    /* renamed from: t */
    public static final void m8494t(XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(obj, "model");
        ImageView imageView = (ImageView) view;
        if (imageView != null) {
            imageView.setBackgroundResource(R.drawable.default_image_oval);
        }
        C1457d.f6844a.m21745f(imageView, ((Banner) obj).getPic());
    }

    /* renamed from: u */
    public static final void m8493u(C5432m c5432m, XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(c5432m, "this$0");
        C7603l.m1980e(xBanner, "banner");
        C7603l.m1980e(obj, "model");
        c5432m.m8509e((Activity) xBanner.getContext(), obj);
    }

    /* renamed from: v */
    public static final void m8492v(XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(obj, "model");
        C1457d.f6844a.m21745f((ImageView) view, ((Banner) obj).getPic());
    }

    /* renamed from: w */
    public static final void m8491w(C5432m c5432m, C5854e c5854e, View view) {
        C7603l.m1980e(c5432m, "this$0");
        C7603l.m1980e(c5854e, "$dataThree");
        C7603l.m1980e(view, C6817am.f26895aE);
        Context context = view.getContext();
        C7603l.m1981d(context, "v.context");
        c5432m.m8510d(context, c5854e.m7019f(), c5854e.m7023b(), Integer.valueOf(c5854e.m7020e()));
    }

    /* renamed from: x */
    public static final void m8490x(C5432m c5432m, C5854e c5854e, C5863e c5863e, View view) {
        C7603l.m1980e(c5432m, "this$0");
        C7603l.m1980e(c5854e, "$dataThree");
        C7603l.m1980e(c5863e, "$data3");
        C7603l.m1980e(view, C6817am.f26895aE);
        Context context = view.getContext();
        C7603l.m1981d(context, "v.context");
        c5432m.m8512b(context, c5854e.m7023b(), c5854e.m7021d(), c5863e, c5854e);
    }

    /* renamed from: y */
    public static final void m8489y(C5432m c5432m, C5855f c5855f, View view) {
        C7603l.m1980e(c5432m, "this$0");
        C7603l.m1980e(c5855f, "$data4");
        C7603l.m1980e(view, C6817am.f26895aE);
        Context context = view.getContext();
        C7603l.m1981d(context, "v.context");
        c5432m.m8510d(context, c5855f.m7010f(), c5855f.m7014b(), Integer.valueOf(c5855f.m7011e()));
    }

    /* renamed from: z */
    public static final void m8488z(C5432m c5432m, C5855f c5855f, C5864f c5864f, View view) {
        C7603l.m1980e(c5432m, "this$0");
        C7603l.m1980e(c5855f, "$data4");
        C7603l.m1980e(c5864f, "$vh4");
        C7603l.m1980e(view, C6817am.f26895aE);
        Context context = view.getContext();
        C7603l.m1981d(context, "v.context");
        c5432m.m8511c(context, c5855f.m7014b(), c5855f.m7012d(), c5864f, c5855f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: B */
    public AbstractC5859a mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        C7603l.m1980e(viewGroup, "parent");
        switch (C5433a.f23051a[EnumC5850b.Companion.m7026a(i).ordinal()]) {
            case 1:
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_1_banner, viewGroup, false);
                C7603l.m1981d(inflate, "from(parent.context).inflate(R.layout.home_item_1_banner, parent, false)");
                return new C5861c(inflate, EnumC5850b.VIEW_1);
            case 2:
                View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_2_ad, viewGroup, false);
                C7603l.m1981d(inflate2, "from(parent.context).inflate(R.layout.home_item_2_ad, parent, false)");
                return new C5862d(inflate2, EnumC5850b.VIEW_2);
            case 3:
                View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_3_video, viewGroup, false);
                C7603l.m1981d(inflate3, "from(parent.context).inflate(R.layout.home_item_3_video, parent, false)");
                return new C5863e(inflate3, EnumC5850b.VIEW_3);
            case 4:
                View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_4_video, viewGroup, false);
                C7603l.m1981d(inflate4, "from(parent.context).inflate(R.layout.home_item_4_video, parent, false)");
                return new C5864f(inflate4, EnumC5850b.VIEW_4);
            case 5:
                View inflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_6_start, viewGroup, false);
                C7603l.m1981d(inflate5, "from(parent.context).inflate(R.layout.home_item_6_start, parent, false)");
                return new C5865g(inflate5, EnumC5850b.VIEW_6);
            case 6:
                View inflate6 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_7_game, viewGroup, false);
                C7603l.m1981d(inflate6, "from(parent.context).inflate(R.layout.home_item_7_game, parent, false)");
                return new C5866h(inflate6, EnumC5850b.VIEW_7);
            case 7:
                View inflate7 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_8_notify, viewGroup, false);
                C7603l.m1981d(inflate7, "from(parent.context)\n                            .inflate(R.layout.home_item_8_notify, parent, false)");
                return new C5867i(inflate7, EnumC5850b.VIEW_8);
            case 8:
                View inflate8 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_empty, viewGroup, false);
                C7603l.m1981d(inflate8, "from(parent.context).inflate(R.layout.home_item_empty, parent, false)");
                return new C5860b(inflate8, EnumC5850b.VIEW_0_EMPTY);
            default:
                throw new C7476i();
        }
    }

    /* renamed from: C */
    public final void m8520C(List<? extends AbstractC5849a> list) {
        C7603l.m1980e(list, "dataList");
        this.f23050b = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f23050b.isEmpty() ^ true ? this.f23050b.size() + 1 : this.f23050b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemViewType(int i) {
        int m2098i;
        m2098i = C7512l.m2098i(this.f23050b);
        return i == m2098i + 1 ? EnumC5850b.VIEW_0_EMPTY.getCodeType() : this.f23050b.get(i).mo7003a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: r */
    public void onBindViewHolder(AbstractC5859a abstractC5859a, int i) {
        LinearLayout linearLayout;
        View.OnClickListener onClickListener;
        C7603l.m1980e(abstractC5859a, "holder");
        EnumC5850b m7001a = abstractC5859a.m7001a();
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        switch (m7001a == null ? -1 : C5433a.f23051a[m7001a.ordinal()]) {
            case 1:
                XBanner xBanner = ((C5861c) abstractC5859a).f24006c;
                xBanner.setOnItemClickListener(new XBanner.AbstractC6656c() { // from class: com.limit.cache.adapter.y.b
                    {
                        C5432m.this = this;
                    }

                    @Override // com.stx.xhb.xbanner.XBanner.AbstractC6656c
                    /* renamed from: a */
                    public final void mo4977a(XBanner xBanner2, Object obj, View view, int i3) {
                        C5432m.m8495s(C5432m.this, xBanner2, obj, view, i3);
                    }
                });
                xBanner.m4983u(C5425f.f23039a);
                C5852c c5852c = (C5852c) this.f23050b.get(i);
                if (c5852c.m7025b().size() > 1) {
                    z = true;
                }
                xBanner.setAutoPlayAble(z);
                xBanner.m4979y(R.layout.xbanner_item_image, c5852c.m7025b());
                return;
            case 2:
                XBanner xBanner2 = ((C5862d) abstractC5859a).f24007c;
                xBanner2.setOnItemClickListener(new XBanner.AbstractC6656c() { // from class: com.limit.cache.adapter.y.h
                    {
                        C5432m.this = this;
                    }

                    @Override // com.stx.xhb.xbanner.XBanner.AbstractC6656c
                    /* renamed from: a */
                    public final void mo4977a(XBanner xBanner3, Object obj, View view, int i3) {
                        C5432m.m8493u(C5432m.this, xBanner3, obj, view, i3);
                    }
                });
                xBanner2.m4983u(C5428i.f23042a);
                C5853d c5853d = (C5853d) this.f23050b.get(i);
                if (c5853d.m7024b().size() > 1) {
                    z2 = true;
                }
                xBanner2.setAutoPlayAble(z2);
                xBanner2.m4979y(R.layout.xbanner_item_image, c5853d.m7024b());
                xBanner2.setOnPageChangeListener(new C5436d());
                return;
            case 3:
                final C5863e c5863e = (C5863e) abstractC5859a;
                final C5854e c5854e = (C5854e) this.f23050b.get(i);
                m8517F(c5863e.f24010d, c5854e.m7018g(), 0, 1);
                m8517F(c5863e.f24011e, c5854e.m7022c(), c5854e.m7020e(), 2);
                c5863e.f24009c.setText(c5854e.m7019f());
                c5863e.f24013g.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.y.d
                    {
                        C5432m.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5432m.m8491w(C5432m.this, c5854e, view);
                    }
                });
                linearLayout = c5863e.f24012f;
                onClickListener = new View.OnClickListener() { // from class: com.limit.cache.adapter.y.k
                    {
                        C5432m.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5432m.m8490x(C5432m.this, c5854e, c5863e, view);
                    }
                };
                break;
            case 4:
                final C5864f c5864f = (C5864f) abstractC5859a;
                final C5855f c5855f = (C5855f) this.f23050b.get(i);
                m8517F(c5864f.f24015d, c5855f.m7013c(), c5855f.m7011e(), 2);
                c5864f.f24014c.setText(c5855f.m7010f());
                c5864f.f24017f.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.y.l
                    {
                        C5432m.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5432m.m8489y(C5432m.this, c5855f, view);
                    }
                });
                linearLayout = c5864f.f24016e;
                onClickListener = new View.OnClickListener() { // from class: com.limit.cache.adapter.y.e
                    {
                        C5432m.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5432m.m8488z(C5432m.this, c5855f, c5864f, view);
                    }
                };
                break;
            case 5:
                C5865g c5865g = (C5865g) abstractC5859a;
                C5856g c5856g = (C5856g) this.f23050b.get(i);
                m8515H(c5865g.f24020e, c5856g.m7007b());
                c5865g.f24018c.setText(c5856g.m7005d());
                c5865g.f24019d.setOnClickListener(View$OnClickListenerC5426g.f23040a);
                TextView textView = c5865g.f24019d;
                if (c5856g.m7006c() != 1) {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                return;
            case 6:
                m8519D(((C5866h) abstractC5859a).m7000b(), (C5857h) this.f23050b.get(i));
                return;
            case 7:
                C5867i c5867i = (C5867i) abstractC5859a;
                C5848a.f23985a.m7027a(c5867i.m6999b(), c5867i.m6998c(), (C5858i) this.f23050b.get(i));
                return;
            default:
                return;
        }
        linearLayout.setOnClickListener(onClickListener);
    }
}
