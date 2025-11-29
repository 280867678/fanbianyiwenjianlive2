package com.one.cucumber.p292ui.main;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import android.os.Bundle;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.main.RankActivity;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.SlidingTabLayout;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.main.RankFragment */
/* loaded from: classes4.dex */
public class RankFragment extends BaseFragment {

    /* renamed from: d */
    private static String f32624d = "show_back";

    /* renamed from: a */
    SlidingTabLayout f32625a;

    /* renamed from: b */
    ViewPager f32626b;

    /* renamed from: c */
    ArrayList<CommonRankFragment> f32627c;

    /* renamed from: e */
    private boolean f32628e;

    /* renamed from: f */
    private String[] f32629f = new String[6];

    /* renamed from: g */
    private int[] f32630g = {C8607R.C8609drawable.ranked_watchvideo_img, C8607R.C8609drawable.ranked_search_img, C8607R.C8609drawable.ranked_newvideo_img};

    /* renamed from: h */
    private ImageView f32631h;

    /* renamed from: a */
    public static RankFragment m39324a(boolean z) {
        RankFragment rankFragment = new RankFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(f32624d, z);
        rankFragment.setArguments(bundle);
        return rankFragment;
    }

    /* renamed from: a */
    public static RankFragment m39326a() {
        return new RankFragment();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getArguments() != null) {
            this.f32628e = getArguments().getBoolean(f32624d, true);
        }
        this.f32631h.setVisibility(this.f32628e ? 0 : 8);
        initView();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    @SuppressLint({"ClickableViewAccessibility"})
    public void initView() {
        this.f32629f[0] = getString(C8607R.string.rank_movie);
        this.f32629f[1] = getString(C8607R.string.rank_trending);
        if (!C10680c.m36258z()) {
            this.f32629f[2] = getString(C8607R.string.rank_actress);
        }
        this.f32625a.setData(this.f32629f, this.f32630g);
        this.f32625a.setupWithViewPager(this.f32626b);
        m39323b();
        this.f32627c = new ArrayList<>();
        this.f32627c.add(CommonRankFragment.m39649a(1));
        this.f32627c.add(CommonRankFragment.m39649a(5));
        if (!C10680c.m36258z()) {
            this.f32627c.add(CommonRankFragment.m39649a(6));
        }
        this.f32626b.setAdapter(new FragmentPagerAdapter(getChildFragmentManager()) { // from class: com.one.cucumber.ui.main.RankFragment.1
            @Override // android.support.p019v4.app.FragmentPagerAdapter
            public Fragment getItem(int i) {
                return RankFragment.this.f32627c.get(i);
            }

            @Override // android.support.p019v4.view.PagerAdapter
            public int getCount() {
                return RankFragment.this.f32627c.size();
            }
        });
        this.f32626b.setOffscreenPageLimit(0);
        this.f32626b.setOnTouchListener($$Lambda$RankFragment$EdISTsfZ8n0htxDVWQszQZ_hXw.INSTANCE);
        this.f32626b.post(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$RankFragment$jMGwhELbD-vqw45Z78qMj5erZ8E
            @Override // java.lang.Runnable
            public final void run() {
                RankFragment.this.m39322c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m39325a(View view, MotionEvent motionEvent) {
        PointF pointF = new PointF();
        PointF pointF2 = new PointF();
        int action = motionEvent.getAction();
        if (action == 0 || action == 2 || action == 1) {
            ((ViewGroup) view).requestDisallowInterceptTouchEvent(true);
            if (pointF.x != pointF2.x || pointF.y == pointF2.y) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m39322c() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt(RankActivity.f30436a, 0);
            int i2 = 1;
            if (i != 5) {
                i2 = 0;
            }
            if (i == 6) {
                i2 = 2;
            }
            if (i == 7) {
                i2 = 3;
            }
            if (i == 8) {
                i2 = 4;
            }
            this.f32626b.setCurrentItem(i2, false);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_rank;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32625a = (SlidingTabLayout) findViewById(C8607R.C8610id.tablayout);
        this.f32626b = (ViewPager) findViewById(C8607R.C8610id.viewpager);
        this.f32631h = (ImageView) findViewById(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.iv_back);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C8607R.C8610id.iv_back) {
            getActivity().finish();
        }
    }

    /* renamed from: b */
    private void m39323b() {
        this.f32626b.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.ui.main.RankFragment.2
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                RankFragment.this.f32627c.get(i).m39651a();
            }
        });
    }
}
