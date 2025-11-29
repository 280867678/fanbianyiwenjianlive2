package com.one.cucumber.p292ui.video;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.TagBean;
import com.one.cucumber.main.SlidingTabLayout;
import com.one.cucumber.p292ui.main.ShortVideoListByTagFragment;
import com.one.cucumber.video.model.TagType;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.video.ShortVideoTagSearchFragment */
/* loaded from: classes4.dex */
public class ShortVideoTagSearchFragment extends BaseFragment {

    /* renamed from: a */
    private static final String f35224a = "tag_bean";

    /* renamed from: b */
    private CustomScrollViewPager f35225b;

    /* renamed from: d */
    private SlidingTabLayout f35227d;

    /* renamed from: e */
    private View f35228e;

    /* renamed from: g */
    private TagBean f35230g;

    /* renamed from: c */
    private final List<Fragment> f35226c = new ArrayList();

    /* renamed from: f */
    private final String[] f35229f = {"最新", "最热"};

    /* renamed from: a */
    public static ShortVideoTagSearchFragment m37309a(TagBean tagBean) {
        ShortVideoTagSearchFragment shortVideoTagSearchFragment = new ShortVideoTagSearchFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(f35224a, tagBean);
        shortVideoTagSearchFragment.setArguments(bundle);
        return shortVideoTagSearchFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        this.isLazyLoad = false;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m37310a(getActivity());
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initExtras() {
        super.initExtras();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f35230g = (TagBean) arguments.getParcelable(f35224a);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_short_video_tag_search;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35228e = findViewById(C8607R.C8610id.fake_status_bar);
        this.f35227d = (SlidingTabLayout) findViewById(C8607R.C8610id.sliding_tab_layout);
        this.f35225b = (CustomScrollViewPager) findViewById(C8607R.C8610id.custom_scroll_view_pager);
        findViewById(C8607R.C8610id.iv_back).setOnClickListener(this);
        initView();
    }

    /* renamed from: a */
    private void m37310a(Context context) {
        if (context != null) {
            int statusBarHeight = CommonUtil.getStatusBarHeight(context);
            ViewGroup.LayoutParams layoutParams = this.f35228e.getLayoutParams();
            layoutParams.height = statusBarHeight;
            this.f35228e.setLayoutParams(layoutParams);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f35226c.add(ShortVideoListByTagFragment.m39283a(TagType.LATEST, this.f35230g));
        this.f35226c.add(ShortVideoListByTagFragment.m39283a(TagType.MOST_HOT, this.f35230g));
        this.f35225b.setOffscreenPageLimit(this.f35226c.size());
        this.f35225b.setAdapter(new C10386a(getChildFragmentManager()));
        this.f35227d.setViewPager(this.f35225b);
        this.f35225b.setCurrentItem(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.ui.video.ShortVideoTagSearchFragment$a */
    /* loaded from: classes4.dex */
    public class C10386a extends FragmentPagerAdapter {
        public C10386a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return ShortVideoTagSearchFragment.this.f35226c.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return ShortVideoTagSearchFragment.this.f35229f[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) ShortVideoTagSearchFragment.this.f35226c.get(i);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        if (view.getId() == C8607R.C8610id.iv_back && getActivity() != null) {
            getActivity().finish();
        }
    }
}
