package com.lingrui.app.ui.fragment;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.google.android.material.tabs.TabLayout;
import com.lingrui.app.adapter.TabPageAdapter;
import com.lingrui.app.base.LazyBaseFragment;
import com.lingrui.app.ui.fragment.found.FoundMovieFragment;
import com.shuiqiuyingshi.pvod.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public class FoundFragment extends LazyBaseFragment {
    private boolean isPrepared;
    private boolean mHasLoadedOnce;
    private final List<Fragment> tabFragments = new ArrayList();
    private List<String> tabTitles = new ArrayList();
    @BindView(R.id.tl_found_tab)
    TabLayout tlTab;
    private Unbinder unbinder;
    @BindView(R.id.vp_found_content)
    ViewPager vpContent;

    private void initEvent() {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        initView();
        this.isPrepared = true;
        initData();
        ViewGroup viewGroup2 = (ViewGroup) this.view.getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.view);
        }
        initEvent();
        return this.view;
    }

    @Override // com.lingrui.app.base.LazyBaseFragment
    public View initView() {
        this.view = View.inflate(getActivity(), R.layout.fragment_found, null);
        this.unbinder = ButterKnife.bind(this, this.view);
        return null;
    }

    @Override // com.lingrui.app.base.LazyBaseFragment
    public void initData() {
        List<String> list = this.tabTitles;
        if (list != null && list.size() > 0) {
            setTab();
        } else if (!this.isPrepared || !this.isVisible || this.mHasLoadedOnce) {
        } else {
            this.tabFragments.add(new FoundMovieFragment("movie"));
            this.tabFragments.add(new FoundMovieFragment("teleplay"));
            this.tabTitles.add("电影榜");
            this.tabTitles.add("电视剧榜");
            setTab();
        }
    }

    private void setTab() {
        TabPageAdapter tabPageAdapter = new TabPageAdapter(getFragmentManager(), this.tabFragments);
        this.vpContent.setAdapter(tabPageAdapter);
        this.tlTab.setTabMode(0);
        this.tlTab.setupWithViewPager(this.vpContent);
        for (int i = 0; i < tabPageAdapter.getCount(); i++) {
            TabLayout.Tab tabAt = this.tlTab.getTabAt(i);
            Objects.requireNonNull(tabAt);
            tabAt.setCustomView(R.layout.tab_top_item);
            View customView = tabAt.getCustomView();
            Objects.requireNonNull(customView);
            TextView textView = (TextView) customView.findViewById(R.id.tv_name);
            if (i == 0) {
                View customView2 = tabAt.getCustomView();
                Objects.requireNonNull(customView2);
                customView2.findViewById(R.id.indicator).setVisibility(0);
                textView.setTypeface(Typeface.defaultFromStyle(1));
            }
            textView.setText(this.tabTitles.get(i));
        }
        this.tlTab.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.lingrui.app.ui.fragment.FoundFragment.1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getCustomView() != null) {
                    View customView3 = tab.getCustomView();
                    Objects.requireNonNull(customView3);
                    customView3.findViewById(R.id.indicator).setVisibility(0);
                    View customView4 = tab.getCustomView();
                    Objects.requireNonNull(customView4);
                    ((TextView) customView4.findViewById(R.id.tv_name)).setTypeface(Typeface.defaultFromStyle(1));
                    FoundFragment.this.vpContent.setCurrentItem(tab.getPosition());
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                View customView3 = tab.getCustomView();
                Objects.requireNonNull(customView3);
                customView3.findViewById(R.id.indicator).setVisibility(4);
                View customView4 = tab.getCustomView();
                Objects.requireNonNull(customView4);
                ((TextView) customView4.findViewById(R.id.tv_name)).setTypeface(Typeface.defaultFromStyle(0));
            }
        });
    }

    @Override // com.lingrui.app.base.LazyBaseFragment
    protected void lazyLoad() {
        initData();
    }
}
