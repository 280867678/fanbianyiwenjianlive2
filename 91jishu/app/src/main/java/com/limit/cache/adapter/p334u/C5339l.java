package com.limit.cache.adapter.p334u;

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
import com.limit.cache.adapter.HomeActressAdapter;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.adapter.MovieAdapterVertical;
import com.limit.cache.bean.Banner;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.StarRecommend;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5472d;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.fragment.home.C5648a;
import com.limit.cache.p342ui.fragment.home.p343b.AbstractC5649a;
import com.limit.cache.p342ui.fragment.home.p343b.C5652c;
import com.limit.cache.p342ui.fragment.home.p343b.C5653d;
import com.limit.cache.p342ui.fragment.home.p343b.C5654e;
import com.limit.cache.p342ui.fragment.home.p343b.C5655f;
import com.limit.cache.p342ui.fragment.home.p343b.C5656g;
import com.limit.cache.p342ui.fragment.home.p343b.C5657h;
import com.limit.cache.p342ui.fragment.home.p343b.EnumC5650b;
import com.limit.cache.p342ui.fragment.home.p344c.AbstractC5658a;
import com.limit.cache.p342ui.fragment.home.p344c.C5659b;
import com.limit.cache.p342ui.fragment.home.p344c.C5660c;
import com.limit.cache.p342ui.fragment.home.p344c.C5661d;
import com.limit.cache.p342ui.fragment.home.p344c.C5662e;
import com.limit.cache.p342ui.fragment.home.p344c.C5663f;
import com.limit.cache.p342ui.fragment.home.p344c.C5664g;
import com.limit.cache.p342ui.fragment.home.p344c.C5665h;
import com.limit.cache.p342ui.page.main.HomeMoreActivity;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.limit.cache.p342ui.page.main.StarDetailActivity;
import com.limit.cache.p342ui.page.main.StarsActivity;
import com.p481cw.p482x173d658.R;
import com.stx.xhb.xbanner.XBanner;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6475am;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.C7134i;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7283c;

/* renamed from: com.limit.cache.adapter.u.l */
/* loaded from: classes.dex */
public final class C5339l extends RecyclerView.AbstractC0679h<AbstractC5658a> {

    /* renamed from: a */
    private final Fragment f22798a;

    /* renamed from: b */
    private List<? extends AbstractC5649a> f22799b = new ArrayList();

    /* renamed from: com.limit.cache.adapter.u.l$a */
    /* loaded from: classes.dex */
    public /* synthetic */ class C5340a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f22800a;

        static {
            int[] iArr = new int[EnumC5650b.values().length];
            iArr[EnumC5650b.VIEW_1.ordinal()] = 1;
            iArr[EnumC5650b.VIEW_2.ordinal()] = 2;
            iArr[EnumC5650b.VIEW_3.ordinal()] = 3;
            iArr[EnumC5650b.VIEW_4.ordinal()] = 4;
            iArr[EnumC5650b.VIEW_6.ordinal()] = 5;
            iArr[EnumC5650b.VIEW_8.ordinal()] = 6;
            iArr[EnumC5650b.VIEW_0_EMPTY.ordinal()] = 7;
            f22800a = iArr;
        }
    }

    /* renamed from: com.limit.cache.adapter.u.l$b */
    /* loaded from: classes.dex */
    public static final class C5341b extends AbstractC5471c<ListEntity<Movies>> {

        /* renamed from: d */
        final /* synthetic */ C5654e f22801d;

        /* renamed from: e */
        final /* synthetic */ C5339l f22802e;

        /* renamed from: f */
        final /* synthetic */ C5662e f22803f;

        /* renamed from: g */
        final /* synthetic */ Context f22804g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5341b(C5654e c5654e, C5339l c5339l, C5662e c5662e, Context context) {
            super((Activity) context, true);
            this.f22801d = c5654e;
            this.f22802e = c5339l;
            this.f22803f = c5662e;
            this.f22804g = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            if (listEntity != null) {
                List<Movies> list = listEntity.getList();
                if (!(list != null && list.isEmpty())) {
                    List<Movies> list2 = listEntity.getList();
                    ArrayList<Movies> arrayList = new ArrayList<>();
                    ArrayList arrayList2 = new ArrayList();
                    C7283c m1980g = list2 == null ? null : C7170l.m1980g(list2);
                    C7261l.m1865c(m1980g);
                    int m1820b = m1980g.m1820b();
                    int m1819c = m1980g.m1819c();
                    if (m1820b <= m1819c) {
                        while (true) {
                            int i = m1820b + 1;
                            Movies movies = list2.get(m1820b);
                            C7261l.m1865c(movies);
                            if (m1820b == 0) {
                                arrayList.add(movies);
                            } else {
                                arrayList2.add(movies);
                            }
                            if (m1820b == m1819c) {
                                break;
                            }
                            m1820b = i;
                        }
                    }
                    this.f22801d.m6526j(arrayList);
                    this.f22801d.m6528h(arrayList2);
                    C5654e c5654e = this.f22801d;
                    c5654e.m6527i(c5654e.m6532d() + 1);
                    this.f22802e.m7705C(this.f22803f.f23539d, this.f22801d.m6529g(), 0, 1);
                    this.f22802e.m7705C(this.f22803f.f23540e, this.f22801d.m6533c(), this.f22801d.m6531e(), 2);
                    return;
                }
            }
            this.f22801d.m6527i(1);
        }
    }

    /* renamed from: com.limit.cache.adapter.u.l$c */
    /* loaded from: classes.dex */
    public static final class C5342c extends AbstractC5471c<ListEntity<Movies>> {

        /* renamed from: d */
        final /* synthetic */ C5655f f22805d;

        /* renamed from: e */
        final /* synthetic */ C5339l f22806e;

        /* renamed from: f */
        final /* synthetic */ C5663f f22807f;

        /* renamed from: g */
        final /* synthetic */ Context f22808g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5342c(C5655f c5655f, C5339l c5339l, C5663f c5663f, Context context) {
            super((Activity) context, true);
            this.f22805d = c5655f;
            this.f22806e = c5339l;
            this.f22807f = c5663f;
            this.f22808g = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            if (listEntity != null) {
                List<Movies> list = listEntity.getList();
                boolean z = false;
                if (list != null && list.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    List<Movies> list2 = listEntity.getList();
                    ArrayList arrayList = new ArrayList();
                    C7283c m1980g = list2 == null ? null : C7170l.m1980g(list2);
                    C7261l.m1865c(m1980g);
                    int m1820b = m1980g.m1820b();
                    int m1819c = m1980g.m1819c();
                    if (m1820b <= m1819c) {
                        while (true) {
                            int i = m1820b + 1;
                            Movies movies = list2.get(m1820b);
                            C7261l.m1865c(movies);
                            arrayList.add(movies);
                            if (m1820b == m1819c) {
                                break;
                            }
                            m1820b = i;
                        }
                    }
                    this.f22805d.m6520g(arrayList);
                    C5655f c5655f = this.f22805d;
                    c5655f.m6519h(c5655f.m6523d() + 1);
                    this.f22806e.m7705C(this.f22807f.f23544d, this.f22805d.m6524c(), this.f22805d.m6522e(), 2);
                    return;
                }
            }
            this.f22805d.m6519h(1);
        }
    }

    /* renamed from: com.limit.cache.adapter.u.l$d */
    /* loaded from: classes.dex */
    public static final class C5343d implements ViewPager.AbstractC0828j {
        C5343d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: a */
        public void mo4875a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: c */
        public void mo4874c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
        /* renamed from: d */
        public void mo4873d(int i) {
        }
    }

    public C5339l(Fragment fragment) {
        C7261l.m1863e(fragment, "fragment");
        this.f22798a = fragment;
    }

    /* renamed from: C */
    public final void m7705C(final RecyclerView recyclerView, List<? extends Movies> list, int i, int i2) {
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
        movieAdapterVertical.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.adapter.u.a
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                C5339l.m7704D(movieAdapterVertical, recyclerView, baseQuickAdapter, view, i3);
            }
        });
        movieAdapterVertical.setNewData(list);
    }

    /* renamed from: D */
    public static final void m7704D(BaseQuickAdapter baseQuickAdapter, RecyclerView recyclerView, BaseQuickAdapter baseQuickAdapter2, View view, int i) {
        C7261l.m1863e(baseQuickAdapter, "$quickAdapter");
        C7261l.m1863e(recyclerView, "$recyclerView");
        Object obj = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Movies");
        MoviesDetailActivity.f23811A.m6184a(recyclerView.getContext(), ((Movies) obj).getId());
    }

    /* renamed from: E */
    private final void m7703E(final RecyclerView recyclerView, List<StarRecommend> list) {
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        HomeActressAdapter homeActressAdapter = new HomeActressAdapter(R.layout.item_actress_hor, new ArrayList());
        recyclerView.setAdapter(homeActressAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        homeActressAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.adapter.u.i
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                C5339l.m7702F(recyclerView, baseQuickAdapter, view, i);
            }
        });
        homeActressAdapter.setNewData(list);
    }

    /* renamed from: F */
    public static final void m7702F(RecyclerView recyclerView, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(recyclerView, "$recyclerView");
        C7261l.m1863e(baseQuickAdapter, "adapter");
        StarRecommend starRecommend = (StarRecommend) baseQuickAdapter.getItem(i);
        Bundle bundle = new Bundle();
        String str = null;
        bundle.putString("id", starRecommend == null ? null : starRecommend.getId());
        if (starRecommend != null) {
            str = starRecommend.getAvatar();
        }
        bundle.putString("avatar", str);
        C5377i.m7523O(recyclerView.getContext(), StarDetailActivity.class, bundle);
    }

    /* renamed from: b */
    private final void m7700b(Context context, int i, int i2, C5662e c5662e, C5654e c5654e) {
        C5482i.m7101b().m7122w0(i2, i).m2454k(C1477v.m20621f((RxAppCompatActivity) context)).mo2376d(new C5341b(c5654e, this, c5662e, context));
    }

    /* renamed from: c */
    private final void m7699c(Context context, int i, int i2, C5663f c5663f, C5655f c5655f) {
        C5482i.m7101b().m7122w0(i2, i).m2454k(C1477v.m20621f((RxAppCompatActivity) context)).mo2376d(new C5342c(c5655f, this, c5663f, context));
    }

    /* renamed from: d */
    private final void m7698d(Context context, String str, int i, Integer num) {
        Intent intent = new Intent(context, HomeMoreActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("id", i);
        intent.putExtra("pic_type", num);
        context.startActivity(intent);
    }

    /* renamed from: e */
    private final void m7697e(Activity activity, Object obj) {
        Banner banner = (Banner) obj;
        C5377i.m7502l(activity, banner.getUrl(), banner.getTitle(), true);
        C5472d.f23102a.m7112a(activity, String.valueOf(banner.getId()));
    }

    /* renamed from: r */
    public static final void m7684r(C5339l c5339l, XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(c5339l, "this$0");
        C7261l.m1863e(xBanner, "banner");
        C7261l.m1863e(obj, "model");
        c5339l.m7697e((Activity) xBanner.getContext(), obj);
    }

    /* renamed from: s */
    public static final void m7683s(XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(obj, "model");
        ImageView imageView = (ImageView) view;
        if (imageView != null) {
            imageView.setBackgroundResource(R.drawable.default_image_oval);
        }
        C1445c.f6845a.m20702f(imageView, ((Banner) obj).getPic());
    }

    /* renamed from: t */
    public static final void m7682t(C5339l c5339l, XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(c5339l, "this$0");
        C7261l.m1863e(xBanner, "banner");
        C7261l.m1863e(obj, "model");
        c5339l.m7697e((Activity) xBanner.getContext(), obj);
    }

    /* renamed from: u */
    public static final void m7681u(XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(obj, "model");
        C1445c.f6845a.m20702f((ImageView) view, ((Banner) obj).getPic());
    }

    /* renamed from: v */
    public static final void m7680v(C5339l c5339l, C5654e c5654e, View view) {
        C7261l.m1863e(c5339l, "this$0");
        C7261l.m1863e(c5654e, "$dataThree");
        C7261l.m1863e(view, C6475am.f26137aE);
        Context context = view.getContext();
        C7261l.m1864d(context, "v.context");
        c5339l.m7698d(context, c5654e.m6530f(), c5654e.m6534b(), Integer.valueOf(c5654e.m6531e()));
    }

    /* renamed from: w */
    public static final void m7679w(C5339l c5339l, C5654e c5654e, C5662e c5662e, View view) {
        C7261l.m1863e(c5339l, "this$0");
        C7261l.m1863e(c5654e, "$dataThree");
        C7261l.m1863e(c5662e, "$data3");
        C7261l.m1863e(view, C6475am.f26137aE);
        Context context = view.getContext();
        C7261l.m1864d(context, "v.context");
        c5339l.m7700b(context, c5654e.m6534b(), c5654e.m6532d(), c5662e, c5654e);
    }

    /* renamed from: x */
    public static final void m7678x(C5339l c5339l, C5655f c5655f, View view) {
        C7261l.m1863e(c5339l, "this$0");
        C7261l.m1863e(c5655f, "$data4");
        C7261l.m1863e(view, C6475am.f26137aE);
        Context context = view.getContext();
        C7261l.m1864d(context, "v.context");
        c5339l.m7698d(context, c5655f.m6521f(), c5655f.m6525b(), Integer.valueOf(c5655f.m6522e()));
    }

    /* renamed from: y */
    public static final void m7677y(C5339l c5339l, C5655f c5655f, C5663f c5663f, View view) {
        C7261l.m1863e(c5339l, "this$0");
        C7261l.m1863e(c5655f, "$data4");
        C7261l.m1863e(c5663f, "$vh4");
        C7261l.m1863e(view, C6475am.f26137aE);
        Context context = view.getContext();
        C7261l.m1864d(context, "v.context");
        c5339l.m7699c(context, c5655f.m6525b(), c5655f.m6523d(), c5663f, c5655f);
    }

    /* renamed from: z */
    public static final void m7676z(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        C5377i.m7524N((Activity) view.getContext(), StarsActivity.class);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: A */
    public AbstractC5658a mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        C7261l.m1863e(viewGroup, "parent");
        switch (C5340a.f22800a[EnumC5650b.Companion.m6537a(i).ordinal()]) {
            case 1:
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_1_banner, viewGroup, false);
                C7261l.m1864d(inflate, "from(parent.context).inflate(R.layout.home_item_1_banner, parent, false)");
                return new C5660c(inflate, EnumC5650b.VIEW_1);
            case 2:
                View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_2_ad, viewGroup, false);
                C7261l.m1864d(inflate2, "from(parent.context).inflate(R.layout.home_item_2_ad, parent, false)");
                return new C5661d(inflate2, EnumC5650b.VIEW_2);
            case 3:
                View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_3_video, viewGroup, false);
                C7261l.m1864d(inflate3, "from(parent.context).inflate(R.layout.home_item_3_video, parent, false)");
                return new C5662e(inflate3, EnumC5650b.VIEW_3);
            case 4:
                View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_4_video, viewGroup, false);
                C7261l.m1864d(inflate4, "from(parent.context).inflate(R.layout.home_item_4_video, parent, false)");
                return new C5663f(inflate4, EnumC5650b.VIEW_4);
            case 5:
                View inflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_6_start, viewGroup, false);
                C7261l.m1864d(inflate5, "from(parent.context).inflate(R.layout.home_item_6_start, parent, false)");
                return new C5664g(inflate5, EnumC5650b.VIEW_6);
            case 6:
                View inflate6 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_8_notify, viewGroup, false);
                C7261l.m1864d(inflate6, "from(parent.context)\n                            .inflate(R.layout.home_item_8_notify, parent, false)");
                return new C5665h(inflate6, EnumC5650b.VIEW_8);
            case 7:
                View inflate7 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_empty, viewGroup, false);
                C7261l.m1864d(inflate7, "from(parent.context).inflate(R.layout.home_item_empty, parent, false)");
                return new C5659b(inflate7, EnumC5650b.VIEW_0_EMPTY);
            default:
                throw new C7134i();
        }
    }

    /* renamed from: B */
    public final void m7706B(List<? extends AbstractC5649a> list) {
        C7261l.m1863e(list, "dataList");
        this.f22799b = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f22799b.isEmpty() ^ true ? this.f22799b.size() + 1 : this.f22799b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemViewType(int i) {
        int m1979h;
        m1979h = C7170l.m1979h(this.f22799b);
        return i == m1979h + 1 ? EnumC5650b.VIEW_0_EMPTY.getCodeType() : this.f22799b.get(i).mo6515a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: q */
    public void onBindViewHolder(AbstractC5658a abstractC5658a, int i) {
        LinearLayout linearLayout;
        View.OnClickListener onClickListener;
        C7261l.m1863e(abstractC5658a, "holder");
        EnumC5650b m6513a = abstractC5658a.m6513a();
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        switch (m6513a == null ? -1 : C5340a.f22800a[m6513a.ordinal()]) {
            case 1:
                XBanner xBanner = ((C5660c) abstractC5658a).f23535c;
                xBanner.setOnItemClickListener(new XBanner.AbstractC6314c() { // from class: com.limit.cache.adapter.u.b
                    {
                        C5339l.this = this;
                    }

                    @Override // com.stx.xhb.xbanner.XBanner.AbstractC6314c
                    /* renamed from: a */
                    public final void mo4850a(XBanner xBanner2, Object obj, View view, int i3) {
                        C5339l.m7684r(C5339l.this, xBanner2, obj, view, i3);
                    }
                });
                xBanner.m4856u(C5332e.f22788a);
                C5652c c5652c = (C5652c) this.f22799b.get(i);
                if (c5652c.m6536b().size() > 1) {
                    z = true;
                }
                xBanner.setAutoPlayAble(z);
                xBanner.m4852y(R.layout.xbanner_item_image, c5652c.m6536b());
                return;
            case 2:
                XBanner xBanner2 = ((C5661d) abstractC5658a).f23536c;
                xBanner2.setOnItemClickListener(new XBanner.AbstractC6314c() { // from class: com.limit.cache.adapter.u.g
                    {
                        C5339l.this = this;
                    }

                    @Override // com.stx.xhb.xbanner.XBanner.AbstractC6314c
                    /* renamed from: a */
                    public final void mo4850a(XBanner xBanner3, Object obj, View view, int i3) {
                        C5339l.m7682t(C5339l.this, xBanner3, obj, view, i3);
                    }
                });
                xBanner2.m4856u(C5335h.f22791a);
                C5653d c5653d = (C5653d) this.f22799b.get(i);
                if (c5653d.m6535b().size() > 1) {
                    z2 = true;
                }
                xBanner2.setAutoPlayAble(z2);
                xBanner2.m4852y(R.layout.xbanner_item_image, c5653d.m6535b());
                xBanner2.setOnPageChangeListener(new C5343d());
                return;
            case 3:
                final C5662e c5662e = (C5662e) abstractC5658a;
                final C5654e c5654e = (C5654e) this.f22799b.get(i);
                m7705C(c5662e.f23539d, c5654e.m6529g(), 0, 1);
                m7705C(c5662e.f23540e, c5654e.m6533c(), c5654e.m6531e(), 2);
                c5662e.f23538c.setText(c5654e.m6530f());
                c5662e.f23542g.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.u.c
                    {
                        C5339l.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5339l.m7680v(C5339l.this, c5654e, view);
                    }
                });
                linearLayout = c5662e.f23541f;
                onClickListener = new View.OnClickListener() { // from class: com.limit.cache.adapter.u.j
                    {
                        C5339l.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5339l.m7679w(C5339l.this, c5654e, c5662e, view);
                    }
                };
                break;
            case 4:
                final C5663f c5663f = (C5663f) abstractC5658a;
                final C5655f c5655f = (C5655f) this.f22799b.get(i);
                m7705C(c5663f.f23544d, c5655f.m6524c(), c5655f.m6522e(), 2);
                c5663f.f23543c.setText(c5655f.m6521f());
                c5663f.f23546f.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.u.k
                    {
                        C5339l.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5339l.m7678x(C5339l.this, c5655f, view);
                    }
                });
                linearLayout = c5663f.f23545e;
                onClickListener = new View.OnClickListener() { // from class: com.limit.cache.adapter.u.d
                    {
                        C5339l.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5339l.m7677y(C5339l.this, c5655f, c5663f, view);
                    }
                };
                break;
            case 5:
                C5664g c5664g = (C5664g) abstractC5658a;
                C5656g c5656g = (C5656g) this.f22799b.get(i);
                m7703E(c5664g.f23549e, c5656g.m6518b());
                c5664g.f23547c.setText(c5656g.m6516d());
                c5664g.f23548d.setOnClickListener(View$OnClickListenerC5333f.f22789a);
                TextView textView = c5664g.f23548d;
                if (c5656g.m6517c() != 1) {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                return;
            case 6:
                C5665h c5665h = (C5665h) abstractC5658a;
                C5648a.f23515a.m6538a(c5665h.m6512b(), c5665h.m6511c(), (C5657h) this.f22799b.get(i));
                return;
            default:
                return;
        }
        linearLayout.setOnClickListener(onClickListener);
    }
}
