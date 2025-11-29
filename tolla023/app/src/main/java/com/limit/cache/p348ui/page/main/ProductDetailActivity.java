package com.limit.cache.p348ui.page.main;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.ImageModel;
import com.basics.frame.bean.Movies;
import com.blankj.utilcode.util.C3463n;
import com.blankj.utilcode.util.C3495u;
import com.bumptech.glide.C3563k;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.bumptech.glide.p296r.C3985f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.gyf.immersionbar.C5160h;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductDetail;
import com.limit.cache.bean.ProductFollowEvent;
import com.limit.cache.dialog.ProductBottomDialog;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.page.main.ProductDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6817am;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1471d0;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;
import p421e.p422a.p423a.p424a.C7420b;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity */
/* loaded from: classes.dex */
public final class ProductDetailActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private MovieAdapter f24456A;

    /* renamed from: B */
    private int f24457B;

    /* renamed from: C */
    private int f24458C = 1;

    /* renamed from: D */
    private String f24459D;

    /* renamed from: u */
    private String f24460u;

    /* renamed from: v */
    private String f24461v;

    /* renamed from: w */
    private String f24462w;

    /* renamed from: x */
    private String f24463x;

    /* renamed from: y */
    private String f24464y;

    /* renamed from: z */
    private int f24465z;

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C6078a extends AbstractC5583c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6078a() {
            super(r2, true);
            ProductDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C7603l.m1980e(obj, "product");
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            int i = 1;
            if (productDetailActivity.f24465z == 0) {
                ProductDetailActivity.this.m6439w1(true);
                ProductDetailActivity productDetailActivity2 = ProductDetailActivity.this;
                C1467b0.m21713e(productDetailActivity2, productDetailActivity2.getString(R.string.product_subscribe));
            } else {
                ProductDetailActivity.this.m6439w1(false);
                ProductDetailActivity productDetailActivity3 = ProductDetailActivity.this;
                C1467b0.m21713e(productDetailActivity3, productDetailActivity3.getString(R.string.cancel_product_subscribe));
                i = 0;
            }
            productDetailActivity.f24465z = i;
            C8162c m177c = C8162c.m177c();
            String str = ProductDetailActivity.this.f24460u;
            C7603l.m1982c(str);
            int i2 = ProductDetailActivity.this.f24465z;
            String name = ProductDetailListActivity.class.getName();
            C7603l.m1981d(name, "ProductDetailListActivity::class.java.name");
            m177c.m168l(new ProductFollowEvent(str, i2, name));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C6079b extends AbstractC5583c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6079b() {
            super(r2, false);
            ProductDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            super.mo248a(th);
            MovieAdapter movieAdapter = ProductDetailActivity.this.f24456A;
            if (movieAdapter == null) {
                return;
            }
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            movieAdapter.setEmptyView(C1478j.m21690d(productDetailActivity, (RecyclerView) productDetailActivity.findViewById(R$id.recyclerView)));
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            C7603l.m1980e(listEntity, "moviesListEntity");
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            int i = R$id.mRefresh;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) productDetailActivity.findViewById(i);
            C7603l.m1982c(smartRefreshLayout);
            smartRefreshLayout.m5247r();
            if (listEntity.getList() == null) {
                MovieAdapter movieAdapter = ProductDetailActivity.this.f24456A;
                if (movieAdapter == null) {
                    return;
                }
                ProductDetailActivity productDetailActivity2 = ProductDetailActivity.this;
                movieAdapter.setEmptyView(C1478j.m21690d(productDetailActivity2, (RecyclerView) productDetailActivity2.findViewById(R$id.recyclerView)));
                return;
            }
            if (ProductDetailActivity.this.f24458C == 1) {
                MovieAdapter movieAdapter2 = ProductDetailActivity.this.f24456A;
                if (movieAdapter2 != null) {
                    movieAdapter2.setNewData(listEntity.getList());
                }
            } else {
                MovieAdapter movieAdapter3 = ProductDetailActivity.this.f24456A;
                if (movieAdapter3 != null) {
                    movieAdapter3.addData((Collection) listEntity.getList());
                }
            }
            MovieAdapter movieAdapter4 = ProductDetailActivity.this.f24456A;
            if (movieAdapter4 != null) {
                movieAdapter4.notifyDataSetChanged();
            }
            if (listEntity.getList().size() >= 10) {
                return;
            }
            ((SmartRefreshLayout) ProductDetailActivity.this.findViewById(i)).m5243v();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$c */
    /* loaded from: classes.dex */
    public static final class C6080c implements ViewPager.AbstractC0835j {
        C6080c() {
            ProductDetailActivity.this = r1;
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
            StringBuilder sb = new StringBuilder();
            sb.append(i + 1);
            sb.append('/');
            sb.append(((XBanner) ProductDetailActivity.this.findViewById(R$id.iv_top)).getRealCount());
            ((TextView) ProductDetailActivity.this.findViewById(R$id.tvPicIndex)).setText(sb.toString());
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$d */
    /* loaded from: classes.dex */
    public static final class C6081d extends AbstractC5583c<ProductDetail> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6081d() {
            super(r2, false);
            ProductDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: k */
        public void mo5480i(ProductDetail productDetail) {
            if (productDetail != null) {
                ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
                productDetailActivity.f24464y = productDetail.getTitle();
                productDetailActivity.f24461v = productDetail.getDescription();
                ((TextView) productDetailActivity.findViewById(R$id.tv_des)).setText(productDetail.getDescription());
                ((TextView) productDetailActivity.findViewById(R$id.tv_name)).setText(productDetail.getTitle());
                productDetailActivity.f24465z = productDetail.getIs_subscrib();
                productDetailActivity.f24459D = productDetail.getSubscribs();
                ((TextView) productDetailActivity.findViewById(R$id.mTitle)).setText(productDetail.getTitle());
                ((TextView) productDetailActivity.findViewById(R$id.tv_subscriber)).setText(C7603l.m1974k(productDetail.getSubscribs(), "人"));
                ((TextView) productDetailActivity.findViewById(R$id.tv_hot)).setText(C7603l.m1974k(productDetail.getPlays(), "播放量"));
                StringBuilder sb = new StringBuilder();
                sb.append(productDetail.getVideos());
                sb.append((char) 37096);
                ((TextView) productDetailActivity.findViewById(R$id.tv_works)).setText(sb.toString());
                ((TextView) productDetailActivity.findViewById(R$id.tv_tag)).setText(productDetail.getNation());
                productDetailActivity.f24457B = productDetail.getVideos();
                if (productDetail.getVideos() == 0) {
                    ((TextView) productDetailActivity.findViewById(R$id.tv_more)).setVisibility(8);
                } else {
                    int i = R$id.tv_more;
                    ((TextView) productDetailActivity.findViewById(i)).setVisibility(0);
                    ((TextView) productDetailActivity.findViewById(i)).setText(C7603l.m1974k(productDetailActivity.getString(R.string.all), Integer.valueOf(productDetailActivity.f24457B)));
                }
                C3563k<Drawable> mo8413a = ComponentCallbacks2C3509c.m15081w(productDetailActivity).mo8358w(new ImageModel(productDetail.getIcon())).mo8413a(C3985f.m13994q0(new C7420b(25, 2)));
                ImageView imageView = (ImageView) productDetailActivity.findViewById(R$id.iv_bg);
                C7603l.m1982c(imageView);
                mo8413a.m14929B0(imageView);
                List<Advertisment> middle_adv = productDetail.getMiddle_adv();
                C7603l.m1981d(middle_adv, "middleAdv");
                if (!middle_adv.isEmpty()) {
                    int i2 = R$id.iv_adv;
                    ((XBanner) productDetailActivity.findViewById(i2)).setVisibility(0);
                    ((XBanner) productDetailActivity.findViewById(i2)).setAutoPlayAble(middle_adv.size() > 1);
                    ((XBanner) productDetailActivity.findViewById(i2)).m4979y(R.layout.star_product_ad, middle_adv);
                } else {
                    ((XBanner) productDetailActivity.findViewById(R$id.iv_adv)).setVisibility(8);
                }
                int i3 = R$id.iv_top;
                ((XBanner) productDetailActivity.findViewById(i3)).setAutoPlayAble(productDetail.getPics().size() > 1);
                ((XBanner) productDetailActivity.findViewById(i3)).m4979y(R.layout.xbanner_item_image, productDetail.getPics());
                if (productDetail.getPics().size() > 1) {
                    ((TextView) productDetailActivity.findViewById(R$id.tvPicIndex)).setVisibility(0);
                } else {
                    ((TextView) productDetailActivity.findViewById(R$id.tvPicIndex)).setVisibility(8);
                }
            }
            ProductDetailActivity.this.m6437y1();
            ProductDetailActivity.this.m6438x1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$e */
    /* loaded from: classes.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC6082e implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC6082e() {
            ProductDetailActivity.this = r1;
        }

        /* renamed from: b */
        public static final void m6433b(ProductDetailActivity productDetailActivity, int i, int i2, int i3, int i4, AppBarLayout appBarLayout, int i5) {
            C7603l.m1980e(productDetailActivity, "this$0");
            C7603l.m1980e(appBarLayout, "appBarLayout");
            if (i5 == 0) {
                ((ConstraintLayout) productDetailActivity.findViewById(R$id.productView)).setVisibility(0);
                ((TextView) productDetailActivity.findViewById(R$id.mTitle)).setVisibility(0);
            } else if (Math.abs(i5) >= appBarLayout.getTotalScrollRange()) {
                ((TextView) productDetailActivity.findViewById(R$id.mTitle)).setVisibility(0);
                ((ConstraintLayout) productDetailActivity.findViewById(R$id.productView)).setVisibility(4);
            }
            int i6 = R$id.tv_follow;
            ViewGroup.LayoutParams layoutParams = ((TextView) productDetailActivity.findViewById(i6)).getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.CollapsingToolbarLayout.LayoutParams");
            CollapsingToolbarLayout.C4741c c4741c = (CollapsingToolbarLayout.C4741c) layoutParams;
            float abs = Math.abs(i5) / appBarLayout.getTotalScrollRange();
            c4741c.setMarginStart((int) (i + (i2 * abs)));
            ((FrameLayout.LayoutParams) c4741c).topMargin = i3 + ((int) (i4 * abs));
            ((TextView) productDetailActivity.findViewById(i6)).setLayoutParams(c4741c);
            ((TextView) productDetailActivity.findViewById(i6)).setVisibility(0);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            int i = R$id.app_bar;
            ((AppBarLayout) productDetailActivity.findViewById(i)).getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ProductDetailActivity productDetailActivity2 = ProductDetailActivity.this;
            int i2 = R$id.tv_name;
            final int right = ((TextView) productDetailActivity2.findViewById(i2)).getRight() + C1471d0.m21710a(ProductDetailActivity.this, 20);
            int top = ((ConstraintLayout) ProductDetailActivity.this.findViewById(R$id.productView)).getTop();
            ProductDetailActivity productDetailActivity3 = ProductDetailActivity.this;
            int i3 = R$id.tv_follow;
            final int height = (top - ((((TextView) productDetailActivity3.findViewById(i3)).getHeight() / 2) - (((TextView) ProductDetailActivity.this.findViewById(i2)).getHeight() / 2))) + C1471d0.m21710a(ProductDetailActivity.this, 5);
            final int m15130b = ((C3495u.m15130b() - ((TextView) ProductDetailActivity.this.findViewById(i3)).getWidth()) - C1471d0.m21710a(ProductDetailActivity.this, 10)) - right;
            final int m9291y = ((C5160h.m9291y(ProductDetailActivity.this) + (((ImageView) ProductDetailActivity.this.findViewById(R$id.iv_back)).getHeight() / 2)) - (((TextView) ProductDetailActivity.this.findViewById(i3)).getHeight() / 2)) - height;
            ViewGroup.LayoutParams layoutParams = ((TextView) ProductDetailActivity.this.findViewById(i3)).getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.CollapsingToolbarLayout.LayoutParams");
            CollapsingToolbarLayout.C4741c c4741c = (CollapsingToolbarLayout.C4741c) layoutParams;
            c4741c.setMarginStart(right);
            ((FrameLayout.LayoutParams) c4741c).topMargin = height;
            ((TextView) ProductDetailActivity.this.findViewById(i3)).setLayoutParams(c4741c);
            final ProductDetailActivity productDetailActivity4 = ProductDetailActivity.this;
            ((AppBarLayout) ProductDetailActivity.this.findViewById(i)).m11437b(new AppBarLayout.AbstractC4738e() { // from class: com.limit.cache.ui.page.main.e0
                @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4736c
                /* renamed from: a */
                public final void mo5214a(AppBarLayout appBarLayout, int i4) {
                    ProductDetailActivity.ViewTreeObserver$OnGlobalLayoutListenerC6082e.m6433b(productDetailActivity4, right, m15130b, height, m9291y, appBarLayout, i4);
                }
            });
        }
    }

    /* renamed from: d1 */
    private final void m6458d1() {
        C5594i.m7839b().m7873q0(this.f24460u).m2583k(C1493w.m21634f(this)).mo2505d(new C6078a());
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: e1 */
    private final void m6457e1() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f24460u = extras.getString("id");
            setTitle(extras.getString("title"));
            this.f24462w = extras.getString("icon");
            this.f24463x = extras.getString("image");
            this.f24459D = extras.getString("subscribes");
            this.f24465z = extras.getInt("isSub");
            ((TextView) findViewById(R$id.tv_subscriber)).setText(C7603l.m1974k(this.f24459D, "人"));
            ((TextView) findViewById(R$id.tv_hot)).setText(C7603l.m1974k(extras.getString("hots"), "播放量"));
            ((TextView) findViewById(R$id.tv_works)).setText(C7603l.m1974k(extras.getString("videos"), "部"));
            ((TextView) findViewById(R$id.tv_tag)).setText(extras.getString("nation"));
        }
        m6437y1();
        C1457d.f6844a.m21745f((ImageView) findViewById(R$id.iv_cover), TextUtils.isEmpty(this.f24462w) ? this.f24463x : this.f24462w);
        if (!TextUtils.isEmpty(this.f24462w)) {
            C3563k<Drawable> mo8413a = ComponentCallbacks2C3509c.m15081w(this).mo8358w(new ImageModel(this.f24462w)).mo8413a(C3985f.m13994q0(new C7420b(25, 1)));
            ImageView imageView = (ImageView) findViewById(R$id.iv_bg);
            C7603l.m1982c(imageView);
            mo8413a.m14929B0(imageView);
        }
    }

    /* renamed from: f1 */
    private final void m6456f1() {
        C5594i.m7839b().m7963F0("", "", "", this.f24460u, this.f24458C, 10).m2583k(C1493w.m21634f(this)).mo2505d(new C6079b());
    }

    /* renamed from: g1 */
    private final void m6455g1() {
        ((TextView) findViewById(R$id.tv_follow)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_more)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tvMore)).setOnClickListener(this);
        ((XBanner) findViewById(R$id.iv_adv)).setOnClickListener(this);
        ((SmartRefreshLayout) findViewById(R$id.mRefresh)).m5265M(new AbstractC6543e() { // from class: com.limit.cache.ui.page.main.c0
            {
                ProductDetailActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
            /* renamed from: l */
            public final void mo5225l(AbstractC6532f abstractC6532f) {
                ProductDetailActivity.m6454h1(ProductDetailActivity.this, abstractC6532f);
            }
        });
    }

    /* renamed from: h1 */
    public static final void m6454h1(ProductDetailActivity productDetailActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(productDetailActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        productDetailActivity.f24458C++;
        productDetailActivity.m6456f1();
    }

    /* renamed from: i1 */
    private final void m6453i1() {
        ((TextView) findViewById(R$id.tv_title)).setText(R.string.all_product);
        ((TextView) findViewById(R$id.tv_more)).setText(getString(R.string.all));
        int i = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i)).m5267K(false);
        ((SmartRefreshLayout) findViewById(i)).m5269I(true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        int i2 = R$id.recyclerView;
        ((RecyclerView) findViewById(i2)).setLayoutManager(gridLayoutManager);
        this.f24456A = new MovieAdapter();
        ((RecyclerView) findViewById(i2)).setNestedScrollingEnabled(false);
        ((RecyclerView) findViewById(i2)).setHasFixedSize(true);
        MovieAdapter movieAdapter = this.f24456A;
        if (movieAdapter != null) {
            movieAdapter.bindToRecyclerView((RecyclerView) findViewById(i2));
        }
        int i3 = R$id.iv_top;
        ((XBanner) findViewById(i3)).m4983u(C6149f0.f24636a);
        int i4 = R$id.iv_adv;
        ((XBanner) findViewById(i4)).m4983u(C6141d0.f24622a);
        ((XBanner) findViewById(i4)).setOnItemClickListener(new XBanner.AbstractC6656c() { // from class: com.limit.cache.ui.page.main.b0
            {
                ProductDetailActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6656c
            /* renamed from: a */
            public final void mo4977a(XBanner xBanner, Object obj, View view, int i5) {
                ProductDetailActivity.m6450l1(ProductDetailActivity.this, xBanner, obj, view, i5);
            }
        });
        ((XBanner) findViewById(i3)).setOnPageChangeListener(new C6080c());
        MovieAdapter movieAdapter2 = this.f24456A;
        if (movieAdapter2 == null) {
            return;
        }
        movieAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.z
            {
                ProductDetailActivity.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i5) {
                ProductDetailActivity.m6449m1(ProductDetailActivity.this, baseQuickAdapter, view, i5);
            }
        });
    }

    /* renamed from: j1 */
    public static final void m6452j1(XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(obj, "model");
        C1457d.f6844a.m21747d((ImageView) view, ((ProductDetail.Pic) obj).getPic_url(), new C3852i());
    }

    /* renamed from: k1 */
    public static final void m6451k1(XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(obj, "model");
        C7603l.m1980e(view, "view");
        C1457d.f6844a.m21747d((ImageView) view.findViewById(R.id.iv_ads), ((Advertisment) obj).getPic(), new C3852i());
    }

    /* renamed from: l1 */
    public static final void m6450l1(ProductDetailActivity productDetailActivity, XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(productDetailActivity, "this$0");
        Advertisment advertisment = (Advertisment) obj;
        if (advertisment != null) {
            C5477j.m8316a(productDetailActivity, advertisment);
        }
    }

    /* renamed from: m1 */
    public static final void m6449m1(ProductDetailActivity productDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(productDetailActivity, "this$0");
        MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
        MovieAdapter movieAdapter = productDetailActivity.f24456A;
        C7603l.m1982c(movieAdapter);
        Movies item = movieAdapter.getItem(i);
        C7603l.m1982c(item);
        c6067a.m6491a(productDetailActivity, item.getId());
    }

    /* renamed from: t1 */
    public static final void m6442t1(ProductDetailActivity productDetailActivity, View view) {
        C7603l.m1980e(productDetailActivity, "this$0");
        productDetailActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: u1 */
    private final void m6441u1() {
        try {
            String str = this.f24459D;
            C7603l.m1982c(str);
            int parseInt = Integer.parseInt(str);
            this.f24459D = String.valueOf(this.f24465z == 1 ? parseInt + 1 : parseInt - 1);
            TextView textView = (TextView) findViewById(R$id.tv_subscriber);
            C7603l.m1982c(textView);
            textView.setText(C7603l.m1974k(this.f24459D, "人"));
        } catch (Exception e) {
            C3463n.m15257i(e);
        }
    }

    /* renamed from: v1 */
    private final void m6440v1() {
        C5594i.m7839b().m7971B0(this.f24460u).m2583k(C1493w.m21634f(this)).mo2505d(new C6081d());
    }

    /* renamed from: w1 */
    public final void m6439w1(boolean z) {
        TextView textView;
        int i;
        Drawable drawable = getDrawable(R.drawable.bg_subscribe_check);
        Drawable drawable2 = getDrawable(R.drawable.bg_subscribe_add);
        int i2 = R$id.tv_follow;
        TextView textView2 = (TextView) findViewById(i2);
        if (z) {
            ((TextView) findViewById(i2)).setBackgroundResource(R.drawable.normal_btn_gray);
            ((TextView) findViewById(i2)).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            textView = (TextView) findViewById(i2);
            i = R.string.has_subscribe;
        } else {
            ((TextView) findViewById(i2)).setBackgroundResource(R.drawable.normal_btn_selector);
            ((TextView) findViewById(i2)).setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
            textView = (TextView) findViewById(i2);
            i = R.string.subscribe;
        }
        textView.setText(i);
    }

    /* renamed from: x1 */
    public final void m6438x1() {
        ((AppBarLayout) findViewById(R$id.app_bar)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC6082e());
    }

    /* renamed from: y1 */
    public final void m6437y1() {
        boolean z = true;
        if (this.f24465z != 1) {
            z = false;
        }
        m6439w1(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        int id = view.getId();
        if (id == R.id.tvMore) {
            ProductBottomDialog.m8055Q(this.f24461v).show(m25370m0(), "productBottomDialog");
        } else if (id == R.id.tv_follow) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                C5477j.m8341B(this);
            } else {
                m6458d1();
            }
        } else if (id != R.id.tv_more) {
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("id", this.f24460u);
            bundle.putString("name", this.f24464y);
            bundle.putInt("isSub", this.f24465z);
            bundle.putInt("productNum", this.f24457B);
            C5477j.m8321V(this, ProductDetailListActivity.class, bundle);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_product_detail);
        m15552L0(findViewById(R.id.toolbar));
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.a0
            {
                ProductDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductDetailActivity.m6442t1(ProductDetailActivity.this, view);
            }
        });
        C8162c.m177c().m164p(this);
        m6453i1();
        m6457e1();
        m6455g1();
        m6440v1();
        m6456f1();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m
    public final void onProductFollowEvent(ProductFollowEvent productFollowEvent) {
        C7603l.m1980e(productFollowEvent, "event");
        if (C7603l.m1984a(productFollowEvent.getProductId(), this.f24460u)) {
            if (productFollowEvent.isSubs() == 1) {
                this.f24465z = 1;
                m6439w1(true);
            } else {
                this.f24465z = 0;
                m6439w1(false);
            }
            m6441u1();
        }
    }
}
