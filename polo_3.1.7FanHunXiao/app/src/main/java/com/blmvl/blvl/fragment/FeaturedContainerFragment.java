package com.blmvl.blvl.fragment;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.p001v4.view.ViewPager;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.blmvl.blvl.activity.SearchActivity;
import com.blmvl.blvl.event.RefreshFeaturedVideoEvent;
import com.blmvl.blvl.event.RefreshFeaturedVideoListEvent;
import com.blmvl.blvl.event.VideoPauseEvent;
import com.blmvl.blvl.fragment.FeaturedContainerFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsFragment;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import p067e.p130f.p148b.p149a.ViewPagerHelper;
import p067e.p130f.p148b.p149a.p151e.UIUtil;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerIndicator;
import p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class FeaturedContainerFragment extends AbsFragment {

    /* renamed from: b */
    public MagicIndicator f1154b;

    /* renamed from: c */
    public MyViewPager f1155c;

    /* renamed from: d */
    public List<String> f1156d = null;

    /* renamed from: e */
    public FrameLayout f1157e;

    /* renamed from: com.blmvl.blvl.fragment.FeaturedContainerFragment$a */
    /* loaded from: classes.dex */
    public class C0749a implements ViewPager.OnPageChangeListener {
        public C0749a(FeaturedContainerFragment featuredContainerFragment) {
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            if (i == 0) {
                EventBus.m309d().m320a(new VideoPauseEvent(1));
            } else {
                EventBus.m309d().m320a(new VideoPauseEvent(2));
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.FeaturedContainerFragment$b */
    /* loaded from: classes.dex */
    public class C0750b extends CommonNavigatorAdapter {
        public C0750b() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (FeaturedContainerFragment.this.f1156d == null) {
                return 0;
            }
            return FeaturedContainerFragment.this.f1156d.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, final int i) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) FeaturedContainerFragment.this.f1156d.get(i));
            scaleTransitionPagerTitleView.setTextSize(16.0f);
            scaleTransitionPagerTitleView.setNormalColor(FeaturedContainerFragment.this.getResources().getColor(R.color.color_80fff));
            scaleTransitionPagerTitleView.setSelectedColor(FeaturedContainerFragment.this.getResources().getColor(R.color.white));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeaturedContainerFragment.C0750b.this.m20480a(i, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m20480a(int i, View view) {
            FeaturedContainerFragment.this.f1155c.setCurrentItem(i);
            if (i == 0) {
                EventBus.m309d().m320a(new RefreshFeaturedVideoListEvent(2));
            } else {
                EventBus.m309d().m320a(new RefreshFeaturedVideoListEvent(1));
            }
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setMode(2);
            linePagerIndicator.setLineHeight(UIUtil.m8988a(context, 3.0d));
            linePagerIndicator.setLineWidth(UIUtil.m8988a(context, 16.0d));
            linePagerIndicator.setRoundRadius(UIUtil.m8988a(context, 5.0d));
            linePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator.setEndInterpolator(new DecelerateInterpolator(1.5f));
            linePagerIndicator.setColors(Integer.valueOf(FeaturedContainerFragment.this.getResources().getColor(R.color.white)));
            return linePagerIndicator;
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.FeaturedContainerFragment$c */
    /* loaded from: classes.dex */
    public class C0751c extends ColorDrawable {
        public C0751c() {
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return UIUtil.m8988a((Context) Objects.requireNonNull(FeaturedContainerFragment.this.getContext()), 20.0d);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m20483c(View view) {
        SearchActivity.m20900a(getContext());
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onRefreshFeaturedVideoEvent(RefreshFeaturedVideoEvent refreshFeaturedVideoEvent) {
        try {
            if (this.f1155c.getCurrentItem() == 0) {
                EventBus.m309d().m320a(new RefreshFeaturedVideoListEvent(2));
            } else {
                EventBus.m309d().m320a(new RefreshFeaturedVideoListEvent(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_featured_container;
    }

    /* renamed from: t */
    public final void m20482t() {
        this.f1156d = new ArrayList();
        this.f1156d.add(CustomWordUtil.m9463a((int) R.string.follow));
        this.f1156d.add(CustomWordUtil.m9463a((int) R.string.featured));
        ArrayList arrayList = new ArrayList();
        arrayList.add(FeaturedVideoFragment.m20472b(2));
        arrayList.add(FeaturedVideoFragment.m20472b(1));
        this.f1155c.setAdapter(new CommonPagerAdapter(getChildFragmentManager(), arrayList));
        this.f1155c.addOnPageChangeListener(new C0749a(this));
    }

    /* renamed from: v */
    public final void m20481v() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new C0750b());
            this.f1154b.setNavigator(commonNavigator);
            LinearLayout titleContainer = commonNavigator.getTitleContainer();
            titleContainer.setShowDividers(2);
            titleContainer.setDividerDrawable(new C0751c());
            ViewPagerHelper.m8992a(this.f1154b, this.f1155c);
            this.f1155c.setCurrentItem(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: a */
    public void mo20157a(View view) {
        m20485b(view);
        m20482t();
        m20481v();
        EventBus.m309d().m310c(this);
    }

    /* renamed from: b */
    public final void m20485b(View view) {
        this.f1154b = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f1155c = (MyViewPager) view.findViewById(R.id.viewPager);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f1154b.getLayoutParams();
        layoutParams.topMargin = ScreenUtil.m9201c(getContext());
        this.f1154b.setLayoutParams(layoutParams);
        this.f1157e = (FrameLayout) view.findViewById(R.id.layout_search);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f1157e.getLayoutParams();
        layoutParams2.topMargin = ScreenUtil.m9201c(getContext());
        this.f1157e.setLayoutParams(layoutParams2);
        this.f1157e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FeaturedContainerFragment.this.m20483c(view2);
            }
        });
    }
}
