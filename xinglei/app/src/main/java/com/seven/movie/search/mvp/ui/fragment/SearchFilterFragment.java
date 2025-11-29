package com.seven.movie.search.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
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
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerSearchFilterComponent;
import com.seven.movie.search.mvp.contract.SearchFilterContract;
import com.seven.movie.search.mvp.presenter.SearchFilterPresenter;
import java.util.ArrayList;
import java.util.List;

@Route(path = RouterHub.SEARCH_FILTER)
/* loaded from: classes4.dex */
public class SearchFilterFragment extends HLWBaseFragment<SearchFilterPresenter> implements SearchFilterContract.View {
    private HistoryFragmentAdapter mHistoryFragmentAdapter;
    SmartTabLayout stlFilter;
    ViewPager vpFilter;
    private List<Fragment> mFragmentList = new ArrayList();
    private int[] pmTypes = {21, 22, 23, 24};
    private int[] hlwTypes = {1, 2, 3, 4};

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useLoadingView() {
        return false;
    }

    public static SearchFilterFragment newInstance() {
        SearchFilterFragment searchFilterFragment = new SearchFilterFragment();
        searchFilterFragment.setArguments(new Bundle());
        return searchFilterFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSearchFilterComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_search_filter, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.stlFilter = (SmartTabLayout) findViewById(R.id.stl_filter_1);
        this.vpFilter = (ViewPager) findViewById(R.id.vp_filter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.isLine(false);
        this.mTitleBarView.hasBackAndTitle(StringUtils.getString(R.string.search_filter));
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchFilterContract.View
    public void showPMFragment() {
        for (int i = 0; i < this.pmTypes.length; i++) {
            AVSearchFilterFragment aVSearchFilterFragment = new AVSearchFilterFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", this.pmTypes[i]);
            aVSearchFilterFragment.setArguments(bundle);
            this.mFragmentList.add(aVSearchFilterFragment);
        }
        initTab(getResources().getStringArray(R.array.filter_moive_type));
    }

    @Override // com.seven.movie.search.mvp.contract.SearchFilterContract.View
    public void showHLWFragment() {
        for (int i = 0; i < this.hlwTypes.length; i++) {
            AVSearchFilterFragment aVSearchFilterFragment = new AVSearchFilterFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", this.hlwTypes[i]);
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
        for (int i = 0; i < this.hlwTypes.length; i++) {
            if (((SearchFilterPresenter) this.mPresenter).getType() == this.hlwTypes[i]) {
                this.vpFilter.setCurrentItem(i);
                return;
            }
        }
    }
}
