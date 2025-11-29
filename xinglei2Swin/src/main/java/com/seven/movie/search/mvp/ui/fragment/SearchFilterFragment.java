package com.seven.movie.search.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerSearchFilterComponent;
import com.seven.movie.search.mvp.contract.SearchFilterContract.View;
import com.seven.movie.search.mvp.presenter.SearchFilterPresenter;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/search/SearchFilterFragment")
public class SearchFilterFragment extends HLWBaseFragment<SearchFilterPresenter> implements View {
    private int[] hlwTypes = new int[]{1, 2, 3, 4};
    private List<Fragment> mFragmentList = new ArrayList();
    private HistoryFragmentAdapter mHistoryFragmentAdapter;
    private int[] pmTypes = new int[]{21, 22, 23, 24};
    SmartTabLayout stlFilter;
    ViewPager vpFilter;

    protected boolean asActivity() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    protected boolean useLoadingView() {
        return false;
    }

    public static SearchFilterFragment newInstance() {
        Fragment searchFilterFragment = new SearchFilterFragment();
        searchFilterFragment.setArguments(new Bundle());
        return searchFilterFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSearchFilterComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_search_filter, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        this.stlFilter = (SmartTabLayout) findViewById(R.id.stl_filter_1);
        this.vpFilter = (ViewPager) findViewById(R.id.vp_filter);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.isLine(false);
        this.mTitleBarView.hasBackAndTitle(StringUtils.getString(R.string.search_filter));
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void showPMFragment() {
        for (int putInt : this.pmTypes) {
            Fragment aVSearchFilterFragment = new AVSearchFilterFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", putInt);
            aVSearchFilterFragment.setArguments(bundle);
            this.mFragmentList.add(aVSearchFilterFragment);
        }
        initTab(getResources().getStringArray(R.array.filter_moive_type));
    }

    public void showHLWFragment() {
        for (int putInt : this.hlwTypes) {
            Fragment aVSearchFilterFragment = new AVSearchFilterFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", putInt);
            aVSearchFilterFragment.setArguments(bundle);
            this.mFragmentList.add(aVSearchFilterFragment);
        }
        initTab(getResources().getStringArray(R.array.filter_av_type));
    }

    public void initTab(String[] strArr) {
        this.mHistoryFragmentAdapter = new HistoryFragmentAdapter(getChildFragmentManager(), this.mFragmentList, strArr);
        this.vpFilter.setAdapter(this.mHistoryFragmentAdapter);
        this.vpFilter.setOffscreenPageLimit(this.mFragmentList.size());
        this.stlFilter.setViewPager(this.vpFilter);
        for (strArr = null; strArr < this.hlwTypes.length; strArr++) {
            if (((SearchFilterPresenter) this.mPresenter).getType() == this.hlwTypes[strArr]) {
                this.vpFilter.setCurrentItem(strArr);
                return;
            }
        }
    }
}
