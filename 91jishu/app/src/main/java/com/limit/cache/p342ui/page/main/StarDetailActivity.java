package com.limit.cache.p342ui.page.main;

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
import androidx.viewpager.widget.AbstractC0834a;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.Movies;
import com.blankj.utilcode.util.C3422u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.immersionbar.C5087h;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5322p;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.adapter.StarTopMovieAdapter;
import com.limit.cache.bean.ActorMovie;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Pic;
import com.limit.cache.bean.StarDetailData;
import com.limit.cache.bean.TopMovie;
import com.limit.cache.dialog.BottomStarInfoDialog;
import com.limit.cache.p336d.C5369a0;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5406z;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5523b0;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p342ui.fragment.StarTopPicFragment;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.limit.cache.p342ui.page.main.StarDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1454b0;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p425s.C7170l;
import p421f.p425s.C7171m;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.main.StarDetailActivity */
/* loaded from: classes.dex */
public final class StarDetailActivity extends BaseActivity {

    /* renamed from: A */
    private StarTopMovieAdapter f23897A;

    /* renamed from: w */
    private int f23900w;

    /* renamed from: y */
    private StarDetailData f23902y;

    /* renamed from: z */
    private MovieAdapter f23903z;

    /* renamed from: u */
    private String f23898u = "";

    /* renamed from: v */
    private String f23899v = "";

    /* renamed from: x */
    private int f23901x = 1;

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C5818a extends AbstractC5471c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5818a() {
            super(r2, true);
            StarDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            StarDetailData starDetailData;
            Integer follow_num;
            int intValue;
            Integer follow_num2;
            Integer follow_num3;
            StarDetailActivity starDetailActivity = StarDetailActivity.this;
            int i = 0;
            starDetailActivity.f23900w = starDetailActivity.f23900w == 1 ? 0 : 1;
            StarDetailData starDetailData2 = StarDetailActivity.this.f23902y;
            if (starDetailData2 != null) {
                starDetailData2.set_subscrib(StarDetailActivity.this.f23900w);
            }
            Integer num = null;
            if (StarDetailActivity.this.f23900w == 1) {
                StarDetailActivity starDetailActivity2 = StarDetailActivity.this;
                C1483z.m20581e(starDetailActivity2, starDetailActivity2.getString(R.string.star_subscribed));
                starDetailData = StarDetailActivity.this.f23902y;
                if (starDetailData != null) {
                    StarDetailData starDetailData3 = StarDetailActivity.this.f23902y;
                    if (starDetailData3 != null && (follow_num3 = starDetailData3.getFollow_num()) != null) {
                        intValue = follow_num3.intValue() + 1;
                        num = Integer.valueOf(intValue);
                    }
                    starDetailData.setFollow_num(num);
                }
            } else {
                StarDetailActivity starDetailActivity3 = StarDetailActivity.this;
                C1483z.m20581e(starDetailActivity3, starDetailActivity3.getString(R.string.cancel_star_subscribed));
                starDetailData = StarDetailActivity.this.f23902y;
                if (starDetailData != null) {
                    StarDetailData starDetailData4 = StarDetailActivity.this.f23902y;
                    if (starDetailData4 != null && (follow_num = starDetailData4.getFollow_num()) != null) {
                        intValue = follow_num.intValue() - 1;
                        num = Integer.valueOf(intValue);
                    }
                    starDetailData.setFollow_num(num);
                }
            }
            TextView textView = (TextView) StarDetailActivity.this.findViewById(R$id.tvFollow);
            StringBuilder sb = new StringBuilder();
            StarDetailData starDetailData5 = StarDetailActivity.this.f23902y;
            if (starDetailData5 != null && (follow_num2 = starDetailData5.getFollow_num()) != null) {
                i = follow_num2.intValue();
            }
            sb.append(i);
            sb.append((char) 20154);
            textView.setText(sb.toString());
            C7786c.m177c().m168l(new C5369a0(StarDetailActivity.this.f23898u, StarDetailActivity.this.f23900w));
            StarDetailActivity.this.m6055o1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C5819b extends AbstractC7263m implements AbstractC7236l<C5523b0, C7145r> {

        /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C5820a extends AbstractC7263m implements AbstractC7236l<Integer, C7145r> {

            /* renamed from: b */
            final /* synthetic */ StarDetailActivity f23906b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5820a(StarDetailActivity starDetailActivity) {
                super(1);
                this.f23906b = starDetailActivity;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(Integer num) {
                m6052d(num.intValue());
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m6052d(int i) {
                TextView textView = (TextView) this.f23906b.findViewById(R$id.tvPicIndex);
                StringBuilder sb = new StringBuilder();
                sb.append(i + 1);
                sb.append('/');
                AbstractC0834a adapter = ((ViewPager) this.f23906b.findViewById(R$id.topImageViewPager)).getAdapter();
                sb.append(adapter == null ? 0 : adapter.mo4847e());
                textView.setText(sb.toString());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5819b() {
            super(1);
            StarDetailActivity.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(C5523b0 c5523b0) {
            m6053d(c5523b0);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m6053d(C5523b0 c5523b0) {
            C7261l.m1863e(c5523b0, "$this$addOnPageChangeListener");
            c5523b0.m7001b(new C5820a(StarDetailActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$c */
    /* loaded from: classes.dex */
    public static final class C5821c extends AbstractC5471c<StarDetailData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5821c() {
            super(r2, true);
            StarDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: j */
        public void mo5349h(StarDetailData starDetailData) {
            int m1971p;
            List m1981f;
            StarDetailActivity.this.f23902y = starDetailData;
            if (starDetailData == null) {
                return;
            }
            StarDetailActivity starDetailActivity = StarDetailActivity.this;
            starDetailActivity.f23900w = starDetailData.is_subscrib();
            starDetailActivity.m6055o1();
            starDetailActivity.m14612F0(starDetailData.getUname());
            int i = R$id.topImageViewPager;
            ((ViewPager) starDetailActivity.findViewById(i)).setOffscreenPageLimit(starDetailData.getPics().size());
            ViewPager viewPager = (ViewPager) starDetailActivity.findViewById(i);
            AbstractC0557j m24335c0 = starDetailActivity.m24335c0();
            C7261l.m1864d(m24335c0, "supportFragmentManager");
            List<Pic> pics = starDetailData.getPics();
            m1971p = C7171m.m1971p(pics, 10);
            ArrayList arrayList = new ArrayList(m1971p);
            for (Pic pic : pics) {
                arrayList.add(StarTopPicFragment.f23369c.m6701a(pic.getPic_url()));
            }
            m1981f = C7170l.m1981f();
            viewPager.setAdapter(new C5322p(m24335c0, arrayList, m1981f));
            int i2 = R$id.tvPicIndex;
            int i3 = 8;
            int i4 = 0;
            ((TextView) starDetailActivity.findViewById(i2)).setVisibility(starDetailData.getPics().isEmpty() ? 8 : 0);
            ((TextView) starDetailActivity.findViewById(i2)).setText(C7261l.m1857k("1/", Integer.valueOf(starDetailData.getPics().size())));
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
                ((XBanner) starDetailActivity.findViewById(i5)).m4852y(R.layout.star_product_ad, middle_adv);
            }
            ((TextView) starDetailActivity.findViewById(R$id.tvAllVideosCount)).setText("全部" + starDetailData.getMovie_num() + " >");
            ((TextView) starDetailActivity.findViewById(R$id.tvVideosCount)).setText("代表作品（" + starDetailData.getTop5().size() + "部）");
            StarTopMovieAdapter starTopMovieAdapter = starDetailActivity.f23897A;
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
            starDetailActivity.m6054p1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$d */
    /* loaded from: classes.dex */
    public static final class C5822d extends AbstractC5471c<ListEntity<ActorMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5822d() {
            super(r2, false);
            StarDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<ActorMovie> listEntity) {
            List<ActorMovie> list;
            MovieAdapter movieAdapter;
            MovieAdapter movieAdapter2;
            List<ActorMovie> list2;
            MovieAdapter movieAdapter3;
            StarDetailActivity starDetailActivity = StarDetailActivity.this;
            int i = R$id.mRefresh;
            ((SmartRefreshLayout) starDetailActivity.findViewById(i)).m5120r();
            if (StarDetailActivity.this.f23901x == 1) {
                if (listEntity != null && (list2 = listEntity.getList()) != null && (movieAdapter3 = StarDetailActivity.this.f23903z) != null) {
                    movieAdapter3.setNewData(list2);
                }
                C7261l.m1865c(listEntity);
                if (listEntity.getList().isEmpty() && (movieAdapter2 = StarDetailActivity.this.f23903z) != null) {
                    movieAdapter2.setEmptyView(R.layout.empty_activity_two, (RecyclerView) StarDetailActivity.this.findViewById(R$id.rvAllVideos));
                }
            } else if (listEntity != null && (list = listEntity.getList()) != null && (movieAdapter = StarDetailActivity.this.f23903z) != null) {
                movieAdapter.addData((Collection) list);
            }
            C7261l.m1865c(listEntity);
            if (listEntity.getList().size() < 12) {
                ((SmartRefreshLayout) StarDetailActivity.this.findViewById(i)).m5116v();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$e */
    /* loaded from: classes.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5823e implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC5823e() {
            StarDetailActivity.this = r1;
        }

        /* renamed from: b */
        public static final void m6048b(StarDetailActivity starDetailActivity, int i, int i2, int i3, int i4, AppBarLayout appBarLayout, int i5) {
            C7261l.m1863e(starDetailActivity, "this$0");
            float abs = Math.abs(i5) / appBarLayout.getTotalScrollRange();
            float f = 1 - abs;
            C7786c.m177c().m168l(new C5406z(f));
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
            final int right = ((TextView) starDetailActivity2.findViewById(i2)).getRight() + C1454b0.m20689a(StarDetailActivity.this, 10);
            int top = ((ConstraintLayout) StarDetailActivity.this.findViewById(R$id.layoutTopInfo)).getTop();
            StarDetailActivity starDetailActivity3 = StarDetailActivity.this;
            int i3 = R$id.btnFollow;
            final int height = top - ((((Button) starDetailActivity3.findViewById(i3)).getHeight() / 2) - (((TextView) StarDetailActivity.this.findViewById(i2)).getHeight() / 2));
            final int m14219b = ((C3422u.m14219b() - ((Button) StarDetailActivity.this.findViewById(i3)).getWidth()) - C1454b0.m20689a(StarDetailActivity.this, 10)) - right;
            final int m8381y = ((C5087h.m8381y(StarDetailActivity.this) + (((ImageView) StarDetailActivity.this.findViewById(R$id.btnBack)).getHeight() / 2)) - (((Button) StarDetailActivity.this.findViewById(i3)).getHeight() / 2)) - height;
            ViewGroup.LayoutParams layoutParams = ((Button) StarDetailActivity.this.findViewById(i3)).getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.setMarginStart(right);
            layoutParams2.topMargin = height;
            ((Button) StarDetailActivity.this.findViewById(i3)).setLayoutParams(layoutParams2);
            final StarDetailActivity starDetailActivity4 = StarDetailActivity.this;
            ((AppBarLayout) StarDetailActivity.this.findViewById(i)).m10527b(new AppBarLayout.AbstractC4665e() { // from class: com.limit.cache.ui.page.main.l0
                @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4663c
                /* renamed from: a */
                public final void mo5087a(AppBarLayout appBarLayout, int i4) {
                    StarDetailActivity.ViewTreeObserver$OnGlobalLayoutListenerC5823e.m6048b(starDetailActivity4, right, m14219b, height, m8381y, appBarLayout, i4);
                }
            });
        }
    }

    /* renamed from: Q0 */
    private final void m6079Q0() {
        C5482i.m7101b().m7209C(this.f23898u).m2454k(C1477v.m20621f(this)).mo2376d(new C5818a());
    }

    /* renamed from: R0 */
    private final void m6078R0() {
        ((Button) findViewById(R$id.btnFollow)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.j0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m6077S0(StarDetailActivity.this, view);
            }
        });
        int i = R$id.ivAds;
        ((XBanner) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.g0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m6074V0(StarDetailActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvMore)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.c0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m6073W0(StarDetailActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvAllVideosCount)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.k0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m6072X0(StarDetailActivity.this, view);
            }
        });
        int i2 = R$id.rvVideos;
        ((RecyclerView) findViewById(i2)).setLayoutManager(new LinearLayoutManager(this, 0, false));
        StarTopMovieAdapter starTopMovieAdapter = new StarTopMovieAdapter();
        this.f23897A = starTopMovieAdapter;
        if (starTopMovieAdapter != null) {
            starTopMovieAdapter.bindToRecyclerView((RecyclerView) findViewById(i2));
        }
        StarTopMovieAdapter starTopMovieAdapter2 = this.f23897A;
        if (starTopMovieAdapter2 != null) {
            starTopMovieAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.h0
                {
                    StarDetailActivity.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                    StarDetailActivity.m6071Y0(StarDetailActivity.this, baseQuickAdapter, view, i3);
                }
            });
        }
        int i3 = R$id.rvAllVideos;
        ((RecyclerView) findViewById(i3)).setLayoutManager(new GridLayoutManager(this, 2));
        MovieAdapter movieAdapter = new MovieAdapter();
        this.f23903z = movieAdapter;
        if (movieAdapter != null) {
            movieAdapter.bindToRecyclerView((RecyclerView) findViewById(i3));
        }
        MovieAdapter movieAdapter2 = this.f23903z;
        if (movieAdapter2 != null) {
            movieAdapter2.disableLoadMoreIfNotFullPage();
        }
        int i4 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i4)).m5140K(false);
        ((SmartRefreshLayout) findViewById(i4)).m5138M(new AbstractC6201e() { // from class: com.limit.cache.ui.page.main.m0
            {
                StarDetailActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
            /* renamed from: p */
            public final void mo5098p(AbstractC6190f abstractC6190f) {
                StarDetailActivity.m6070Z0(StarDetailActivity.this, abstractC6190f);
            }
        });
        MovieAdapter movieAdapter3 = this.f23903z;
        if (movieAdapter3 != null) {
            movieAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.i0
                {
                    StarDetailActivity.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i5) {
                    StarDetailActivity.m6069a1(StarDetailActivity.this, baseQuickAdapter, view, i5);
                }
            });
        }
        ViewPager viewPager = (ViewPager) findViewById(R$id.topImageViewPager);
        C7261l.m1864d(viewPager, "topImageViewPager");
        C5534k.m6990a(viewPager, new C5819b());
        ((XBanner) findViewById(i)).m4856u(C5864f0.f23998a);
        ((XBanner) findViewById(i)).setOnItemClickListener(new XBanner.AbstractC6314c() { // from class: com.limit.cache.ui.page.main.e0
            {
                StarDetailActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6314c
            /* renamed from: a */
            public final void mo4850a(XBanner xBanner, Object obj, View view, int i5) {
                StarDetailActivity.m6075U0(StarDetailActivity.this, xBanner, obj, view, i5);
            }
        });
    }

    /* renamed from: S0 */
    public static final void m6077S0(StarDetailActivity starDetailActivity, View view) {
        C7261l.m1863e(starDetailActivity, "this$0");
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(starDetailActivity);
        } else {
            starDetailActivity.m6079Q0();
        }
    }

    /* renamed from: T0 */
    public static final void m6076T0(XBanner xBanner, Object obj, View view, int i) {
        C1445c.C1446a c1446a = C1445c.f6845a;
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Advertisment");
        c1446a.m20702f((ImageView) view.findViewById(R.id.iv_ads), ((Advertisment) obj).getPic());
    }

    /* renamed from: U0 */
    public static final void m6075U0(StarDetailActivity starDetailActivity, XBanner xBanner, Object obj, View view, int i) {
        C7261l.m1863e(starDetailActivity, "this$0");
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Advertisment");
        C5377i.m7513a(starDetailActivity, (Advertisment) obj);
    }

    /* renamed from: V0 */
    public static final void m6074V0(StarDetailActivity starDetailActivity, View view) {
        C7261l.m1863e(starDetailActivity, "this$0");
        Object tag = ((XBanner) starDetailActivity.findViewById(R$id.ivAds)).getTag();
        if (tag == null) {
            return;
        }
        C5377i.m7499o(starDetailActivity, tag.toString());
    }

    /* renamed from: W0 */
    public static final void m6073W0(StarDetailActivity starDetailActivity, View view) {
        C7261l.m1863e(starDetailActivity, "this$0");
        BottomStarInfoDialog.f22929b.m7370a(starDetailActivity.f23902y).show(starDetailActivity.m24335c0(), "BottomStarInfoDialog");
    }

    /* renamed from: X0 */
    public static final void m6072X0(StarDetailActivity starDetailActivity, View view) {
        Integer movie_num;
        String uname;
        C7261l.m1863e(starDetailActivity, "this$0");
        Bundle bundle = new Bundle();
        bundle.putString("id", starDetailActivity.f23898u);
        StarDetailData starDetailData = starDetailActivity.f23902y;
        String str = "";
        if (starDetailData != null && (uname = starDetailData.getUname()) != null) {
            str = uname;
        }
        bundle.putString("name", str);
        StarDetailData starDetailData2 = starDetailActivity.f23902y;
        int i = 0;
        if (starDetailData2 != null && (movie_num = starDetailData2.getMovie_num()) != null) {
            i = movie_num.intValue();
        }
        bundle.putInt("movieNum", i);
        bundle.putInt("isSubscribed", starDetailActivity.f23900w);
        C7145r c7145r = C7145r.f29143a;
        C5377i.m7523O(starDetailActivity, StarMoviesActivity.class, bundle);
    }

    /* renamed from: Y0 */
    public static final void m6071Y0(StarDetailActivity starDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TopMovie item;
        C7261l.m1863e(starDetailActivity, "this$0");
        MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
        StarTopMovieAdapter starTopMovieAdapter = starDetailActivity.f23897A;
        String str = null;
        if (starTopMovieAdapter != null && (item = starTopMovieAdapter.getItem(i)) != null) {
            str = Integer.valueOf(item.getMovie_id()).toString();
        }
        c5789a.m6184a(starDetailActivity, str);
    }

    /* renamed from: Z0 */
    public static final void m6070Z0(StarDetailActivity starDetailActivity, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(starDetailActivity, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        starDetailActivity.f23901x++;
        starDetailActivity.m6056n1();
    }

    /* renamed from: a1 */
    public static final void m6069a1(StarDetailActivity starDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7261l.m1863e(starDetailActivity, "this$0");
        MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
        MovieAdapter movieAdapter = starDetailActivity.f23903z;
        String str = null;
        if (movieAdapter != null && (item = movieAdapter.getItem(i)) != null) {
            str = item.getId();
        }
        c5789a.m6184a(starDetailActivity, str);
    }

    /* renamed from: l1 */
    public static final void m6058l1(StarDetailActivity starDetailActivity, View view) {
        C7261l.m1863e(starDetailActivity, "this$0");
        starDetailActivity.finish();
    }

    /* renamed from: m1 */
    private final void m6057m1() {
        C5482i.m7101b().m7185O(this.f23898u).m2454k(C1477v.m20621f(this)).mo2376d(new C5821c());
    }

    /* renamed from: n1 */
    private final void m6056n1() {
        C5482i.m7101b().m7204E0(this.f23898u, String.valueOf(this.f23901x), SdkVersion.MINI_VERSION).m2454k(C1477v.m20621f(this)).mo2376d(new C5822d());
    }

    /* renamed from: o1 */
    public final void m6055o1() {
        int i = R$id.btnFollow;
        ((Button) findViewById(i)).setBackgroundResource(this.f23900w == 1 ? R.drawable.holo_btn_selector : R.drawable.normal_btn_selector);
        ((Button) findViewById(i)).setTextColor(C0464b.m24647b(this, this.f23900w == 1 ? R.color.color_33 : R.color.white));
        ((Button) findViewById(i)).setText(this.f23900w == 1 ? "已关注" : "+ 关注");
    }

    /* renamed from: p1 */
    public final void m6054p1() {
        ((AppBarLayout) findViewById(R$id.appbar)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5823e());
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        C7261l.m1863e(obj, "event");
        if (obj instanceof C5369a0) {
            C5369a0 c5369a0 = (C5369a0) obj;
            if (!C7261l.m1867a(this.f23898u, c5369a0.m7539a())) {
                return;
            }
            this.f23900w = c5369a0.m7538b();
            m6055o1();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        super.onCreate(bundle);
        setContentView(R.layout.activity_star_detail);
        C7786c.m177c().m164p(this);
        m14616B0((Toolbar) findViewById(R$id.toolbar));
        ((ImageView) findViewById(R$id.btnBack)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.d0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m6058l1(StarDetailActivity.this, view);
            }
        });
        Intent intent = getIntent();
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("id")) == null) {
            stringExtra = str;
        }
        this.f23898u = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra2 = intent2.getStringExtra("avatar")) != null) {
            str = stringExtra2;
        }
        this.f23899v = str;
        m6078R0();
        m6057m1();
        m6056n1();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }
}
