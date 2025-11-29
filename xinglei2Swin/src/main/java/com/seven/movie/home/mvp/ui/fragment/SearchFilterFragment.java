package com.seven.movie.home.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.common.use.util.StringUtils;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.BaseFilterFragment;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonres.utils.MovieDataHelper;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.home.R;
import com.seven.movie.home.di.component.DaggerSearchFilterComponent;
import com.seven.movie.home.mvp.contract.SearchFilterContract$View;
import com.seven.movie.home.mvp.presenter.SearchFilterPresenter;
import java.util.List;

public class SearchFilterFragment extends BaseFilterFragment<SearchFilterPresenter> implements SearchFilterContract$View {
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

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_search_filter_xx, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(StringUtils.getString(R.string.search_filter));
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void setSearchInfo(int i, int i2, String str) {
        ((SearchFilterPresenter) this.mPresenter).searchOnClick(i, i2, str);
    }

    public void showTypeError(boolean z) {
        showErrorView();
    }

    public void setTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }

    public void setData(List<PVideoPage> list) {
        this.rvList.setData(MovieDataHelper.getInstance().getMovieDatas(list), list.size());
    }

    public void setMoreData(List<PVideoPage> list) {
        this.rvList.setMoreData(MovieDataHelper.getInstance().getMovieDatas(list), list.size());
    }

    public MyRecyclerView getRecyclerView() {
        return this.rvList;
    }

    public void showLoadingView() {
        this.rvList.showEmptyView(1);
    }

    public void showEmptyView() {
        this.rvList.showEmptyView(2);
    }

    public void showErrorView() {
        this.rvList.showEmptyView(3);
    }

    public void setClassificationValue(List<SearchTypep> list) {
        ((SearchFilterPresenter) this.mPresenter).setClassificationValue(list);
        onRefreshData();
    }

    public void onRefreshData() {
        ((SearchFilterPresenter) this.mPresenter).refreshData(true, true);
    }

    public void onLoadMoreData() {
        ((SearchFilterPresenter) this.mPresenter).refreshData(false, false);
    }

    public void onRefreshNoData() {
        onRefreshData();
    }

    public void onRefreshErrorData() {
        onRefreshData();
    }
}
