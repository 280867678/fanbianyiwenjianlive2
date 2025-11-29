package com.limit.cache.p342ui.page.main;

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
import com.blankj.utilcode.util.C3390n;
import com.blankj.utilcode.util.C3422u;
import com.bumptech.glide.C3490k;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.p280q.p281d.C3779i;
import com.bumptech.glide.p291r.C3912f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.gyf.immersionbar.C5087h;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ProductDetail;
import com.limit.cache.bean.ProductFollowEvent;
import com.limit.cache.dialog.ProductBottomDialog;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.limit.cache.p342ui.page.main.ProductDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6475am;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1454b0;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p416e.p417a.p418a.p419a.C7078b;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity */
/* loaded from: classes.dex */
public final class ProductDetailActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private MovieAdapter f23834A;

    /* renamed from: B */
    private int f23835B;

    /* renamed from: C */
    private int f23836C = 1;

    /* renamed from: D */
    private String f23837D;

    /* renamed from: u */
    private String f23838u;

    /* renamed from: v */
    private String f23839v;

    /* renamed from: w */
    private String f23840w;

    /* renamed from: x */
    private String f23841x;

    /* renamed from: y */
    private String f23842y;

    /* renamed from: z */
    private int f23843z;

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C5799a extends AbstractC5471c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5799a() {
            super(r2, true);
            ProductDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            C7261l.m1863e(obj, "product");
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            int i = 1;
            if (productDetailActivity.f23843z == 0) {
                ProductDetailActivity.this.m6145m1(true);
                ProductDetailActivity productDetailActivity2 = ProductDetailActivity.this;
                C1483z.m20581e(productDetailActivity2, productDetailActivity2.getString(R.string.product_subscribe));
            } else {
                ProductDetailActivity.this.m6145m1(false);
                ProductDetailActivity productDetailActivity3 = ProductDetailActivity.this;
                C1483z.m20581e(productDetailActivity3, productDetailActivity3.getString(R.string.cancel_product_subscribe));
                i = 0;
            }
            productDetailActivity.f23843z = i;
            C7786c m177c = C7786c.m177c();
            String str = ProductDetailActivity.this.f23838u;
            C7261l.m1865c(str);
            int i2 = ProductDetailActivity.this.f23843z;
            String name = ProductDetailListActivity.class.getName();
            C7261l.m1864d(name, "ProductDetailListActivity::class.java.name");
            m177c.m168l(new ProductFollowEvent(str, i2, name));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C5800b extends AbstractC5471c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5800b() {
            super(r2, false);
            ProductDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            super.mo216a(th);
            MovieAdapter movieAdapter = ProductDetailActivity.this.f23834A;
            if (movieAdapter == null) {
                return;
            }
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            movieAdapter.setEmptyView(C1462i.m20671b(productDetailActivity, (RecyclerView) productDetailActivity.findViewById(R$id.recyclerView)));
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            C7261l.m1863e(listEntity, "moviesListEntity");
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            int i = R$id.mRefresh;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) productDetailActivity.findViewById(i);
            C7261l.m1865c(smartRefreshLayout);
            smartRefreshLayout.m5120r();
            if (listEntity.getList() == null) {
                MovieAdapter movieAdapter = ProductDetailActivity.this.f23834A;
                if (movieAdapter == null) {
                    return;
                }
                ProductDetailActivity productDetailActivity2 = ProductDetailActivity.this;
                movieAdapter.setEmptyView(C1462i.m20671b(productDetailActivity2, (RecyclerView) productDetailActivity2.findViewById(R$id.recyclerView)));
                return;
            }
            if (ProductDetailActivity.this.f23836C == 1) {
                MovieAdapter movieAdapter2 = ProductDetailActivity.this.f23834A;
                if (movieAdapter2 != null) {
                    movieAdapter2.setNewData(listEntity.getList());
                }
            } else {
                MovieAdapter movieAdapter3 = ProductDetailActivity.this.f23834A;
                if (movieAdapter3 != null) {
                    movieAdapter3.addData((Collection) listEntity.getList());
                }
            }
            MovieAdapter movieAdapter4 = ProductDetailActivity.this.f23834A;
            if (movieAdapter4 != null) {
                movieAdapter4.notifyDataSetChanged();
            }
            if (listEntity.getList().size() >= 10) {
                return;
            }
            ((SmartRefreshLayout) ProductDetailActivity.this.findViewById(i)).m5116v();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$c */
    /* loaded from: classes.dex */
    public static final class C5801c implements ViewPager.AbstractC0828j {
        C5801c() {
            ProductDetailActivity.this = r1;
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
            StringBuilder sb = new StringBuilder();
            sb.append(i + 1);
            sb.append('/');
            sb.append(((XBanner) ProductDetailActivity.this.findViewById(R$id.iv_top)).getRealCount());
            ((TextView) ProductDetailActivity.this.findViewById(R$id.tvPicIndex)).setText(sb.toString());
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$d */
    /* loaded from: classes.dex */
    public static final class C5802d extends AbstractC5471c<ProductDetail> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5802d() {
            super(r2, false);
            ProductDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: j */
        public void mo5349h(ProductDetail productDetail) {
            if (productDetail != null) {
                ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
                productDetailActivity.f23842y = productDetail.getTitle();
                productDetailActivity.f23839v = productDetail.getDescription();
                ((TextView) productDetailActivity.findViewById(R$id.tv_des)).setText(productDetail.getDescription());
                ((TextView) productDetailActivity.findViewById(R$id.tv_name)).setText(productDetail.getTitle());
                productDetailActivity.f23843z = productDetail.getIs_subscrib();
                productDetailActivity.f23837D = productDetail.getSubscribs();
                ((TextView) productDetailActivity.findViewById(R$id.mTitle)).setText(productDetail.getTitle());
                ((TextView) productDetailActivity.findViewById(R$id.tv_subscriber)).setText(C7261l.m1857k(productDetail.getSubscribs(), "人"));
                ((TextView) productDetailActivity.findViewById(R$id.tv_hot)).setText(C7261l.m1857k(productDetail.getPlays(), "播放量"));
                StringBuilder sb = new StringBuilder();
                sb.append(productDetail.getVideos());
                sb.append((char) 37096);
                ((TextView) productDetailActivity.findViewById(R$id.tv_works)).setText(sb.toString());
                ((TextView) productDetailActivity.findViewById(R$id.tv_tag)).setText(productDetail.getNation());
                productDetailActivity.f23835B = productDetail.getVideos();
                if (productDetail.getVideos() == 0) {
                    ((TextView) productDetailActivity.findViewById(R$id.tv_more)).setVisibility(8);
                } else {
                    int i = R$id.tv_more;
                    ((TextView) productDetailActivity.findViewById(i)).setVisibility(0);
                    ((TextView) productDetailActivity.findViewById(i)).setText(C7261l.m1857k(productDetailActivity.getString(R.string.all), Integer.valueOf(productDetailActivity.f23835B)));
                }
                C3490k<Drawable> mo7597a = ComponentCallbacks2C3436c.m14170w(productDetailActivity).mo7549w(new ImageModel(productDetail.getIcon())).mo7597a(C3912f.m13083o0(new C7078b(25, 2)));
                ImageView imageView = (ImageView) productDetailActivity.findViewById(R$id.iv_bg);
                C7261l.m1865c(imageView);
                mo7597a.m14006z0(imageView);
                List<Advertisment> middle_adv = productDetail.getMiddle_adv();
                C7261l.m1864d(middle_adv, "middleAdv");
                if (!middle_adv.isEmpty()) {
                    int i2 = R$id.iv_adv;
                    ((XBanner) productDetailActivity.findViewById(i2)).setVisibility(0);
                    ((XBanner) productDetailActivity.findViewById(i2)).setAutoPlayAble(middle_adv.size() > 1);
                    ((XBanner) productDetailActivity.findViewById(i2)).m4852y(R.layout.star_product_ad, middle_adv);
                } else {
                    ((XBanner) productDetailActivity.findViewById(R$id.iv_adv)).setVisibility(8);
                }
                int i3 = R$id.iv_top;
                ((XBanner) productDetailActivity.findViewById(i3)).setAutoPlayAble(productDetail.getPics().size() > 1);
                ((XBanner) productDetailActivity.findViewById(i3)).m4852y(R.layout.xbanner_item_image, productDetail.getPics());
                if (productDetail.getPics().size() > 1) {
                    ((TextView) productDetailActivity.findViewById(R$id.tvPicIndex)).setVisibility(0);
                } else {
                    ((TextView) productDetailActivity.findViewById(R$id.tvPicIndex)).setVisibility(8);
                }
            }
            ProductDetailActivity.this.m6143o1();
            ProductDetailActivity.this.m6144n1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.ProductDetailActivity$e */
    /* loaded from: classes.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5803e implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC5803e() {
            ProductDetailActivity.this = r1;
        }

        /* renamed from: b */
        public static final void m6139b(ProductDetailActivity productDetailActivity, int i, int i2, int i3, int i4, AppBarLayout appBarLayout, int i5) {
            C7261l.m1863e(productDetailActivity, "this$0");
            C7261l.m1863e(appBarLayout, "appBarLayout");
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
            CollapsingToolbarLayout.C4668c c4668c = (CollapsingToolbarLayout.C4668c) layoutParams;
            float abs = Math.abs(i5) / appBarLayout.getTotalScrollRange();
            c4668c.setMarginStart((int) (i + (i2 * abs)));
            ((FrameLayout.LayoutParams) c4668c).topMargin = i3 + ((int) (i4 * abs));
            ((TextView) productDetailActivity.findViewById(i6)).setLayoutParams(c4668c);
            ((TextView) productDetailActivity.findViewById(i6)).setVisibility(0);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ProductDetailActivity productDetailActivity = ProductDetailActivity.this;
            int i = R$id.app_bar;
            ((AppBarLayout) productDetailActivity.findViewById(i)).getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ProductDetailActivity productDetailActivity2 = ProductDetailActivity.this;
            int i2 = R$id.tv_name;
            final int right = ((TextView) productDetailActivity2.findViewById(i2)).getRight() + C1454b0.m20689a(ProductDetailActivity.this, 20);
            int top = ((ConstraintLayout) ProductDetailActivity.this.findViewById(R$id.productView)).getTop();
            ProductDetailActivity productDetailActivity3 = ProductDetailActivity.this;
            int i3 = R$id.tv_follow;
            final int height = (top - ((((TextView) productDetailActivity3.findViewById(i3)).getHeight() / 2) - (((TextView) ProductDetailActivity.this.findViewById(i2)).getHeight() / 2))) + C1454b0.m20689a(ProductDetailActivity.this, 5);
            final int m14219b = ((C3422u.m14219b() - ((TextView) ProductDetailActivity.this.findViewById(i3)).getWidth()) - C1454b0.m20689a(ProductDetailActivity.this, 10)) - right;
            final int m8381y = ((C5087h.m8381y(ProductDetailActivity.this) + (((ImageView) ProductDetailActivity.this.findViewById(R$id.iv_back)).getHeight() / 2)) - (((TextView) ProductDetailActivity.this.findViewById(i3)).getHeight() / 2)) - height;
            ViewGroup.LayoutParams layoutParams = ((TextView) ProductDetailActivity.this.findViewById(i3)).getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.CollapsingToolbarLayout.LayoutParams");
            CollapsingToolbarLayout.C4668c c4668c = (CollapsingToolbarLayout.C4668c) layoutParams;
            c4668c.setMarginStart(right);
            ((FrameLayout.LayoutParams) c4668c).topMargin = height;
            ((TextView) ProductDetailActivity.this.findViewById(i3)).setLayoutParams(c4668c);
            final ProductDetailActivity productDetailActivity4 = ProductDetailActivity.this;
            ((AppBarLayout) ProductDetailActivity.this.findViewById(i)).m10527b(new AppBarLayout.AbstractC4665e() { // from class: com.limit.cache.ui.page.main.y
                @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4663c
                /* renamed from: a */
                public final void mo5087a(AppBarLayout appBarLayout, int i4) {
                    ProductDetailActivity.ViewTreeObserver$OnGlobalLayoutListenerC5803e.m6139b(productDetailActivity4, right, m14219b, height, m8381y, appBarLayout, i4);
                }
            });
        }
    }

    /* renamed from: T0 */
    private final void m6164T0() {
        C5482i.m7101b().m7164b0(this.f23838u).m2454k(C1477v.m20621f(this)).mo2376d(new C5799a());
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: U0 */
    private final void m6163U0() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f23838u = extras.getString("id");
            setTitle(extras.getString("title"));
            this.f23840w = extras.getString("icon");
            this.f23841x = extras.getString("image");
            this.f23837D = extras.getString("subscribes");
            this.f23843z = extras.getInt("isSub");
            ((TextView) findViewById(R$id.tv_subscriber)).setText(C7261l.m1857k(this.f23837D, "人"));
            ((TextView) findViewById(R$id.tv_hot)).setText(C7261l.m1857k(extras.getString("hots"), "播放量"));
            ((TextView) findViewById(R$id.tv_works)).setText(C7261l.m1857k(extras.getString("videos"), "部"));
            ((TextView) findViewById(R$id.tv_tag)).setText(extras.getString("nation"));
        }
        m6143o1();
        C1445c.f6845a.m20702f((ImageView) findViewById(R$id.iv_cover), TextUtils.isEmpty(this.f23840w) ? this.f23841x : this.f23840w);
        if (!TextUtils.isEmpty(this.f23840w)) {
            C3490k<Drawable> mo7597a = ComponentCallbacks2C3436c.m14170w(this).mo7549w(new ImageModel(this.f23840w)).mo7597a(C3912f.m13083o0(new C7078b(25, 1)));
            ImageView imageView = (ImageView) findViewById(R$id.iv_bg);
            C7261l.m1865c(imageView);
            mo7597a.m14006z0(imageView);
        }
    }

    /* renamed from: V0 */
    private final void m6162V0() {
        C5482i.m7101b().m7138o0("", "", "", this.f23838u, this.f23836C, 10).m2454k(C1477v.m20621f(this)).mo2376d(new C5800b());
    }

    /* renamed from: W0 */
    private final void m6161W0() {
        ((TextView) findViewById(R$id.tv_follow)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tv_more)).setOnClickListener(this);
        ((TextView) findViewById(R$id.tvMore)).setOnClickListener(this);
        ((XBanner) findViewById(R$id.iv_adv)).setOnClickListener(this);
        ((SmartRefreshLayout) findViewById(R$id.mRefresh)).m5138M(new AbstractC6201e() { // from class: com.limit.cache.ui.page.main.w
            {
                ProductDetailActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
            /* renamed from: p */
            public final void mo5098p(AbstractC6190f abstractC6190f) {
                ProductDetailActivity.m6160X0(ProductDetailActivity.this, abstractC6190f);
            }
        });
    }

    /* renamed from: X0 */
    public static final void m6160X0(ProductDetailActivity productDetailActivity, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(productDetailActivity, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        productDetailActivity.f23836C++;
        productDetailActivity.m6162V0();
    }

    /* renamed from: Y0 */
    private final void m6159Y0() {
        ((TextView) findViewById(R$id.tv_title)).setText(R.string.all_product);
        ((TextView) findViewById(R$id.tv_more)).setText(getString(R.string.all));
        int i = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i)).m5140K(false);
        ((SmartRefreshLayout) findViewById(i)).m5142I(true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        int i2 = R$id.recyclerView;
        ((RecyclerView) findViewById(i2)).setLayoutManager(gridLayoutManager);
        this.f23834A = new MovieAdapter();
        ((RecyclerView) findViewById(i2)).setNestedScrollingEnabled(false);
        ((RecyclerView) findViewById(i2)).setHasFixedSize(true);
        MovieAdapter movieAdapter = this.f23834A;
        if (movieAdapter != null) {
            movieAdapter.bindToRecyclerView((RecyclerView) findViewById(i2));
        }
        int i3 = R$id.iv_top;
        ((XBanner) findViewById(i3)).m4856u(C5920z.f24068a);
        int i4 = R$id.iv_adv;
        ((XBanner) findViewById(i4)).m4856u(C5916x.f24060a);
        ((XBanner) findViewById(i4)).setOnItemClickListener(new XBanner.AbstractC6314c() { // from class: com.limit.cache.ui.page.main.v
            {
                ProductDetailActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6314c
            /* renamed from: a */
            public final void mo4850a(XBanner xBanner, Object obj, View view, int i5) {
                ProductDetailActivity.m6156b1(ProductDetailActivity.this, xBanner, obj, view, i5);
            }
        });
        ((XBanner) findViewById(i3)).setOnPageChangeListener(new C5801c());
        MovieAdapter movieAdapter2 = this.f23834A;
        if (movieAdapter2 == null) {
            return;
        }
        movieAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.t
            {
                ProductDetailActivity.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i5) {
                ProductDetailActivity.m6155c1(ProductDetailActivity.this, baseQuickAdapter, view, i5);
            }
        });
    }

    /* renamed from: Z0 */
    public static final void m6158Z0(XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(obj, "model");
        C1445c.f6845a.m20704d((ImageView) view, ((ProductDetail.Pic) obj).getPic_url(), new C3779i());
    }

    /* renamed from: a1 */
    public static final void m6157a1(XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(obj, "model");
        C7261l.m1863e(view, "view");
        C1445c.f6845a.m20704d((ImageView) view.findViewById(R.id.iv_ads), ((Advertisment) obj).getPic(), new C3779i());
    }

    /* renamed from: b1 */
    public static final void m6156b1(ProductDetailActivity productDetailActivity, XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(productDetailActivity, "this$0");
        Advertisment advertisment = (Advertisment) obj;
        if (advertisment != null) {
            C5377i.m7513a(productDetailActivity, advertisment);
        }
    }

    /* renamed from: c1 */
    public static final void m6155c1(ProductDetailActivity productDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(productDetailActivity, "this$0");
        MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
        MovieAdapter movieAdapter = productDetailActivity.f23834A;
        C7261l.m1865c(movieAdapter);
        Movies item = movieAdapter.getItem(i);
        C7261l.m1865c(item);
        c5789a.m6184a(productDetailActivity, item.getId());
    }

    /* renamed from: j1 */
    public static final void m6148j1(ProductDetailActivity productDetailActivity, View view) {
        C7261l.m1863e(productDetailActivity, "this$0");
        productDetailActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: k1 */
    private final void m6147k1() {
        try {
            String str = this.f23837D;
            C7261l.m1865c(str);
            int parseInt = Integer.parseInt(str);
            this.f23837D = String.valueOf(this.f23843z == 1 ? parseInt + 1 : parseInt - 1);
            TextView textView = (TextView) findViewById(R$id.tv_subscriber);
            C7261l.m1865c(textView);
            textView.setText(C7261l.m1857k(this.f23837D, "人"));
        } catch (Exception e) {
            C3390n.m14346i(e);
        }
    }

    /* renamed from: l1 */
    private final void m6146l1() {
        C5482i.m7101b().m7144l0(this.f23838u).m2454k(C1477v.m20621f(this)).mo2376d(new C5802d());
    }

    /* renamed from: m1 */
    public final void m6145m1(boolean z) {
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
    public final void m6144n1() {
        ((AppBarLayout) findViewById(R$id.app_bar)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5803e());
    }

    /* renamed from: o1 */
    public final void m6143o1() {
        boolean z = true;
        if (this.f23843z != 1) {
            z = false;
        }
        m6145m1(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        int id = view.getId();
        if (id == R.id.tvMore) {
            ProductBottomDialog.m7292M(this.f23839v).show(m24335c0(), "productBottomDialog");
        } else if (id == R.id.tv_follow) {
            if (ApplicationC5344b.f22811h.m14597l()) {
                C5377i.m7491w(this);
            } else {
                m6164T0();
            }
        } else if (id != R.id.tv_more) {
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("id", this.f23838u);
            bundle.putString("name", this.f23842y);
            bundle.putInt("isSub", this.f23843z);
            bundle.putInt("productNum", this.f23835B);
            C5377i.m7523O(this, ProductDetailListActivity.class, bundle);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_product_detail);
        m14616B0(findViewById(R.id.toolbar));
        findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.u
            {
                ProductDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductDetailActivity.m6148j1(ProductDetailActivity.this, view);
            }
        });
        C7786c.m177c().m164p(this);
        m6159Y0();
        m6163U0();
        m6161W0();
        m6146l1();
        m6162V0();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @AbstractC7802m
    public final void onProductFollowEvent(ProductFollowEvent productFollowEvent) {
        C7261l.m1863e(productFollowEvent, "event");
        if (C7261l.m1867a(productFollowEvent.getProductId(), this.f23838u)) {
            if (productFollowEvent.isSubs() == 1) {
                this.f23843z = 1;
                m6145m1(true);
            } else {
                this.f23843z = 0;
                m6145m1(false);
            }
            m6147k1();
        }
    }
}
