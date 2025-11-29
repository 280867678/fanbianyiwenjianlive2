package com.one.cucumber.p292ui.main;

import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.app.hubert.guide.core.C3215b;
import com.app.hubert.guide.model.HighLight;
import com.flyco.tablayout.p170a.AbstractC5152b;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.event.JumpEvent;
import com.one.cucumber.main.SlidingTabLayout;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.square.tab.SquareRecommendFragment;
import com.one.cucumber.utils.C10617ac;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.DiscoverFragment */
/* loaded from: classes4.dex */
public class DiscoverFragment extends BaseFragment {

    /* renamed from: a */
    private ViewPager f32336a;

    /* renamed from: b */
    private SlidingTabLayout f32337b;

    /* renamed from: c */
    private String[] f32338c;

    /* renamed from: d */
    private List<Fragment> f32339d = new ArrayList();

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_discover;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32336a = (ViewPager) findViewById(C8607R.C8610id.viewPager);
        this.f32337b = (SlidingTabLayout) findViewById(C8607R.C8610id.st_tab);
        View findViewById = findViewById(C8607R.C8610id.fake_status_bar);
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        layoutParams.height = CommonUtil.getStatusBarHeight(getContext());
        findViewById.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        initView();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f32338c = new String[]{getString(C8607R.string.txt_square), getString(C8607R.string.txt_title_channel), getString(C8607R.string.txt_channel_av_star)};
        this.f32337b.setFocusable(true);
        this.f32337b.setFocusableInTouchMode(true);
        this.f32337b.requestFocus();
        this.f32339d.add(new SquareRecommendFragment());
        this.f32339d.add(new ZhuanlanFragment());
        this.f32339d.add(new AvStarFragment());
        this.f32336a.setAdapter(new C9670a(getChildFragmentManager()));
        this.f32337b.setViewPager(this.f32336a);
        this.f32336a.setOffscreenPageLimit(this.f32339d.size());
        this.f32336a.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.main.DiscoverFragment.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                C8932e.m41311a("发现", C9025c.C9066f.C9070d.f29941a, C9025c.C9066f.C9070d.f29942b, DiscoverFragment.this.f32338c[i]);
            }
        });
        this.f32337b.setOnTabSelectListener(new AbstractC5152b() { // from class: com.one.cucumber.ui.main.DiscoverFragment.2
            @Override // com.flyco.tablayout.p170a.AbstractC5152b
            /* renamed from: b */
            public void mo35516b(int i) {
            }

            @Override // com.flyco.tablayout.p170a.AbstractC5152b
            /* renamed from: a */
            public void mo35517a(int i) {
                C8932e.m41311a("发现", C9025c.C9066f.C9070d.f29941a, C9025c.C9066f.C9070d.f29942b, DiscoverFragment.this.f32338c[i]);
            }
        });
        C8932e.m41311a("发现", C9025c.C9066f.C9070d.f29941a, C9025c.C9066f.C9070d.f29942b, this.f32338c[0]);
        m39550a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.main.DiscoverFragment$a */
    /* loaded from: classes4.dex */
    public class C9670a extends FragmentPagerAdapter {
        public C9670a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return DiscoverFragment.this.f32339d.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return DiscoverFragment.this.f32338c[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) DiscoverFragment.this.f32339d.get(i);
        }
    }

    public void onEventMainThread(JumpEvent jumpEvent) {
        int i = jumpEvent.type;
        if (i == 1) {
            this.f32337b.setCurrentTab(0);
        } else if (i == 2) {
            this.f32337b.setCurrentTab(2);
        }
    }

    /* renamed from: a */
    private void m39550a() {
        C10617ac.m36692a(this, this.f32337b, C8607R.C8611layout.layout_guide_discover, 80, HighLight.Shape.ROUND_RECTANGLE, 100, new C10617ac.AbstractC10619a() { // from class: com.one.cucumber.ui.main.-$$Lambda$DiscoverFragment$MRS_xpejRFcAeYQQiPqE-sq0vyI
            @Override // com.one.cucumber.utils.C10617ac.AbstractC10619a
            public final void onInflated(View view, C3215b bVar) {
                DiscoverFragment.this.m39549a(view, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39549a(View view, C3215b bVar) {
        ((TextView) view.findViewById(C8607R.C8610id.tv_title)).setText(Html.fromHtml(getResources().getString(C8607R.string.txt_guide_discover)));
    }
}
