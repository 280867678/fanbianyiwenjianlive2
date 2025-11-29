package com.one.cucumber.p292ui.search;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentStatePagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.widget.FixTabLayout;
import java.util.ArrayList;
import org.xutils.common.util.DensityUtil;

/* renamed from: com.one.cucumber.ui.search.SearchResultFragment */
/* loaded from: classes4.dex */
public class SearchResultFragment extends BaseFragment {

    /* renamed from: a */
    private FixTabLayout f33999a;

    /* renamed from: b */
    private ViewPager f34000b;

    /* renamed from: c */
    private FragmentStatePagerAdapter f34001c;

    /* renamed from: d */
    private ArrayList<Fragment> f34002d;

    /* renamed from: e */
    private ArrayList<String> f34003e;

    /* renamed from: f */
    private String f34004f;

    /* renamed from: g */
    private ArrayList<LabelSearch.SubclassBean> f34005g;

    /* renamed from: h */
    private boolean f34006h;

    /* renamed from: a */
    public static SearchResultFragment m38120a() {
        return new SearchResultFragment();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f34002d = new ArrayList<>();
        this.f34003e = new ArrayList<>();
        initView();
    }

    /* renamed from: a */
    public void m38118a(String str) {
        this.f34004f = str;
        this.f34005g = null;
        this.root.post(new $$Lambda$SearchResultFragment$UdP2iiPBgbPnIJjtKXNMM062vhQ(this));
    }

    /* renamed from: a */
    public void m38117a(ArrayList<LabelSearch.SubclassBean> arrayList) {
        this.f34005g = arrayList;
        this.f34004f = null;
        this.root.post(new $$Lambda$SearchResultFragment$UdP2iiPBgbPnIJjtKXNMM062vhQ(this));
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        this.f34001c = new FragmentStatePagerAdapter(getChildFragmentManager()) { // from class: com.one.cucumber.ui.search.SearchResultFragment.1
            @Override // android.support.p019v4.view.PagerAdapter
            public int getItemPosition(@AbstractC0208af Object obj) {
                return -2;
            }

            {
                SearchResultFragment.this = this;
            }

            @Override // android.support.p019v4.app.FragmentStatePagerAdapter
            public Fragment getItem(int i) {
                return (Fragment) SearchResultFragment.this.f34002d.get(i);
            }

            @Override // android.support.p019v4.view.PagerAdapter
            public int getCount() {
                return SearchResultFragment.this.f34002d.size();
            }

            @Override // android.support.p019v4.view.PagerAdapter
            @AbstractC0209ag
            public CharSequence getPageTitle(int i) {
                return (CharSequence) SearchResultFragment.this.f34003e.get(i);
            }
        };
        this.f34000b.setAdapter(this.f34001c);
        this.f33999a.setupWithViewPager(this.f34000b);
        this.f33999a.setTabMode(1);
        this.f33999a.setSelectedTabIndicatorWidth(DensityUtil.dip2px(20.0f));
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_search_result;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f33999a = (FixTabLayout) findViewById(C8607R.C8610id.tabLayout);
        this.f34000b = (ViewPager) findViewById(C8607R.C8610id.viewPager);
    }

    /* renamed from: b */
    public void m38116b() {
        this.f34003e.clear();
        this.f34002d.clear();
        this.f34003e.add("综合");
        this.f34003e.add("视频");
        this.f34003e.add("GIF");
        this.f34003e.add("短文");
        this.f34003e.add("图文");
        this.f34003e.add("用户");
        this.f34002d.add(SearchListFragment.m38143a(this.f34004f, this.f34005g, 0, false));
        this.f34002d.add(SearchListFragment.m38143a(this.f34004f, this.f34005g, 1, true));
        this.f34002d.add(SearchListFragment.m38143a(this.f34004f, this.f34005g, 2, true));
        this.f34002d.add(SearchListFragment.m38143a(this.f34004f, this.f34005g, 5, true));
        this.f34002d.add(SearchListFragment.m38143a(this.f34004f, this.f34005g, 3, true));
        this.f34002d.add(SearchListFragment.m38143a(this.f34004f, this.f34005g, 6, true));
        this.f34001c.notifyDataSetChanged();
        this.f34000b.setCurrentItem(0);
    }

    public void onEventMainThread(Message message) {
        if (message.what == 1002) {
            this.f34000b.setCurrentItem(6);
        }
    }
}
