package com.limit.cache.p343ui.page.main;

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
import com.blankj.utilcode.util.C3372n;
import com.blankj.utilcode.util.C3404u;
import com.bumptech.glide.C3472k;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.p281q.p282d.C3761i;
import com.bumptech.glide.p292r.C3894f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.gyf.immersionbar.C5062h;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductDetail;
import com.limit.cache.bean.ProductFollowEvent;
import com.limit.cache.dialog.ProductBottomDialog;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.limit.cache.p343ui.page.main.ProductDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6448am;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1436b0;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p418e.p419a.p420a.p421a.C7051b;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity */
/* loaded from: classes.dex */
public final class ProductDetailActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private MovieAdapter f21682A;

    /* renamed from: B */
    private int f21683B;

    /* renamed from: C */
    private int f21684C = 1;

    /* renamed from: D */
    private String f21685D;

    /* renamed from: u */
    private String f21686u;

    /* renamed from: v */
    private String f21687v;

    /* renamed from: w */
    private String f21688w;

    /* renamed from: x */
    private String f21689x;

    /* renamed from: y */
    private String f21690y;

    /* renamed from: z */
    private int f21691z;

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C5773a extends AbstractC5445c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5773a() {
            super(r2, true);
            ProductDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            C7234l.m30617e(obj, "product");
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            int i = 1;
            if (productDetailActivity.f21691z == 0) {
                ProductDetailActivity.this.m25569m1(true);
                ProductDetailActivity productDetailActivity2 = ProductDetailActivity.this;
                C1465z.m7463e(productDetailActivity2, productDetailActivity2.getString(R.string.product_subscribe));
            } else {
                ProductDetailActivity.this.m25569m1(false);
                ProductDetailActivity productDetailActivity3 = ProductDetailActivity.this;
                C1465z.m7463e(productDetailActivity3, productDetailActivity3.getString(R.string.cancel_product_subscribe));
                i = 0;
            }
            productDetailActivity.f21691z = i;
            C7759c m32683c = C7759c.m32683c();
            String str = ProductDetailActivity.this.f21686u;
            C7234l.m30615c(str);
            int i2 = ProductDetailActivity.this.f21691z;
            String name = ProductDetailListActivity.class.getName();
            C7234l.m30616d(name, "ProductDetailListActivity::class.java.name");
            m32683c.mo26425l(new ProductFollowEvent(str, i2, name));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C5774b extends AbstractC5445c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5774b() {
            super(r2, false);
            ProductDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            super.mo10572a(th);
            MovieAdapter movieAdapter = ProductDetailActivity.this.f21682A;
            if (movieAdapter == null) {
                return;
            }
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            movieAdapter.setEmptyView(C1444i.m7369b(productDetailActivity, (RecyclerView) productDetailActivity.findViewById(R$id.recyclerView)));
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            C7234l.m30617e(listEntity, "moviesListEntity");
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            int i = R$id.mRefresh;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) productDetailActivity.findViewById(i);
            C7234l.m30615c(smartRefreshLayout);
            smartRefreshLayout.mo22382r();
            if (listEntity.getList() == null) {
                MovieAdapter movieAdapter = ProductDetailActivity.this.f21682A;
                if (movieAdapter == null) {
                    return;
                }
                ProductDetailActivity productDetailActivity2 = ProductDetailActivity.this;
                movieAdapter.setEmptyView(C1444i.m7369b(productDetailActivity2, (RecyclerView) productDetailActivity2.findViewById(R$id.recyclerView)));
                return;
            }
            if (ProductDetailActivity.this.f21684C == 1) {
                MovieAdapter movieAdapter2 = ProductDetailActivity.this.f21682A;
                if (movieAdapter2 != null) {
                    movieAdapter2.setNewData(listEntity.getList());
                }
            } else {
                MovieAdapter movieAdapter3 = ProductDetailActivity.this.f21682A;
                if (movieAdapter3 != null) {
                    movieAdapter3.addData((Collection) listEntity.getList());
                }
            }
            MovieAdapter movieAdapter4 = ProductDetailActivity.this.f21682A;
            if (movieAdapter4 != null) {
                movieAdapter4.notifyDataSetChanged();
            }
            if (listEntity.getList().size() >= 10) {
                return;
            }
            ((SmartRefreshLayout) ProductDetailActivity.this.findViewById(i)).mo22392v();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$c */
    /* loaded from: classes.dex */
    public static final class C5775c implements ViewPager.AbstractC0811j {
        C5775c() {
            ProductDetailActivity.this = r1;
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
            StringBuilder sb = new StringBuilder();
            sb.append(i + 1);
            sb.append('/');
            sb.append(((XBanner) ProductDetailActivity.this.findViewById(R$id.iv_top)).getRealCount());
            ((TextView) ProductDetailActivity.this.findViewById(R$id.tvPicIndex)).setText(sb.toString());
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$d */
    /* loaded from: classes.dex */
    public static final class C5776d extends AbstractC5445c<ProductDetail> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5776d() {
            super(r2, false);
            ProductDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: j */
        public void mo19264h(ProductDetail productDetail) {
            if (productDetail != null) {
                ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
                productDetailActivity.f21690y = productDetail.getTitle();
                productDetailActivity.f21687v = productDetail.getDescription();
                ((TextView) productDetailActivity.findViewById(R$id.tv_des)).setText(productDetail.getDescription());
                ((TextView) productDetailActivity.findViewById(R$id.tv_name)).setText(productDetail.getTitle());
                productDetailActivity.f21691z = productDetail.getIs_subscrib();
                productDetailActivity.f21685D = productDetail.getSubscribs();
                ((TextView) productDetailActivity.findViewById(R$id.mTitle)).setText(productDetail.getTitle());
                ((TextView) productDetailActivity.findViewById(R$id.tv_subscriber)).setText(C7234l.m30623k(productDetail.getSubscribs(), "人"));
                ((TextView) productDetailActivity.findViewById(R$id.tv_hot)).setText(C7234l.m30623k(productDetail.getPlays(), "播放量"));
                StringBuilder sb = new StringBuilder();
                sb.append(productDetail.getVideos());
                sb.append((char) 37096);
                ((TextView) productDetailActivity.findViewById(R$id.tv_works)).setText(sb.toString());
                ((TextView) productDetailActivity.findViewById(R$id.tv_tag)).setText(productDetail.getNation());
                productDetailActivity.f21683B = productDetail.getVideos();
                if (productDetail.getVideos() == 0) {
                    ((TextView) productDetailActivity.findViewById(R$id.tv_more)).setVisibility(8);
                } else {
                    int i = R$id.tv_more;
                    ((TextView) productDetailActivity.findViewById(i)).setVisibility(0);
                    ((TextView) productDetailActivity.findViewById(i)).setText(C7234l.m30623k(productDetailActivity.getString(R.string.all), Integer.valueOf(productDetailActivity.f21683B)));
                }
                C3472k<Drawable> mo12899a = ComponentCallbacks2C3418c.m15649w(productDetailActivity).mo12932w(new ImageModel(productDetail.getIcon())).mo12899a(C3894f.m17276o0(new C7051b(25, 2)));
                ImageView imageView = (ImageView) productDetailActivity.findViewById(R$id.iv_bg);
                C7234l.m30615c(imageView);
                mo12899a.mo12907z0(imageView);
                List<Advertisment> middle_adv = productDetail.getMiddle_adv();
                C7234l.m30616d(middle_adv, "middleAdv");
                if (!middle_adv.isEmpty()) {
                    int i2 = R$id.iv_adv;
                    ((XBanner) productDetailActivity.findViewById(i2)).setVisibility(0);
                    ((XBanner) productDetailActivity.findViewById(i2)).setAutoPlayAble(middle_adv.size() > 1);
                    ((XBanner) productDetailActivity.findViewById(i2)).mo23223y(R.layout.star_product_ad, middle_adv);
                } else {
                    ((XBanner) productDetailActivity.findViewById(R$id.iv_adv)).setVisibility(8);
                }
                int i3 = R$id.iv_top;
                ((XBanner) productDetailActivity.findViewById(i3)).setAutoPlayAble(productDetail.getPics().size() > 1);
                ((XBanner) productDetailActivity.findViewById(i3)).mo23223y(R.layout.xbanner_item_image, productDetail.getPics());
                if (productDetail.getPics().size() > 1) {
                    ((TextView) productDetailActivity.findViewById(R$id.tvPicIndex)).setVisibility(0);
                } else {
                    ((TextView) productDetailActivity.findViewById(R$id.tvPicIndex)).setVisibility(8);
                }
            }
            ProductDetailActivity.this.m25571o1();
            ProductDetailActivity.this.m25570n1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$e */
    /* loaded from: classes.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5777e implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC5777e() {
            ProductDetailActivity.this = r1;
        }

        /* renamed from: b */
        public static final void m25583b(ProductDetailActivity productDetailActivity, int i, int i2, int i3, int i4, AppBarLayout appBarLayout, int i5) {
            C7234l.m30617e(productDetailActivity, "this$0");
            C7234l.m30617e(appBarLayout, "appBarLayout");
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
            CollapsingToolbarLayout.C4646c c4646c = (CollapsingToolbarLayout.C4646c) layoutParams;
            float abs = Math.abs(i5) / appBarLayout.getTotalScrollRange();
            c4646c.setMarginStart((int) (i + (i2 * abs)));
            ((FrameLayout.LayoutParams) c4646c).topMargin = i3 + ((int) (i4 * abs));
            ((TextView) productDetailActivity.findViewById(i6)).setLayoutParams(c4646c);
            ((TextView) productDetailActivity.findViewById(i6)).setVisibility(0);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            int i = R$id.app_bar;
            ((AppBarLayout) productDetailActivity.findViewById(i)).getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ProductDetailActivity productDetailActivity2 = ProductDetailActivity.this;
            int i2 = R$id.tv_name;
            final int right = ((TextView) productDetailActivity2.findViewById(i2)).getRight() + C1436b0.m7349a(ProductDetailActivity.this, 20);
            int top = ((ConstraintLayout) ProductDetailActivity.this.findViewById(R$id.productView)).getTop();
            ProductDetailActivity productDetailActivity3 = ProductDetailActivity.this;
            int i3 = R$id.tv_follow;
            final int height = (top - ((((TextView) productDetailActivity3.findViewById(i3)).getHeight() / 2) - (((TextView) ProductDetailActivity.this.findViewById(i2)).getHeight() / 2))) + C1436b0.m7349a(ProductDetailActivity.this, 5);
            final int m15607b = ((C3404u.m15607b() - ((TextView) ProductDetailActivity.this.findViewById(i3)).getWidth()) - C1436b0.m7349a(ProductDetailActivity.this, 10)) - right;
            final int m22690y = ((C5062h.m22690y(ProductDetailActivity.this) + (((ImageView) ProductDetailActivity.this.findViewById(R$id.iv_back)).getHeight() / 2)) - (((TextView) ProductDetailActivity.this.findViewById(i3)).getHeight() / 2)) - height;
            ViewGroup.LayoutParams layoutParams = ((TextView) ProductDetailActivity.this.findViewById(i3)).getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.CollapsingToolbarLayout.LayoutParams");
            CollapsingToolbarLayout.C4646c c4646c = (CollapsingToolbarLayout.C4646c) layoutParams;
            c4646c.setMarginStart(right);
            ((FrameLayout.LayoutParams) c4646c).topMargin = height;
            ((TextView) ProductDetailActivity.this.findViewById(i3)).setLayoutParams(c4646c);
            final ProductDetailActivity productDetailActivity4 = ProductDetailActivity.this;
            ((AppBarLayout) ProductDetailActivity.this.findViewById(i)).mo16119b(new AppBarLayout.AbstractC4643e() { // from class: com.limit.cache.ui.page.main.y
                @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4641c
                /* renamed from: a */
                public final void mo16199a(AppBarLayout appBarLayout, int i4) {
                    ProductDetailActivity.ViewTreeObserver$OnGlobalLayoutListenerC5777e.m25583b(productDetailActivity4, right, m15607b, height, m22690y, appBarLayout, i4);
                }
            });
        }
    }

    /* renamed from: T0 */
    private final void m25550T0() {
        C5456i.m24297b().mo21027b0(this.f21686u).mo24599k(C1459v.m7424f(this)).mo24598d(new C5773a());
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: U0 */
    private final void m25551U0() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f21686u = extras.getString("id");
            setTitle(extras.getString("title"));
            this.f21688w = extras.getString("icon");
            this.f21689x = extras.getString("image");
            this.f21685D = extras.getString("subscribes");
            this.f21691z = extras.getInt("isSub");
            ((TextView) findViewById(R$id.tv_subscriber)).setText(C7234l.m30623k(this.f21685D, "人"));
            ((TextView) findViewById(R$id.tv_hot)).setText(C7234l.m30623k(extras.getString("hots"), "播放量"));
            ((TextView) findViewById(R$id.tv_works)).setText(C7234l.m30623k(extras.getString("videos"), "部"));
            ((TextView) findViewById(R$id.tv_tag)).setText(extras.getString("nation"));
        }
        m25571o1();
        C1427c.f6839a.mo6742f((ImageView) findViewById(R$id.iv_cover), TextUtils.isEmpty(this.f21688w) ? this.f21689x : this.f21688w);
        if (!TextUtils.isEmpty(this.f21688w)) {
            C3472k<Drawable> mo12899a = ComponentCallbacks2C3418c.m15649w(this).mo12932w(new ImageModel(this.f21688w)).mo12899a(C3894f.m17276o0(new C7051b(25, 1)));
            ImageView imageView = (ImageView) findViewById(R$id.iv_bg);
            C7234l.m30615c(imageView);
            mo12899a.mo12907z0(imageView);
        }
    }

    /* renamed from: V0 */
    private final void m25552V0() {
        C5456i.m24297b().mo21053o0("", "", "", this.f21686u, this.f21684C, 10).mo24599k(C1459v.m7424f(this)).mo24598d(new C5774b());
    }

    /* renamed from: W0 */
    private final void m25553W0() {
        ((TextView) findViewById(R$id.tv_follow)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_more)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tvMore)).setOnClickListener(this);
        ((XBanner) findViewById(R$id.iv_adv)).setOnClickListener(this);
        ((SmartRefreshLayout) findViewById(R$id.mRefresh)).mo22354M(new AbstractC6174e() { // from class: com.limit.cache.ui.page.main.w
            {
                ProductDetailActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
            /* renamed from: p */
            public final void mo20881p(AbstractC6163f abstractC6163f) {
                ProductDetailActivity.m25554X0(ProductDetailActivity.this, abstractC6163f);
            }
        });
    }

    /* renamed from: X0 */
    public static final void m25554X0(ProductDetailActivity productDetailActivity, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(productDetailActivity, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        productDetailActivity.f21684C++;
        productDetailActivity.m25552V0();
    }

    /* renamed from: Y0 */
    private final void m25555Y0() {
        ((TextView) findViewById(R$id.tv_title)).setText(R.string.all_product);
        ((TextView) findViewById(R$id.tv_more)).setText(getString(R.string.all));
        int i = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i)).mo22352K(false);
        ((SmartRefreshLayout) findViewById(i)).mo22350I(true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        int i2 = R$id.recyclerView;
        ((RecyclerView) findViewById(i2)).setLayoutManager(gridLayoutManager);
        this.f21682A = new MovieAdapter();
        ((RecyclerView) findViewById(i2)).setNestedScrollingEnabled(false);
        ((RecyclerView) findViewById(i2)).setHasFixedSize(true);
        MovieAdapter movieAdapter = this.f21682A;
        if (movieAdapter != null) {
            movieAdapter.bindToRecyclerView((RecyclerView) findViewById(i2));
        }
        int i3 = R$id.iv_top;
        ((XBanner) findViewById(i3)).mo23221u(C5894z.f21916a);
        int i4 = R$id.iv_adv;
        ((XBanner) findViewById(i4)).mo23221u(C5890x.f21908a);
        ((XBanner) findViewById(i4)).setOnItemClickListener(new XBanner.AbstractC6287c() { // from class: com.limit.cache.ui.page.main.v
            {
                ProductDetailActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6287c
            /* renamed from: a */
            public final void mo19343a(XBanner xBanner, Object obj, View view, int i5) {
                ProductDetailActivity.m25558b1(ProductDetailActivity.this, xBanner, obj, view, i5);
            }
        });
        ((XBanner) findViewById(i3)).setOnPageChangeListener(new C5775c());
        MovieAdapter movieAdapter2 = this.f21682A;
        if (movieAdapter2 == null) {
            return;
        }
        movieAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.t
            {
                ProductDetailActivity.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i5) {
                ProductDetailActivity.m25559c1(ProductDetailActivity.this, baseQuickAdapter, view, i5);
            }
        });
    }

    /* renamed from: Z0 */
    public static final void m25556Z0(XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(obj, "model");
        C1427c.f6839a.mo6740d((ImageView) view, ((ProductDetail.Pic) obj).getPic_url(), new C3761i());
    }

    /* renamed from: a1 */
    public static final void m25557a1(XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(obj, "model");
        C7234l.m30617e(view, "view");
        C1427c.f6839a.mo6740d((ImageView) view.findViewById(R.id.iv_ads), ((Advertisment) obj).getPic(), new C3761i());
    }

    /* renamed from: b1 */
    public static final void m25558b1(ProductDetailActivity productDetailActivity, XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(productDetailActivity, "this$0");
        Advertisment advertisment = (Advertisment) obj;
        if (advertisment != null) {
            C5352i.m23823a(productDetailActivity, advertisment);
        }
    }

    /* renamed from: c1 */
    public static final void m25559c1(ProductDetailActivity productDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(productDetailActivity, "this$0");
        MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
        MovieAdapter movieAdapter = productDetailActivity.f21682A;
        C7234l.m30615c(movieAdapter);
        Movies item = movieAdapter.getItem(i);
        C7234l.m30615c(item);
        c5763a.mo21475a(productDetailActivity, item.getId());
    }

    /* renamed from: j1 */
    public static final void m25566j1(ProductDetailActivity productDetailActivity, View view) {
        C7234l.m30617e(productDetailActivity, "this$0");
        productDetailActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: k1 */
    private final void m25567k1() {
        try {
            String str = this.f21685D;
            C7234l.m30615c(str);
            int parseInt = Integer.parseInt(str);
            this.f21685D = String.valueOf(this.f21691z == 1 ? parseInt + 1 : parseInt - 1);
            TextView textView = (TextView) findViewById(R$id.tv_subscriber);
            C7234l.m30615c(textView);
            textView.setText(C7234l.m30623k(this.f21685D, "人"));
        } catch (Exception e) {
            C3372n.m15478i(e);
        }
    }

    /* renamed from: l1 */
    private final void m25568l1() {
        C5456i.m24297b().mo21047l0(this.f21686u).mo24599k(C1459v.m7424f(this)).mo24598d(new C5776d());
    }

    /* renamed from: m1 */
    public final void m25569m1(boolean z) {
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

    /* renamed from: n1 */
    public final void m25570n1() {
        ((AppBarLayout) findViewById(R$id.app_bar)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5777e());
    }

    /* renamed from: o1 */
    public final void m25571o1() {
        boolean z = true;
        if (this.f21691z != 1) {
            z = false;
        }
        m25569m1(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        int id = view.getId();
        if (id == R.id.tvMore) {
            ProductBottomDialog.m24073M(this.f21687v).show(mo3155c0(), "productBottomDialog");
        } else if (id == R.id.tv_follow) {
            if (ApplicationC5319b.f20658h.mo12209l()) {
                C5352i.m23845w(this);
            } else {
                m25550T0();
            }
        } else if (id != R.id.tv_more) {
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("id", this.f21686u);
            bundle.putString("name", this.f21690y);
            bundle.putInt("isSub", this.f21691z);
            bundle.putInt("productNum", this.f21683B);
            C5352i.m23813O(this, ProductDetailListActivity.class, bundle);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_product_detail);
        mo12187B0(findViewById(R.id.toolbar));
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.u
            {
                ProductDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductDetailActivity.m25566j1(ProductDetailActivity.this, view);
            }
        });
        C7759c.m32683c().mo26426p(this);
        m25555Y0();
        m25551U0();
        m25553W0();
        m25568l1();
        m25552V0();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @AbstractC7775m
    public final void onProductFollowEvent(ProductFollowEvent productFollowEvent) {
        C7234l.m30617e(productFollowEvent, "event");
        if (C7234l.m30613a(productFollowEvent.getProductId(), this.f21686u)) {
            if (productFollowEvent.isSubs() == 1) {
                this.f21691z = 1;
                m25569m1(true);
            } else {
                this.f21691z = 0;
                m25569m1(false);
            }
            m25567k1();
        }
    }
}
