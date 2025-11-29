package com.seven.movie.search.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.BaseFilterFragment;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonres.utils.MovieDataHelper;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerAVSearchFilterComponent;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract.View;
import com.seven.movie.search.mvp.presenter.AVSearchFilterPresenter;
import java.util.List;

public class AVSearchFilterFragment extends BaseFilterFragment<AVSearchFilterPresenter> implements View {
    public void setData(@Nullable Object obj) {
    }

    public void setTitle(String str) {
    }

    protected boolean useLoadingView() {
        return false;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerAVSearchFilterComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_a_v_search_filter, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void setSearchInfo(int i, int i2, String str) {
        ((AVSearchFilterPresenter) this.mPresenter).searchOnClick(i, i2, str);
    }

    public void showTypeError(boolean z) {
        showErrorView();
    }

    public void setData(List<PVideoPage> list) {
        this.rvList.setData(((AVSearchFilterPresenter) this.mPresenter).getPvideoPage(MovieDataHelper.getInstance().getMovieDatas(list)), list.size());
    }

    public void setMoreData(List<PVideoPage> list) {
        this.rvList.setMoreData(((AVSearchFilterPresenter) this.mPresenter).getPvideoPage(MovieDataHelper.getInstance().getMovieDatas(list)), list.size());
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
        ((AVSearchFilterPresenter) this.mPresenter).setClassificationValue(list);
        onRefreshData();
    }

    public void onRefreshData() {
        ((AVSearchFilterPresenter) this.mPresenter).refreshData(true, true);
    }

    public void onLoadMoreData() {
        ((AVSearchFilterPresenter) this.mPresenter).refreshData(false, false);
    }

    public void onRefreshNoData() {
        onRefreshData();
    }

    public void onRefreshErrorData() {
        onRefreshData();
    }
}
