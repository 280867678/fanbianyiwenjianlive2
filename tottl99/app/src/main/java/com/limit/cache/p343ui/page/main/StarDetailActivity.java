package com.limit.cache.p343ui.page.main;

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
import androidx.core.content.C0453b;
import androidx.fragment.app.AbstractC0546j;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.AbstractC0817a;
import androidx.viewpager.widget.ViewPager;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.Movies;
import com.blankj.utilcode.util.C3404u;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.immersionbar.C5062h;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.C5297p;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.adapter.StarTopMovieAdapter;
import com.limit.cache.bean.ActorMovie;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Pic;
import com.limit.cache.bean.StarDetailData;
import com.limit.cache.bean.TopMovie;
import com.limit.cache.dialog.BottomStarInfoDialog;
import com.limit.cache.p337d.C5344a0;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5381z;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5497b0;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p343ui.fragment.StarTopPicFragment;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.limit.cache.p343ui.page.main.StarDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1436b0;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p427s.C7143l;
import p423f.p427s.C7144m;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.main.StarDetailActivity */
/* loaded from: classes.dex */
public final class StarDetailActivity extends BaseActivity {

    /* renamed from: A */
    private StarTopMovieAdapter f21745A;

    /* renamed from: w */
    private int f21748w;

    /* renamed from: y */
    private StarDetailData f21750y;

    /* renamed from: z */
    private MovieAdapter f21751z;

    /* renamed from: u */
    private String f21746u = "";

    /* renamed from: v */
    private String f21747v = "";

    /* renamed from: x */
    private int f21749x = 1;

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C5792a extends AbstractC5445c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5792a() {
            super(r2, true);
            StarDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            StarDetailData starDetailData;
            Integer follow_num;
            int intValue;
            Integer follow_num2;
            Integer follow_num3;
            StarDetailActivity starDetailActivity = StarDetailActivity.this;
            int i = 0;
            starDetailActivity.f21748w = starDetailActivity.f21748w == 1 ? 0 : 1;
            StarDetailData starDetailData2 = StarDetailActivity.this.f21750y;
            if (starDetailData2 != null) {
                starDetailData2.set_subscrib(StarDetailActivity.this.f21748w);
            }
            Integer num = null;
            if (StarDetailActivity.this.f21748w == 1) {
                StarDetailActivity starDetailActivity2 = StarDetailActivity.this;
                C1465z.m7463e(starDetailActivity2, starDetailActivity2.getString(R.string.star_subscribed));
                starDetailData = StarDetailActivity.this.f21750y;
                if (starDetailData != null) {
                    StarDetailData starDetailData3 = StarDetailActivity.this.f21750y;
                    if (starDetailData3 != null && (follow_num3 = starDetailData3.getFollow_num()) != null) {
                        intValue = follow_num3.intValue() + 1;
                        num = Integer.valueOf(intValue);
                    }
                    starDetailData.setFollow_num(num);
                }
            } else {
                StarDetailActivity starDetailActivity3 = StarDetailActivity.this;
                C1465z.m7463e(starDetailActivity3, starDetailActivity3.getString(R.string.cancel_star_subscribed));
                starDetailData = StarDetailActivity.this.f21750y;
                if (starDetailData != null) {
                    StarDetailData starDetailData4 = StarDetailActivity.this.f21750y;
                    if (starDetailData4 != null && (follow_num = starDetailData4.getFollow_num()) != null) {
                        intValue = follow_num.intValue() - 1;
                        num = Integer.valueOf(intValue);
                    }
                    starDetailData.setFollow_num(num);
                }
            }
            TextView textView = (TextView) StarDetailActivity.this.findViewById(R$id.tvFollow);
            StringBuilder sb = new StringBuilder();
            StarDetailData starDetailData5 = StarDetailActivity.this.f21750y;
            if (starDetailData5 != null && (follow_num2 = starDetailData5.getFollow_num()) != null) {
                i = follow_num2.intValue();
            }
            sb.append(i);
            sb.append((char) 20154);
            textView.setText(sb.toString());
            C7759c.m32683c().mo26425l(new C5344a0(StarDetailActivity.this.f21746u, StarDetailActivity.this.f21748w));
            StarDetailActivity.this.m25687o1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C5793b extends AbstractC7236m implements AbstractC7209l<C5497b0, C7118r> {

        /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$b$a */
        /* loaded from: classes.dex */
        public static final class C5794a extends AbstractC7236m implements AbstractC7209l<Integer, C7118r> {

            /* renamed from: b */
            final /* synthetic */ StarDetailActivity f21754b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5794a(StarDetailActivity starDetailActivity) {
                super(1);
                this.f21754b = starDetailActivity;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(Integer num) {
                mo21503d(num.intValue());
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21503d(int i) {
                TextView textView = (TextView) this.f21754b.findViewById(R$id.tvPicIndex);
                StringBuilder sb = new StringBuilder();
                sb.append(i + 1);
                sb.append('/');
                AbstractC0817a adapter = ((ViewPager) this.f21754b.findViewById(R$id.topImageViewPager)).getAdapter();
                sb.append(adapter == null ? 0 : adapter.mo4931e());
                textView.setText(sb.toString());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5793b() {
            super(1);
            StarDetailActivity.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(C5497b0 c5497b0) {
            mo21502d(c5497b0);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21502d(C5497b0 c5497b0) {
            C7234l.m30617e(c5497b0, "$this$addOnPageChangeListener");
            c5497b0.mo21145b(new C5794a(StarDetailActivity.this));
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$c */
    /* loaded from: classes.dex */
    public static final class C5795c extends AbstractC5445c<StarDetailData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5795c() {
            super(r2, true);
            StarDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        @SuppressLint({"SetTextI18n"})
        /* renamed from: j */
        public void mo19264h(StarDetailData starDetailData) {
            int m30495p;
            List m30485f;
            StarDetailActivity.this.f21750y = starDetailData;
            if (starDetailData == null) {
                return;
            }
            StarDetailActivity starDetailActivity = StarDetailActivity.this;
            starDetailActivity.f21748w = starDetailData.is_subscrib();
            starDetailActivity.m25687o1();
            starDetailActivity.mo12190F0(starDetailData.getUname());
            int i = R$id.topImageViewPager;
            ((ViewPager) starDetailActivity.findViewById(i)).setOffscreenPageLimit(starDetailData.getPics().size());
            ViewPager viewPager = (ViewPager) starDetailActivity.findViewById(i);
            AbstractC0546j mo3155c0 = starDetailActivity.mo3155c0();
            C7234l.m30616d(mo3155c0, "supportFragmentManager");
            List<Pic> pics = starDetailData.getPics();
            m30495p = C7144m.m30495p(pics, 10);
            ArrayList arrayList = new ArrayList(m30495p);
            for (Pic pic : pics) {
                arrayList.add(StarTopPicFragment.f21217c.mo21261a(pic.getPic_url()));
            }
            m30485f = C7143l.m30485f();
            viewPager.setAdapter(new C5297p(mo3155c0, arrayList, m30485f));
            int i2 = R$id.tvPicIndex;
            int i3 = 8;
            int i4 = 0;
            ((TextView) starDetailActivity.findViewById(i2)).setVisibility(starDetailData.getPics().isEmpty() ? 8 : 0);
            ((TextView) starDetailActivity.findViewById(i2)).setText(C7234l.m30623k("1/", Integer.valueOf(starDetailData.getPics().size())));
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
                ((XBanner) starDetailActivity.findViewById(i5)).mo23223y(R.layout.star_product_ad, middle_adv);
            }
            ((TextView) starDetailActivity.findViewById(R$id.tvAllVideosCount)).setText("全部" + starDetailData.getMovie_num() + " >");
            ((TextView) starDetailActivity.findViewById(R$id.tvVideosCount)).setText("代表作品（" + starDetailData.getTop5().size() + "部）");
            StarTopMovieAdapter starTopMovieAdapter = starDetailActivity.f21745A;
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
            starDetailActivity.m25688p1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$d */
    /* loaded from: classes.dex */
    public static final class C5796d extends AbstractC5445c<ListEntity<ActorMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5796d() {
            super(r2, false);
            StarDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<ActorMovie> listEntity) {
            List<ActorMovie> list;
            MovieAdapter movieAdapter;
            MovieAdapter movieAdapter2;
            List<ActorMovie> list2;
            MovieAdapter movieAdapter3;
            StarDetailActivity starDetailActivity = StarDetailActivity.this;
            int i = R$id.mRefresh;
            ((SmartRefreshLayout) starDetailActivity.findViewById(i)).mo22382r();
            if (StarDetailActivity.this.f21749x == 1) {
                if (listEntity != null && (list2 = listEntity.getList()) != null && (movieAdapter3 = StarDetailActivity.this.f21751z) != null) {
                    movieAdapter3.setNewData(list2);
                }
                C7234l.m30615c(listEntity);
                if (listEntity.getList().isEmpty() && (movieAdapter2 = StarDetailActivity.this.f21751z) != null) {
                    movieAdapter2.setEmptyView(R.layout.empty_activity_two, (RecyclerView) StarDetailActivity.this.findViewById(R$id.rvAllVideos));
                }
            } else if (listEntity != null && (list = listEntity.getList()) != null && (movieAdapter = StarDetailActivity.this.f21751z) != null) {
                movieAdapter.addData((Collection) list);
            }
            C7234l.m30615c(listEntity);
            if (listEntity.getList().size() < 12) {
                ((SmartRefreshLayout) StarDetailActivity.this.findViewById(i)).mo22392v();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.StarDetailActivity$e */
    /* loaded from: classes.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5797e implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserver$OnGlobalLayoutListenerC5797e() {
            StarDetailActivity.this = r1;
        }

        /* renamed from: b */
        public static final void m25699b(StarDetailActivity starDetailActivity, int i, int i2, int i3, int i4, AppBarLayout appBarLayout, int i5) {
            C7234l.m30617e(starDetailActivity, "this$0");
            float abs = Math.abs(i5) / appBarLayout.getTotalScrollRange();
            float f = 1 - abs;
            C7759c.m32683c().mo26425l(new C5381z(f));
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
            final int right = ((TextView) starDetailActivity2.findViewById(i2)).getRight() + C1436b0.m7349a(StarDetailActivity.this, 10);
            int top = ((ConstraintLayout) StarDetailActivity.this.findViewById(R$id.layoutTopInfo)).getTop();
            StarDetailActivity starDetailActivity3 = StarDetailActivity.this;
            int i3 = R$id.btnFollow;
            final int height = top - ((((Button) starDetailActivity3.findViewById(i3)).getHeight() / 2) - (((TextView) StarDetailActivity.this.findViewById(i2)).getHeight() / 2));
            final int m15607b = ((C3404u.m15607b() - ((Button) StarDetailActivity.this.findViewById(i3)).getWidth()) - C1436b0.m7349a(StarDetailActivity.this, 10)) - right;
            final int m22690y = ((C5062h.m22690y(StarDetailActivity.this) + (((ImageView) StarDetailActivity.this.findViewById(R$id.btnBack)).getHeight() / 2)) - (((Button) StarDetailActivity.this.findViewById(i3)).getHeight() / 2)) - height;
            ViewGroup.LayoutParams layoutParams = ((Button) StarDetailActivity.this.findViewById(i3)).getLayoutParams();
            Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.setMarginStart(right);
            layoutParams2.topMargin = height;
            ((Button) StarDetailActivity.this.findViewById(i3)).setLayoutParams(layoutParams2);
            final StarDetailActivity starDetailActivity4 = StarDetailActivity.this;
            ((AppBarLayout) StarDetailActivity.this.findViewById(i)).mo16119b(new AppBarLayout.AbstractC4643e() { // from class: com.limit.cache.ui.page.main.l0
                @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4641c
                /* renamed from: a */
                public final void mo16199a(AppBarLayout appBarLayout, int i4) {
                    StarDetailActivity.ViewTreeObserver$OnGlobalLayoutListenerC5797e.m25699b(starDetailActivity4, right, m15607b, height, m22690y, appBarLayout, i4);
                }
            });
        }
    }

    /* renamed from: Q0 */
    private final void m25663Q0() {
        C5456i.m24297b().mo20982C(this.f21746u).mo24599k(C1459v.m7424f(this)).mo24598d(new C5792a());
    }

    /* renamed from: R0 */
    private final void m25664R0() {
        ((Button) findViewById(R$id.btnFollow)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.j0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m25665S0(StarDetailActivity.this, view);
            }
        });
        int i = R$id.ivAds;
        ((XBanner) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.g0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m25668V0(StarDetailActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvMore)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.c0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m25669W0(StarDetailActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tvAllVideosCount)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.k0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m25670X0(StarDetailActivity.this, view);
            }
        });
        int i2 = R$id.rvVideos;
        ((RecyclerView) findViewById(i2)).setLayoutManager(new LinearLayoutManager(this, 0, false));
        StarTopMovieAdapter starTopMovieAdapter = new StarTopMovieAdapter();
        this.f21745A = starTopMovieAdapter;
        if (starTopMovieAdapter != null) {
            starTopMovieAdapter.bindToRecyclerView((RecyclerView) findViewById(i2));
        }
        StarTopMovieAdapter starTopMovieAdapter2 = this.f21745A;
        if (starTopMovieAdapter2 != null) {
            starTopMovieAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.h0
                {
                    StarDetailActivity.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                    StarDetailActivity.m25671Y0(StarDetailActivity.this, baseQuickAdapter, view, i3);
                }
            });
        }
        int i3 = R$id.rvAllVideos;
        ((RecyclerView) findViewById(i3)).setLayoutManager(new GridLayoutManager(this, 2));
        MovieAdapter movieAdapter = new MovieAdapter();
        this.f21751z = movieAdapter;
        if (movieAdapter != null) {
            movieAdapter.bindToRecyclerView((RecyclerView) findViewById(i3));
        }
        MovieAdapter movieAdapter2 = this.f21751z;
        if (movieAdapter2 != null) {
            movieAdapter2.disableLoadMoreIfNotFullPage();
        }
        int i4 = R$id.mRefresh;
        ((SmartRefreshLayout) findViewById(i4)).mo22352K(false);
        ((SmartRefreshLayout) findViewById(i4)).mo22354M(new AbstractC6174e() { // from class: com.limit.cache.ui.page.main.m0
            {
                StarDetailActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
            /* renamed from: p */
            public final void mo20881p(AbstractC6163f abstractC6163f) {
                StarDetailActivity.m25672Z0(StarDetailActivity.this, abstractC6163f);
            }
        });
        MovieAdapter movieAdapter3 = this.f21751z;
        if (movieAdapter3 != null) {
            movieAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.i0
                {
                    StarDetailActivity.this = this;
                }

                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i5) {
                    StarDetailActivity.m25673a1(StarDetailActivity.this, baseQuickAdapter, view, i5);
                }
            });
        }
        ViewPager viewPager = (ViewPager) findViewById(R$id.topImageViewPager);
        C7234l.m30616d(viewPager, "topImageViewPager");
        C5508k.m24451a(viewPager, new C5793b());
        ((XBanner) findViewById(i)).mo23221u(C5838f0.f21846a);
        ((XBanner) findViewById(i)).setOnItemClickListener(new XBanner.AbstractC6287c() { // from class: com.limit.cache.ui.page.main.e0
            {
                StarDetailActivity.this = this;
            }

            @Override // com.stx.xhb.xbanner.XBanner.AbstractC6287c
            /* renamed from: a */
            public final void mo19343a(XBanner xBanner, Object obj, View view, int i5) {
                StarDetailActivity.m25667U0(StarDetailActivity.this, xBanner, obj, view, i5);
            }
        });
    }

    /* renamed from: S0 */
    public static final void m25665S0(StarDetailActivity starDetailActivity, View view) {
        C7234l.m30617e(starDetailActivity, "this$0");
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(starDetailActivity);
        } else {
            starDetailActivity.m25663Q0();
        }
    }

    /* renamed from: T0 */
    public static final void m25666T0(XBanner xBanner, Object obj, View view, int i) {
        C1427c.C1428a c1428a = C1427c.f6839a;
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Advertisment");
        c1428a.mo6742f((ImageView) view.findViewById(R.id.iv_ads), ((Advertisment) obj).getPic());
    }

    /* renamed from: U0 */
    public static final void m25667U0(StarDetailActivity starDetailActivity, XBanner xBanner, Object obj, View view, int i) {
        C7234l.m30617e(starDetailActivity, "this$0");
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.basics.frame.bean.Advertisment");
        C5352i.m23823a(starDetailActivity, (Advertisment) obj);
    }

    /* renamed from: V0 */
    public static final void m25668V0(StarDetailActivity starDetailActivity, View view) {
        C7234l.m30617e(starDetailActivity, "this$0");
        Object tag = ((XBanner) starDetailActivity.findViewById(R$id.ivAds)).getTag();
        if (tag == null) {
            return;
        }
        C5352i.m23837o(starDetailActivity, tag.toString());
    }

    /* renamed from: W0 */
    public static final void m25669W0(StarDetailActivity starDetailActivity, View view) {
        C7234l.m30617e(starDetailActivity, "this$0");
        BottomStarInfoDialog.f20776b.mo20878a(starDetailActivity.f21750y).show(starDetailActivity.mo3155c0(), "BottomStarInfoDialog");
    }

    /* renamed from: X0 */
    public static final void m25670X0(StarDetailActivity starDetailActivity, View view) {
        Integer movie_num;
        String uname;
        C7234l.m30617e(starDetailActivity, "this$0");
        Bundle bundle = new Bundle();
        bundle.putString("id", starDetailActivity.f21746u);
        StarDetailData starDetailData = starDetailActivity.f21750y;
        String str = "";
        if (starDetailData != null && (uname = starDetailData.getUname()) != null) {
            str = uname;
        }
        bundle.putString("name", str);
        StarDetailData starDetailData2 = starDetailActivity.f21750y;
        int i = 0;
        if (starDetailData2 != null && (movie_num = starDetailData2.getMovie_num()) != null) {
            i = movie_num.intValue();
        }
        bundle.putInt("movieNum", i);
        bundle.putInt("isSubscribed", starDetailActivity.f21748w);
        C7118r c7118r = C7118r.f26294a;
        C5352i.m23813O(starDetailActivity, StarMoviesActivity.class, bundle);
    }

    /* renamed from: Y0 */
    public static final void m25671Y0(StarDetailActivity starDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TopMovie item;
        C7234l.m30617e(starDetailActivity, "this$0");
        MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
        StarTopMovieAdapter starTopMovieAdapter = starDetailActivity.f21745A;
        String str = null;
        if (starTopMovieAdapter != null && (item = starTopMovieAdapter.getItem(i)) != null) {
            str = Integer.valueOf(item.getMovie_id()).toString();
        }
        c5763a.mo21475a(starDetailActivity, str);
    }

    /* renamed from: Z0 */
    public static final void m25672Z0(StarDetailActivity starDetailActivity, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(starDetailActivity, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        starDetailActivity.f21749x++;
        starDetailActivity.m25686n1();
    }

    /* renamed from: a1 */
    public static final void m25673a1(StarDetailActivity starDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7234l.m30617e(starDetailActivity, "this$0");
        MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
        MovieAdapter movieAdapter = starDetailActivity.f21751z;
        String str = null;
        if (movieAdapter != null && (item = movieAdapter.getItem(i)) != null) {
            str = item.getId();
        }
        c5763a.mo21475a(starDetailActivity, str);
    }

    /* renamed from: l1 */
    public static final void m25684l1(StarDetailActivity starDetailActivity, View view) {
        C7234l.m30617e(starDetailActivity, "this$0");
        starDetailActivity.finish();
    }

    /* renamed from: m1 */
    private final void m25685m1() {
        C5456i.m24297b().mo21006O(this.f21746u).mo24599k(C1459v.m7424f(this)).mo24598d(new C5795c());
    }

    /* renamed from: n1 */
    private final void m25686n1() {
        C5456i.m24297b().mo20987E0(this.f21746u, String.valueOf(this.f21749x), SdkVersion.MINI_VERSION).mo24599k(C1459v.m7424f(this)).mo24598d(new C5796d());
    }

    /* renamed from: o1 */
    public final void m25687o1() {
        int i = R$id.btnFollow;
        ((Button) findViewById(i)).setBackgroundResource(this.f21748w == 1 ? R.drawable.holo_btn_selector : R.drawable.normal_btn_selector);
        ((Button) findViewById(i)).setTextColor(C0453b.m2466b(this, this.f21748w == 1 ? R.color.color_33 : R.color.white));
        ((Button) findViewById(i)).setText(this.f21748w == 1 ? "已关注" : "+ 关注");
    }

    /* renamed from: p1 */
    public final void m25688p1() {
        ((AppBarLayout) findViewById(R$id.appbar)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5797e());
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        C7234l.m30617e(obj, "event");
        if (obj instanceof C5344a0) {
            C5344a0 c5344a0 = (C5344a0) obj;
            if (!C7234l.m30613a(this.f21746u, c5344a0.mo20821a())) {
                return;
            }
            this.f21748w = c5344a0.mo20822b();
            m25687o1();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        super.onCreate(bundle);
        setContentView(R.layout.activity_star_detail);
        C7759c.m32683c().mo26426p(this);
        mo12187B0((Toolbar) findViewById(R$id.toolbar));
        ((ImageView) findViewById(R$id.btnBack)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.d0
            {
                StarDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StarDetailActivity.m25684l1(StarDetailActivity.this, view);
            }
        });
        Intent intent = getIntent();
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("id")) == null) {
            stringExtra = str;
        }
        this.f21746u = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null && (stringExtra2 = intent2.getStringExtra("avatar")) != null) {
            str = stringExtra2;
        }
        this.f21747v = str;
        m25664R0();
        m25685m1();
        m25686n1();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }
}
