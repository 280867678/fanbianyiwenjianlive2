package com.limit.cache.p348ui.page.main;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.C0464b;
import androidx.fragment.app.AbstractC0557j;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.AbstractC0842a;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.Movies;
import com.blankj.utilcode.util.C3495u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.immersionbar.C5160h;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5414t;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.adapter.StarTopMovieAdapter;
import com.limit.cache.bean.ActorMovie;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Pic;
import com.limit.cache.bean.StarDetailData;
import com.limit.cache.bean.TopMovie;
import com.limit.cache.dialog.BottomStarInfoDialog;
import com.limit.cache.p341d.C5470e0;
import com.limit.cache.p341d.C5472f0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5665h0;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p348ui.fragment.StarTopPicFragment;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.page.main.StarDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1471d0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p430s.C7512l;
import p426f.p430s.C7513m;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.StarDetailActivity */
/* loaded from: classes.dex */
public final class StarDetailActivity extends BaseActivity {

    /* renamed from: A */
    private StarTopMovieAdapter f24525A;

    /* renamed from: w */
    private int f24528w;

    /* renamed from: y */
    private StarDetailData f24530y;

    /* renamed from: z */
    private MovieAdapter f24531z;

    /* renamed from: u */
    private String f24526u = "";

    /* renamed from: v */
    private String f24527v = "";

    /* renamed from: x */
    private int f24529x = 1;

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C6098a extends AbstractC5583c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6098a() {
            super(r2, true);
            StarDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            StarDetailData starDetailData;
            Integer follow_num;
            int intValue;
            Integer follow_num2;
            Integer follow_num3;
            StarDetailActivity starDetailActivity = StarDetailActivity.this;
            int i = 0;
            starDetailActivity.f24528w = starDetailActivity.f24528w == 1 ? 0 : 1;
            StarDetailData starDetailData2 = StarDetailActivity.this.f24530y;
            if (starDetailData2 != null) {
                starDetailData2.set_subscrib(StarDetailActivity.this.f24528w);
            }
            Integer num = null;
            if (StarDetailActivity.this.f24528w == 1) {
                StarDetailActivity starDetailActivity2 = StarDetailActivity.this;
                C1467b0.m21713e(starDetailActivity2, starDetailActivity2.getString(R.string.star_subscribed));
                starDetailData = StarDetailActivity.this.f24530y;
                if (starDetailData != null) {
                    StarDetailData starDetailData3 = StarDetailActivity.this.f24530y;
                    if (starDetailData3 != null && (follow_num3 = starDetailData3.getFollow_num()) != null) {
                        intValue = follow_num3.intValue() + 1;
                        num = Integer.valueOf(intValue);
                    }
                    starDetailData.setFollow_num(num);
                }
            } else {
                StarDetailActivity starDetailActivity3 = StarDetailActivity.this;
                C1467b0.m21713e(starDetailActivity3, starDetailActivity3.getString(R.string.cancel_star_subscribed));
                starDetailData = StarDetailActivity.this.f24530y;
                if (starDetailData != null) {
                    StarDetailData starDetailData4 = StarDetailActivity.this.f24530y;
                    if (starDetailData4 != null && (follow_num = starDetailData4.getFollow_num()) != null) {
                        intValue = follow_num.intValue() - 1;
                        num = Integer.valueOf(intValue);
                    }
                    starDetailData.setFollow_num(num);
                }
            }
            TextView textView = (TextView) StarDetailActivity.this.findViewById(R$id.tvFollow);
            StringBuilder sb = new StringBuilder();
            StarDetailData starDetailData5 = StarDetailActivity.this.f24530y;
            if (starDetailData5 != null && (follow_num2 = starDetailData5.getFollow_num()) != null) {
                i = follow_num2.intValue();
            }
            sb.append(i);
            sb.append((char) 20154);
            textView.setText(sb.toString());
            C8162c.m177c().m168l(new C5472f0(StarDetailActivity.this.f24526u, StarDetailActivity.this.f24528w));
            StarDetailActivity.this.m6329y1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C6099b extends AbstractC7605m implements AbstractC7578l<C5665h0, C7487r> {

        /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C6100a extends AbstractC7605m implements AbstractC7578l<Integer, C7487r> {

            /* renamed from: b */
            final /* synthetic */ StarDetailActivity f24534b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C6100a(StarDetailActivity starDetailActivity) {
                super(1);
                this.f24534b = starDetailActivity;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(Integer num) {
                m6326d(num.intValue());
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6326d(int i) {
                TextView textView = (TextView) this.f24534b.findViewById(R$id.tvPicIndex);
                StringBuilder sb = new StringBuilder();
                sb.append(i + 1);
                sb.append('/');
                AbstractC0842a adapter = ((ViewPager) this.f24534b.findViewById(R$id.topImageViewPager)).getAdapter();
                sb.append(adapter == null ? 0 : adapter.mo4974e());
                textView.setText(sb.toString());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6099b() {
            super(1);
            StarDetailActivity.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(C5665h0 c5665h0) {
            m6327d(c5665h0);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m6327d(C5665h0 c5665h0) {
            C7603l.m1980e(c5665h0, "$this$addOnPageChangeListener");
            c5665h0.m7669a(new C6100a(StarDetailActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$c */
    /* loaded from: classes.dex */
    public static final class C6101c extends AbstractC5583c<StarDetailData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6101c() {
            super(r2, true);
            StarDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: k */
        public void mo5480i(StarDetailData starDetailData) {
            int m2090q;
            List m2100g;
            StarDetailActivity.this.f24530y = starDetailData;
            if (starDetailData == null) {
                return;
            }
            StarDetailActivity starDetailActivity = StarDetailActivity.this;
            starDetailActivity.f24528w = starDetailData.is_subscrib();
            starDetailActivity.m6329y1();
            starDetailActivity.m15548P0(starDetailData.getUname());
            int i = R$id.topImageViewPager;
            ((ViewPager) starDetailActivity.findViewById(i)).setOffscreenPageLimit(starDetailData.getPics().size());
            ViewPager viewPager = (ViewPager) starDetailActivity.findViewById(i);
            AbstractC0557j m25370m0 = starDetailActivity.m25370m0();
            C7603l.m1981d(m25370m0, "supportFragmentManager");
            List<Pic> pics = starDetailData.getPics();
            m2090q = C7513m.m2090q(pics, 10);
            ArrayList arrayList = new ArrayList(m2090q);
            for (Pic pic : pics) {
                arrayList.add(StarTopPicFragment.f23780c.m7255a(pic.getPic_url()));
            }
            m2100g = C7512l.m2100g();
            viewPager.setAdapter(new C5414t(m25370m0, arrayList, m2100g));
            int i2 = R$id.tvPicIndex;
            int i3 = 8;
            int i4 = 0;
            ((TextView) starDetailActivity.findViewById(i2)).setVisibility(starDetailData.getPics().isEmpty() ? 8 : 0);
            ((TextView) starDetailActivity.findViewById(i2)).setText(C7603l.m1974k("1/", Integer.valueOf(starDetailData.getPics().size())));
            ((TextView) starDetailActivity.findViewById(R$id.tvInfo)).setText(starDetailData.getDetail());
            int i5 = R$id.ivAds;
            XBanner xBanner = (XBanner) starDetailActivity.findViewById(i5);
            if (starDetailData.getMiddle_adv() != null) {
                i3 = 0;
            }
            xBanner.setVisibility(i3);
            List<Advertisment> middle_adv = starDetailData.getMiddle_adv();
            if (middle_adv != null) {
                XBanner xBanner2 = (XBanner) starDetailActivity.findViewById(i5);
                boolean z = true;
                if (middle_adv.size() <= 1) {
                    z = false;
                }
                xBanner2.setAutoPlayAble(z);
                ((XBanner) starDetailActivity.findViewById(i5)).m4979y(R.layout.star_product_ad, middle_adv);
            }
            ((TextView) starDetailActivity.findViewById(R$id.tvAllVideosCount)).setText("全部" + starDetailData.getMovie_num() + " >");
            ((TextView) starDetailActivity.findViewById(R$id.tvVideosCount)).setText("代表作品（" + starDetailData.getTop5().size() + "部）");
            StarTopMovieAdapter starTopMovieAdapter = starDetailActivity.f24525A;
            if (starTopMovieAdapter != null) {
                starTopMovieAdapter.setNewData(starDetailData.getTop5());
            }
            ((TextView) starDetailActivity.findViewById(R$id.tvStarName)).setText(starDetailData.getUname());
            TextView textView = (TextView) starDetailActivity.findViewById(R$id.tvStaTopics);
            StringBuilder sb = new StringBuilder();
            sb.append('(');
            sb.append((Object) starDetailData.getCountry());
            sb.append(' ');
            sb.append(starDetailData.getJob());
            sb.append(' ');
            String boobs = starDetailData.getBoobs();
            if (boobs == null) {
                boobs = "";
            }
            sb.append(boobs);
            sb.append(')');
            textView.setText(sb.toString());
            TextView textView2 = (TextView) starDetailActivity.findViewById(R$id.tvPlay);
            StringBuilder sb2 = new StringBuilder();
            Integer click_num = starDetailData.getClick_num();
            sb2.append(click_num == null ? 0 : click_num.intValue());
            sb2.append("播放量");
            textView2.setText(sb2.toString());
            TextView textView3 = (TextView) starDetailActivity.findViewById(R$id.tvFollow);
            StringBuilder sb3 = new StringBuilder();
            Integer follow_num = starDetailData.getFollow_num();
            sb3.append(follow_num == null ? 0 : follow_num.intValue());
            sb3.append((char) 20154);
            textView3.setText(sb3.toString());
            TextView textView4 = (TextView) starDetailActivity.findViewById(R$id.tvVideoAmount);
            StringBuilder sb4 = new StringBuilder();
            Integer movie_num = starDetailData.getMovie_num();
            if (movie_num != null) {
                i4 = movie_num.intValue();
            }
            sb4.append(i4);
            sb4.append((char) 37096);
            textView4.setText(sb4.toString());
            starDetailActivity.m6328z1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$d */
    /* loaded from: classes.dex */
    public static final class C6102d extends AbstractC5583c<ListEntity<ActorMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6102d() {
            super(r2, false);
            StarDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<ActorMovie> listEntity) {
            List<ActorMovie> list;
            MovieAdapter movieAdapter;
            MovieAdapter movieAdapter2;
            List<ActorMovie> list2;
            MovieAdapter movieAdapter3;
            StarDetailActivity starDetailActivity = StarDetailActivity.this;
            int i = R$id.mRefresh;
            ((SmartRefreshLayout) starDetailActivity.findViewById(i)).m5247r();
            if (StarDetailActivity.this.f24529x == 1) {
                if (listEntity != null && (list2 = listEntity.getList()) != null && (movieAdapter3 = StarDetailActivity.this.f24531z) != null) {
                    movieAdapter3.setNewData(list2);
                }
                C7603l.m1982c(listEntity);
                if (listEntity.getList().isEmpty() && (movieAdapter2 = StarDetailActivity.this.f24531z) != null) {
                    movieAdapter2.setEmptyView(R.layout.empty_activity_two, (RecyclerView) StarDetailActivity.this.findViewById(R$id.rvAllVideos));
                }
            } else if (listEntity != null && (list = listEntity.getList()) != null && (movieAdapter = StarDetailActivity.this.f24531z) != null) {
                movieAdapter.addData((Collection) list);
            }
            C7603l.m1982c(listEntity);
            if (listEntity.getList().size() < 12) {
                ((SmartRefreshLayout) StarDetailActivity.this.findViewById(i)).m5243v();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$e */
    /* loaded from: classes.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC6103e implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC6103e() {
            StarDetailActivity.this = r1;
        }

        /* renamed from: b */
        public static final void m6322b(StarDetailActivity starDetailActivity, int i, int i2, int i3, int i4, AppBarLayout appBarLayout, int i5) {
            C7603l.m1980e(starDetailActivity, "this$0");
            float abs = Math.abs(i5) / appBarLayout.getTotalScrollRange();
            float f = 1 - abs;
            C8162c.m177c().m168l(new C5470e0(f));
            starDetailActivity.findViewById(R$id.vCover).setAlpha(abs);
            ((ConstraintLayout) starDetailActivity.findViewById(R$id.layoutTopInfo)).setAlpha(f);
            ((TextView) starDetailActivity.findViewById(R$id.tvPicIndex)).setAlpha(f);
            int i6 = R$id.btnFollow;
            ViewGroup.LayoutParams layoutParams = ((Button) starDetailActivity.findViewById(i6)).getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.setMarginStart((int) (i + (i2 * abs)));
            layoutParams2.topMargin = (int) (i3 + (i4 * abs));
            ((Button) starDetailActivity.findViewById(i6)).setLayoutParams(layoutParams2);
            ((Button) starDetailActivity.findViewById(i6)).setVisibility(0);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            StarDetailActivity starDetailActivity = StarDetailActivity.this;
            int i = R$id.appbar;
            ((AppBarLayout) starDetailActivity.findViewById(i)).getViewTreeObserver().removeOnGlobalLayoutListener(this);
            StarDetailActivity starDetailActivity2 = StarDetailActivity.this;
            int i2 = R$id.tvStarName;
            final int right = ((TextView) starDetailActivity2.findViewById(i2)).getRight() + C1471d0.m21710a(StarDetailActivity.this, 10);
            int top = ((ConstraintLayout) StarDetailActivity.this.findViewById(R$id.layoutTopInfo)).getTop();
            StarDetailActivity starDetailActivity3 = StarDetailActivity.this;
            int i3 = R$id.btnFollow;
            final int height = top - ((((Button) starDetailActivity3.findViewById(i3)).getHeight() / 2) - (((TextView) StarDetailActivity.this.findViewById(i2)).getHeight() / 2));
            final int m15130b = ((C3495u.m15130b() - ((Button) StarDetailActivity.this.findViewById(i3)).getWidth()) - C1471d0.m21710a(StarDetailActivity.this, 10)) - right;
            final int m9291y = ((C5160h.m9291y(StarDetailActivity.this) + (((ImageView) StarDetailActivity.this.findViewById(R$id.btnBack)).getHeight() / 2)) - (((Button) StarDetailActivity.this.findViewById(i3)).getHeight() / 2)) - height;
            ViewGroup.LayoutParams layoutParams = ((Button) StarDetailActivity.this.findViewById(i3)).getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.setMarginStart(right);
            layoutParams2.topMargin = height;
            ((Button) StarDetailActivity.this.findViewById(i3)).setLayoutParams(layoutParams2);
            final StarDetailActivity starDetailActivity4 = StarDetailActivity.this;
            ((AppBarLayout) StarDetailActivity.this.findViewById(i)).m11437b(new AppBarLayout.AbstractC4738e() { // from class: com.limit.cache.ui.page.main.w0
                @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4736c
                /* renamed from: a */
                public final void mo5214a(AppBarLayout appBarLayout, int i4) {
                    StarDetailActivity.ViewTreeObserver$OnGlobalLayoutListenerC6103e.m6322b(starDetailActivity4, right, m15130b, height, m9291y, appBarLayout, i4);
                }
            });
        }
    }

    /* renamed from: a1 */
    private final void m6353a1() {
        C5594i.m7839b().m7958I(this.f24526u).m2583k(C1493w.m21634f(this)).mo2505d(new C6098a());
    }

    /* renamed from: b1 */
    private final void m6352b1() {
        ((Button) findViewById(R$id.btnFollow)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.u0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m6351c1(StarDetailActivity.this, view);
            }
        });
        int i = R$id.ivAds;
        ((XBanner) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.r0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m6348f1(StarDetailActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvMore)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.n0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m6347g1(StarDetailActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvAllVideosCount)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.v0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m6346h1(StarDetailActivity.this, view);
            }
        });
        int i2 = R$id.rvVideos;
        ((RecyclerView) findViewById(i2)).setLayoutManager(new LinearLayoutManager(this, 0, false));
        StarTopMovieAdapter starTopMovieAdapter = new StarTopMovieAdapter();
        this.f24525A = starTopMovieAdapter;
        if (starTopMovieAdapter != null) {
            starTopMovieAdapter.bindToRecyclerView((RecyclerView) findViewById(i2));
        }
        StarTopMovieAdapter starTopMovieAdapter2 = this.f24525A;
        if (starTopMovieAdapter2 != null) {
            starTopMovieAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.s0
                {
                    StarDetailActivity.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                    StarDetailActivity.m6345i1(StarDetailActivity.this, baseQuickAdapter, view, i3);
                }
            });
        }
        int i3 = R$id.rvAllVideos;
        ((RecyclerView) findViewById(i3)).setLayoutManager(new GridLayoutManager(this, 2));
        MovieAdapter movieAdapter = new MovieAdapter();
        this.f24531z = movieAdapter;
        if (movieAdapter != null) {
            movieAdapter.bindToRecyclerView((RecyclerView) findViewById(i3));
        }
        MovieAdapter movieAdapter2 = this.f24531z;
        if (movieAdapter2 != null) {
            movieAdapter2.disableLoadMoreIfNotFullPage();
        }
        int i4 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i4)).m5267K(false);
        ((SmartRefreshLayout) findViewById(i4)).m5265M(new AbstractC6543e() { // from class: com.limit.cache.ui.page.main.x0
            {
                StarDetailActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
            /* renamed from: l */
            public final void mo5225l(AbstractC6532f abstractC6532f) {
                StarDetailActivity.m6344j1(StarDetailActivity.this, abstractC6532f);
            }
        });
        MovieAdapter movieAdapter3 = this.f24531z;
        if (movieAdapter3 != null) {
            movieAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.t0
                {
                    StarDetailActivity.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i5) {
                    StarDetailActivity.m6343k1(StarDetailActivity.this, baseQuickAdapter, view, i5);
                }
            });
        }
        ViewPager viewPager = (ViewPager) findViewById(R$id.topImageViewPager);
        C7603l.m1981d(viewPager, "topImageViewPager");
        C5677p.m7645a(viewPager, new C6099b());
        ((XBanner) findViewById(i)).m4983u(C6184q0.f24673a);
        ((XBanner) findViewById(i)).setOnItemClickListener(new XBanner.AbstractC6656c() { // from class: com.limit.cache.ui.page.main.p0
            {
                StarDetailActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6656c
            /* renamed from: a */
            public final void mo4977a(XBanner xBanner, Object obj, View view, int i5) {
                StarDetailActivity.m6349e1(StarDetailActivity.this, xBanner, obj, view, i5);
            }
        });
    }

    /* renamed from: c1 */
    public static final void m6351c1(StarDetailActivity starDetailActivity, View view) {
        C7603l.m1980e(starDetailActivity, "this$0");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(starDetailActivity);
        } else {
            starDetailActivity.m6353a1();
        }
    }

    /* renamed from: d1 */
    public static final void m6350d1(XBanner xBanner, Object obj, View view, int i) {
        C1457d.C1458a c1458a = C1457d.f6844a;
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Advertisment");
        c1458a.m21745f((ImageView) view.findViewById(R.id.iv_ads), ((Advertisment) obj).getPic());
    }

    /* renamed from: e1 */
    public static final void m6349e1(StarDetailActivity starDetailActivity, XBanner xBanner, Object obj, View view, int i) {
        C7603l.m1980e(starDetailActivity, "this$0");
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Advertisment");
        C5477j.m8316a(starDetailActivity, (Advertisment) obj);
    }

    /* renamed from: f1 */
    public static final void m6348f1(StarDetailActivity starDetailActivity, View view) {
        C7603l.m1980e(starDetailActivity, "this$0");
        Object tag = ((XBanner) starDetailActivity.findViewById(R$id.ivAds)).getTag();
        if (tag == null) {
            return;
        }
        C5477j.m8294s(starDetailActivity, tag.toString());
    }

    /* renamed from: g1 */
    public static final void m6347g1(StarDetailActivity starDetailActivity, View view) {
        C7603l.m1980e(starDetailActivity, "this$0");
        BottomStarInfoDialog.f23209b.m8161a(starDetailActivity.f24530y).show(starDetailActivity.m25370m0(), "BottomStarInfoDialog");
    }

    /* renamed from: h1 */
    public static final void m6346h1(StarDetailActivity starDetailActivity, View view) {
        Integer movie_num;
        String uname;
        C7603l.m1980e(starDetailActivity, "this$0");
        Bundle bundle = new Bundle();
        bundle.putString("id", starDetailActivity.f24526u);
        StarDetailData starDetailData = starDetailActivity.f24530y;
        String str = "";
        if (starDetailData != null && (uname = starDetailData.getUname()) != null) {
            str = uname;
        }
        bundle.putString("name", str);
        StarDetailData starDetailData2 = starDetailActivity.f24530y;
        int i = 0;
        if (starDetailData2 != null && (movie_num = starDetailData2.getMovie_num()) != null) {
            i = movie_num.intValue();
        }
        bundle.putInt("movieNum", i);
        bundle.putInt("isSubscribed", starDetailActivity.f24528w);
        C7487r c7487r = C7487r.f29901a;
        C5477j.m8321V(starDetailActivity, StarMoviesActivity.class, bundle);
    }

    /* renamed from: i1 */
    public static final void m6345i1(StarDetailActivity starDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TopMovie item;
        C7603l.m1980e(starDetailActivity, "this$0");
        MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
        StarTopMovieAdapter starTopMovieAdapter = starDetailActivity.f24525A;
        String str = null;
        if (starTopMovieAdapter != null && (item = starTopMovieAdapter.getItem(i)) != null) {
            str = Integer.valueOf(item.getMovie_id()).toString();
        }
        c6067a.m6491a(starDetailActivity, str);
    }

    /* renamed from: j1 */
    public static final void m6344j1(StarDetailActivity starDetailActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(starDetailActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        starDetailActivity.f24529x++;
        starDetailActivity.m6330x1();
    }

    /* renamed from: k1 */
    public static final void m6343k1(StarDetailActivity starDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7603l.m1980e(starDetailActivity, "this$0");
        MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
        MovieAdapter movieAdapter = starDetailActivity.f24531z;
        String str = null;
        if (movieAdapter != null && (item = movieAdapter.getItem(i)) != null) {
            str = item.getId();
        }
        c6067a.m6491a(starDetailActivity, str);
    }

    /* renamed from: v1 */
    public static final void m6332v1(StarDetailActivity starDetailActivity, View view) {
        C7603l.m1980e(starDetailActivity, "this$0");
        starDetailActivity.finish();
    }

    /* renamed from: w1 */
    private final void m6331w1() {
        C5594i.m7839b().m7926Y(this.f24526u).m2583k(C1493w.m21634f(this)).mo2505d(new C6101c());
    }

    /* renamed from: x1 */
    private final void m6330x1() {
        C5594i.m7839b().m7920a1(this.f24526u, String.valueOf(this.f24529x), SdkVersion.MINI_VERSION).m2583k(C1493w.m21634f(this)).mo2505d(new C6102d());
    }

    /* renamed from: y1 */
    public final void m6329y1() {
        int i = R$id.btnFollow;
        ((Button) findViewById(i)).setBackgroundResource(this.f24528w == 1 ? R.drawable.holo_btn_selector : R.drawable.normal_btn_selector);
        ((Button) findViewById(i)).setTextColor(C0464b.m25682b(this, this.f24528w == 1 ? R.color.color_33 : R.color.white));
        ((Button) findViewById(i)).setText(this.f24528w == 1 ? "已关注" : "+ 关注");
    }

    /* renamed from: z1 */
    public final void m6328z1() {
        ((AppBarLayout) findViewById(R$id.appbar)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC6103e());
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        C7603l.m1980e(obj, "event");
        if (obj instanceof C5472f0) {
            C5472f0 c5472f0 = (C5472f0) obj;
            if (!C7603l.m1984a(this.f24526u, c5472f0.m8345a())) {
                return;
            }
            this.f24528w = c5472f0.m8344b();
            m6329y1();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        super.onCreate(bundle);
        setContentView(R.layout.activity_star_detail);
        C8162c.m177c().m164p(this);
        m15552L0((Toolbar) findViewById(R$id.toolbar));
        ((ImageView) findViewById(R$id.btnBack)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.o0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m6332v1(StarDetailActivity.this, view);
            }
        });
        Intent intent = getIntent();
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("id")) == null) {
            stringExtra = str;
        }
        this.f24526u = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra2 = intent2.getStringExtra("avatar")) != null) {
            str = stringExtra2;
        }
        this.f24527v = str;
        m6352b1();
        m6331w1();
        m6330x1();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }
}
