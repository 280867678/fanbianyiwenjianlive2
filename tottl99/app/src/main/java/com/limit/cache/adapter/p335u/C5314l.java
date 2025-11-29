package com.limit.cache.adapter.p335u;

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
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5446d;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.fragment.home.C5622a;
import com.limit.cache.p343ui.fragment.home.p344b.AbstractC5623a;
import com.limit.cache.p343ui.fragment.home.p344b.C5626c;
import com.limit.cache.p343ui.fragment.home.p344b.C5627d;
import com.limit.cache.p343ui.fragment.home.p344b.C5628e;
import com.limit.cache.p343ui.fragment.home.p344b.C5629f;
import com.limit.cache.p343ui.fragment.home.p344b.C5630g;
import com.limit.cache.p343ui.fragment.home.p344b.C5631h;
import com.limit.cache.p343ui.fragment.home.p344b.EnumC5624b;
import com.limit.cache.p343ui.fragment.home.p345c.AbstractC5632a;
import com.limit.cache.p343ui.fragment.home.p345c.C5633b;
import com.limit.cache.p343ui.fragment.home.p345c.C5634c;
import com.limit.cache.p343ui.fragment.home.p345c.C5635d;
import com.limit.cache.p343ui.fragment.home.p345c.C5636e;
import com.limit.cache.p343ui.fragment.home.p345c.C5637f;
import com.limit.cache.p343ui.fragment.home.p345c.C5638g;
import com.limit.cache.p343ui.fragment.home.p345c.C5639h;
import com.limit.cache.p343ui.page.main.HomeMoreActivity;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.limit.cache.p343ui.page.main.StarDetailActivity;
import com.limit.cache.p343ui.page.main.StarsActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.stx.xhb.xbanner.XBanner;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.C7107i;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7256c;

/* renamed from: com.limit.cache.adapter.u.l */
/* loaded from: classes.dex */
public final class C5314l extends RecyclerView.AbstractC0662h<AbstractC5632a> {

    /* renamed from: a */
    private final Fragment f20645a;

    /* renamed from: b */
    private List<? extends AbstractC5623a> f20646b = new ArrayList();

    /* renamed from: com.limit.cache.adapter.u.l$a */
    /* loaded from: classes.dex */
    public /* synthetic */ class C5315a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20647a;

        static {
            int[] iArr = new int[EnumC5624b.values().length];
            iArr[EnumC5624b.VIEW_1.ordinal()] = 1;
            iArr[EnumC5624b.VIEW_2.ordinal()] = 2;
            iArr[EnumC5624b.VIEW_3.ordinal()] = 3;
            iArr[EnumC5624b.VIEW_4.ordinal()] = 4;
            iArr[EnumC5624b.VIEW_6.ordinal()] = 5;
            iArr[EnumC5624b.VIEW_8.ordinal()] = 6;
            iArr[EnumC5624b.VIEW_0_EMPTY.ordinal()] = 7;
            f20647a = iArr;
        }
    }

    /* renamed from: com.limit.cache.adapter.u.l$b */
    /* loaded from: classes.dex */
    public static final class C5316b extends AbstractC5445c<ListEntity<Movies>> {

        /* renamed from: d */
        final /* synthetic */ C5628e f20648d;

        /* renamed from: e */
        final /* synthetic */ C5314l f20649e;

        /* renamed from: f */
        final /* synthetic */ C5636e f20650f;

        /* renamed from: g */
        final /* synthetic */ Context f20651g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5316b(C5628e c5628e, C5314l c5314l, C5636e c5636e, Context context) {
            super((Activity) context, true);
            this.f20648d = c5628e;
            this.f20649e = c5314l;
            this.f20650f = c5636e;
            this.f20651g = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            if (listEntity != null) {
                List<Movies> list = listEntity.getList();
                if (!(list != null && list.isEmpty())) {
                    List<Movies> list2 = listEntity.getList();
                    ArrayList<Movies> arrayList = new ArrayList<>();
                    ArrayList arrayList2 = new ArrayList();
                    C7256c m30486g = list2 == null ? null : C7143l.m30486g(list2);
                    C7234l.m30615c(m30486g);
                    int mo25046b = m30486g.mo25046b();
                    int mo25047c = m30486g.mo25047c();
                    if (mo25046b <= mo25047c) {
                        while (true) {
                            int i = mo25046b + 1;
                            Movies movies = list2.get(mo25046b);
                            C7234l.m30615c(movies);
                            if (mo25046b == 0) {
                                arrayList.add(movies);
                            } else {
                                arrayList2.add(movies);
                            }
                            if (mo25046b == mo25047c) {
                                break;
                            }
                            mo25046b = i;
                        }
                    }
                    this.f20648d.mo21329j(arrayList);
                    this.f20648d.mo21327h(arrayList2);
                    C5628e c5628e = this.f20648d;
                    c5628e.mo21328i(c5628e.mo21323d() + 1);
                    this.f20649e.m23554C(this.f20650f.f21387d, this.f20648d.mo21326g(), 0, 1);
                    this.f20649e.m23554C(this.f20650f.f21388e, this.f20648d.mo21322c(), this.f20648d.mo21324e(), 2);
                    return;
                }
            }
            this.f20648d.mo21328i(1);
        }
    }

    /* renamed from: com.limit.cache.adapter.u.l$c */
    /* loaded from: classes.dex */
    public static final class C5317c extends AbstractC5445c<ListEntity<Movies>> {

        /* renamed from: d */
        final /* synthetic */ C5629f f20652d;

        /* renamed from: e */
        final /* synthetic */ C5314l f20653e;

        /* renamed from: f */
        final /* synthetic */ C5637f f20654f;

        /* renamed from: g */
        final /* synthetic */ Context f20655g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5317c(C5629f c5629f, C5314l c5314l, C5637f c5637f, Context context) {
            super((Activity) context, true);
            this.f20652d = c5629f;
            this.f20653e = c5314l;
            this.f20654f = c5637f;
            this.f20655g = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            if (listEntity != null) {
                List<Movies> list = listEntity.getList();
                boolean z = false;
                if (list != null && list.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    List<Movies> list2 = listEntity.getList();
                    ArrayList arrayList = new ArrayList();
                    C7256c m30486g = list2 == null ? null : C7143l.m30486g(list2);
                    C7234l.m30615c(m30486g);
                    int mo25046b = m30486g.mo25046b();
                    int mo25047c = m30486g.mo25047c();
                    if (mo25046b <= mo25047c) {
                        while (true) {
                            int i = mo25046b + 1;
                            Movies movies = list2.get(mo25046b);
                            C7234l.m30615c(movies);
                            arrayList.add(movies);
                            if (mo25046b == mo25047c) {
                                break;
                            }
                            mo25046b = i;
                        }
                    }
                    this.f20652d.mo21335g(arrayList);
                    C5629f c5629f = this.f20652d;
                    c5629f.mo21336h(c5629f.mo21332d() + 1);
                    this.f20653e.m23554C(this.f20654f.f21392d, this.f20652d.mo21331c(), this.f20652d.mo21333e(), 2);
                    return;
                }
            }
            this.f20652d.mo21336h(1);
        }
    }

    /* renamed from: com.limit.cache.adapter.u.l$d */
    /* loaded from: classes.dex */
    public static final class C5318d implements ViewPager.AbstractC0811j {
        C5318d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: a */
        public void mo4844a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: c */
        public void mo4846c(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
        /* renamed from: d */
        public void mo4847d(int i) {
        }
    }

    public C5314l(Fragment fragment) {
        C7234l.m30617e(fragment, "fragment");
        this.f20645a = fragment;
    }

    /* renamed from: C */
    public final void m23554C(final RecyclerView recyclerView, List<? extends Movies> list, int i, int i2) {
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
                C5314l.m23555D(movieAdapterVertical, recyclerView, baseQuickAdapter, view, i3);
            }
        });
        movieAdapterVertical.setNewData(list);
    }

    /* renamed from: D */
    public static final void m23555D(BaseQuickAdapter baseQuickAdapter, RecyclerView recyclerView, BaseQuickAdapter baseQuickAdapter2, View view, int i) {
        C7234l.m30617e(baseQuickAdapter, "$quickAdapter");
        C7234l.m30617e(recyclerView, "$recyclerView");
        Object obj = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Movies");
        MoviesDetailActivity.f21659A.mo21475a(recyclerView.getContext(), ((Movies) obj).getId());
    }

    /* renamed from: E */
    private final void m23556E(final RecyclerView recyclerView, List<StarRecommend> list) {
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        HomeActressAdapter homeActressAdapter = new HomeActressAdapter(R.layout.item_actress_hor, new ArrayList());
        recyclerView.setAdapter(homeActressAdapter);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        homeActressAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.adapter.u.i
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                C5314l.m23557F(recyclerView, baseQuickAdapter, view, i);
            }
        });
        homeActressAdapter.setNewData(list);
    }

    /* renamed from: F */
    public static final void m23557F(RecyclerView recyclerView, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(recyclerView, "$recyclerView");
        C7234l.m30617e(baseQuickAdapter, "adapter");
        StarRecommend starRecommend = (StarRecommend) baseQuickAdapter.getItem(i);
        Bundle bundle = new Bundle();
        String str = null;
        bundle.putString("id", starRecommend == null ? null : starRecommend.getId());
        if (starRecommend != null) {
            str = starRecommend.getAvatar();
        }
        bundle.putString("avatar", str);
        C5352i.m23813O(recyclerView.getContext(), StarDetailActivity.class, bundle);
    }

    /* renamed from: b */
    private final void m23559b(Context context, int i, int i2, C5636e c5636e, C5628e c5628e) {
        C5456i.m24297b().mo21069w0(i2, i).mo24599k(C1459v.m7424f((RxAppCompatActivity) context)).mo24598d(new C5316b(c5628e, this, c5636e, context));
    }

    /* renamed from: c */
    private final void m23560c(Context context, int i, int i2, C5637f c5637f, C5629f c5629f) {
        C5456i.m24297b().mo21069w0(i2, i).mo24599k(C1459v.m7424f((RxAppCompatActivity) context)).mo24598d(new C5317c(c5629f, this, c5637f, context));
    }

    /* renamed from: d */
    private final void m23561d(Context context, String str, int i, Integer num) {
        Intent intent = new Intent(context, HomeMoreActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("id", i);
        intent.putExtra("pic_type", num);
        context.startActivity(intent);
    }

    /* renamed from: e */
    private final void m23562e(Activity activity, Object obj) {
        Banner banner = (Banner) obj;
        C5352i.m23834l(activity, banner.getUrl(), banner.getTitle(), true);
        C5446d.f20950a.mo21078a(activity, String.valueOf(banner.getId()));
    }

    /* renamed from: r */
    public static final void m23574r(C5314l c5314l, XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(c5314l, "this$0");
        C7234l.m30617e(xBanner, "banner");
        C7234l.m30617e(obj, "model");
        c5314l.m23562e((Activity) xBanner.getContext(), obj);
    }

    /* renamed from: s */
    public static final void m23575s(XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(obj, "model");
        ImageView imageView = (ImageView) view;
        if (imageView != null) {
            imageView.setBackgroundResource(R.drawable.default_image_oval);
        }
        C1427c.f6839a.mo6742f(imageView, ((Banner) obj).getPic());
    }

    /* renamed from: t */
    public static final void m23576t(C5314l c5314l, XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(c5314l, "this$0");
        C7234l.m30617e(xBanner, "banner");
        C7234l.m30617e(obj, "model");
        c5314l.m23562e((Activity) xBanner.getContext(), obj);
    }

    /* renamed from: u */
    public static final void m23577u(XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(obj, "model");
        C1427c.f6839a.mo6742f((ImageView) view, ((Banner) obj).getPic());
    }

    /* renamed from: v */
    public static final void m23578v(C5314l c5314l, C5628e c5628e, View view) {
        C7234l.m30617e(c5314l, "this$0");
        C7234l.m30617e(c5628e, "$dataThree");
        C7234l.m30617e(view, C6448am.f23976aE);
        Context context = view.getContext();
        C7234l.m30616d(context, "v.context");
        c5314l.m23561d(context, c5628e.mo21325f(), c5628e.mo21321b(), Integer.valueOf(c5628e.mo21324e()));
    }

    /* renamed from: w */
    public static final void m23579w(C5314l c5314l, C5628e c5628e, C5636e c5636e, View view) {
        C7234l.m30617e(c5314l, "this$0");
        C7234l.m30617e(c5628e, "$dataThree");
        C7234l.m30617e(c5636e, "$data3");
        C7234l.m30617e(view, C6448am.f23976aE);
        Context context = view.getContext();
        C7234l.m30616d(context, "v.context");
        c5314l.m23559b(context, c5628e.mo21321b(), c5628e.mo21323d(), c5636e, c5628e);
    }

    /* renamed from: x */
    public static final void m23580x(C5314l c5314l, C5629f c5629f, View view) {
        C7234l.m30617e(c5314l, "this$0");
        C7234l.m30617e(c5629f, "$data4");
        C7234l.m30617e(view, C6448am.f23976aE);
        Context context = view.getContext();
        C7234l.m30616d(context, "v.context");
        c5314l.m23561d(context, c5629f.mo21334f(), c5629f.mo21330b(), Integer.valueOf(c5629f.mo21333e()));
    }

    /* renamed from: y */
    public static final void m23581y(C5314l c5314l, C5629f c5629f, C5637f c5637f, View view) {
        C7234l.m30617e(c5314l, "this$0");
        C7234l.m30617e(c5629f, "$data4");
        C7234l.m30617e(c5637f, "$vh4");
        C7234l.m30617e(view, C6448am.f23976aE);
        Context context = view.getContext();
        C7234l.m30616d(context, "v.context");
        c5314l.m23560c(context, c5629f.mo21330b(), c5629f.mo21332d(), c5637f, c5629f);
    }

    /* renamed from: z */
    public static final void m23582z(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        C5352i.m23812N((Activity) view.getContext(), StarsActivity.class);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: A */
    public AbstractC5632a mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        C7234l.m30617e(viewGroup, "parent");
        switch (C5315a.f20647a[EnumC5624b.Companion.mo21318a(i).ordinal()]) {
            case 1:
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_1_banner, viewGroup, false);
                C7234l.m30616d(inflate, "from(parent.context).inflate(R.layout.home_item_1_banner, parent, false)");
                return new C5634c(inflate, EnumC5624b.VIEW_1);
            case 2:
                View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_2_ad, viewGroup, false);
                C7234l.m30616d(inflate2, "from(parent.context).inflate(R.layout.home_item_2_ad, parent, false)");
                return new C5635d(inflate2, EnumC5624b.VIEW_2);
            case 3:
                View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_3_video, viewGroup, false);
                C7234l.m30616d(inflate3, "from(parent.context).inflate(R.layout.home_item_3_video, parent, false)");
                return new C5636e(inflate3, EnumC5624b.VIEW_3);
            case 4:
                View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_4_video, viewGroup, false);
                C7234l.m30616d(inflate4, "from(parent.context).inflate(R.layout.home_item_4_video, parent, false)");
                return new C5637f(inflate4, EnumC5624b.VIEW_4);
            case 5:
                View inflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_6_start, viewGroup, false);
                C7234l.m30616d(inflate5, "from(parent.context).inflate(R.layout.home_item_6_start, parent, false)");
                return new C5638g(inflate5, EnumC5624b.VIEW_6);
            case 6:
                View inflate6 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_8_notify, viewGroup, false);
                C7234l.m30616d(inflate6, "from(parent.context)\n                            .inflate(R.layout.home_item_8_notify, parent, false)");
                return new C5639h(inflate6, EnumC5624b.VIEW_8);
            case 7:
                View inflate7 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.home_item_empty, viewGroup, false);
                C7234l.m30616d(inflate7, "from(parent.context).inflate(R.layout.home_item_empty, parent, false)");
                return new C5633b(inflate7, EnumC5624b.VIEW_0_EMPTY);
            default:
                throw new C7107i();
        }
    }

    /* renamed from: B */
    public final void mo19351B(List<? extends AbstractC5623a> list) {
        C7234l.m30617e(list, "dataList");
        this.f20646b = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        return this.f20646b.isEmpty() ^ true ? this.f20646b.size() + 1 : this.f20646b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemViewType(int i) {
        int m30487h;
        m30487h = C7143l.m30487h(this.f20646b);
        return i == m30487h + 1 ? EnumC5624b.VIEW_0_EMPTY.getCodeType() : this.f20646b.get(i).mo21315a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: q */
    public void onBindViewHolder(AbstractC5632a abstractC5632a, int i) {
        LinearLayout linearLayout;
        View.OnClickListener onClickListener;
        C7234l.m30617e(abstractC5632a, "holder");
        EnumC5624b mo21341a = abstractC5632a.mo21341a();
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        switch (mo21341a == null ? -1 : C5315a.f20647a[mo21341a.ordinal()]) {
            case 1:
                XBanner xBanner = ((C5634c) abstractC5632a).f21383c;
                xBanner.setOnItemClickListener(new XBanner.AbstractC6287c() { // from class: com.limit.cache.adapter.u.b
                    {
                        C5314l.this = this;
                    }

                    @Override // com.stx.xhb.xbanner.XBanner.AbstractC6287c
                    /* renamed from: a */
                    public final void mo19343a(XBanner xBanner2, Object obj, View view, int i3) {
                        C5314l.m23574r(C5314l.this, xBanner2, obj, view, i3);
                    }
                });
                xBanner.mo23221u(C5307e.f20635a);
                C5626c c5626c = (C5626c) this.f20646b.get(i);
                if (c5626c.mo21319b().size() > 1) {
                    z = true;
                }
                xBanner.setAutoPlayAble(z);
                xBanner.mo23223y(R.layout.xbanner_item_image, c5626c.mo21319b());
                return;
            case 2:
                XBanner xBanner2 = ((C5635d) abstractC5632a).f21384c;
                xBanner2.setOnItemClickListener(new XBanner.AbstractC6287c() { // from class: com.limit.cache.adapter.u.g
                    {
                        C5314l.this = this;
                    }

                    @Override // com.stx.xhb.xbanner.XBanner.AbstractC6287c
                    /* renamed from: a */
                    public final void mo19343a(XBanner xBanner3, Object obj, View view, int i3) {
                        C5314l.m23576t(C5314l.this, xBanner3, obj, view, i3);
                    }
                });
                xBanner2.mo23221u(C5310h.f20638a);
                C5627d c5627d = (C5627d) this.f20646b.get(i);
                if (c5627d.mo21320b().size() > 1) {
                    z2 = true;
                }
                xBanner2.setAutoPlayAble(z2);
                xBanner2.mo23223y(R.layout.xbanner_item_image, c5627d.mo21320b());
                xBanner2.setOnPageChangeListener(new C5318d());
                return;
            case 3:
                final C5636e c5636e = (C5636e) abstractC5632a;
                final C5628e c5628e = (C5628e) this.f20646b.get(i);
                m23554C(c5636e.f21387d, c5628e.mo21326g(), 0, 1);
                m23554C(c5636e.f21388e, c5628e.mo21322c(), c5628e.mo21324e(), 2);
                c5636e.f21386c.setText(c5628e.mo21325f());
                c5636e.f21390g.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.u.c
                    {
                        C5314l.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5314l.m23578v(C5314l.this, c5628e, view);
                    }
                });
                linearLayout = c5636e.f21389f;
                onClickListener = new View.OnClickListener() { // from class: com.limit.cache.adapter.u.j
                    {
                        C5314l.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5314l.m23579w(C5314l.this, c5628e, c5636e, view);
                    }
                };
                break;
            case 4:
                final C5637f c5637f = (C5637f) abstractC5632a;
                final C5629f c5629f = (C5629f) this.f20646b.get(i);
                m23554C(c5637f.f21392d, c5629f.mo21331c(), c5629f.mo21333e(), 2);
                c5637f.f21391c.setText(c5629f.mo21334f());
                c5637f.f21394f.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.u.k
                    {
                        C5314l.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5314l.m23580x(C5314l.this, c5629f, view);
                    }
                });
                linearLayout = c5637f.f21393e;
                onClickListener = new View.OnClickListener() { // from class: com.limit.cache.adapter.u.d
                    {
                        C5314l.this = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C5314l.m23581y(C5314l.this, c5629f, c5637f, view);
                    }
                };
                break;
            case 5:
                C5638g c5638g = (C5638g) abstractC5632a;
                C5630g c5630g = (C5630g) this.f20646b.get(i);
                m23556E(c5638g.f21397e, c5630g.mo21337b());
                c5638g.f21395c.setText(c5630g.mo21339d());
                c5638g.f21396d.setOnClickListener(View$OnClickListenerC5308f.f20636a);
                TextView textView = c5638g.f21396d;
                if (c5630g.mo21338c() != 1) {
                    i2 = 8;
                }
                textView.setVisibility(i2);
                return;
            case 6:
                C5639h c5639h = (C5639h) abstractC5632a;
                C5622a.f21363a.mo21314a(c5639h.mo21342b(), c5639h.mo21343c(), (C5631h) this.f20646b.get(i));
                return;
            default:
                return;
        }
        linearLayout.setOnClickListener(onClickListener);
    }
}
