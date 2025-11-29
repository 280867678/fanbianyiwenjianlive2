package com.seven.movie.home.mvp.p080ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.BaseFilterFragment;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonres.utils.MovieDataHelper;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.home.C4540R;
import com.seven.movie.home.mvp.contract.SearchFilterContract;
import com.seven.movie.home.mvp.presenter.SearchFilterPresenter;
import com.seven.movie.home.p079di.component.DaggerSearchFilterComponent;
import java.util.List;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.SearchFilterFragment */
/* loaded from: classes12.dex */
public class SearchFilterFragment extends BaseFilterFragment<SearchFilterPresenter> implements SearchFilterContract.View {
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
        return layoutInflater.inflate(C4540R.C4547layout.fragment_search_filter_xx, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.BaseFilterFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(StringUtils.getString(C4540R.string.search_filter));
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.BaseFilterFragment
    public void setSearchInfo(int i, int i2, String str) {
        ((SearchFilterPresenter) this.mPresenter).searchOnClick(i, i2, str);
    }

    @Override // com.seven.movie.home.mvp.contract.SearchFilterContract.View
    public void showTypeError(boolean z) {
        showErrorView();
    }

    @Override // com.seven.movie.home.mvp.contract.SearchFilterContract.View
    public void setTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }

    @Override // com.seven.movie.home.mvp.contract.SearchFilterContract.View
    public void setData(List<PVideoPage> list) {
        this.rvList.setData(MovieDataHelper.getInstance().getMovieDatas(list), list.size());
    }

    @Override // com.seven.movie.home.mvp.contract.SearchFilterContract.View
    public void setMoreData(List<PVideoPage> list) {
        this.rvList.setMoreData(MovieDataHelper.getInstance().getMovieDatas(list), list.size());
    }

    @Override // com.seven.movie.home.mvp.contract.SearchFilterContract.View
    public MyRecyclerView getRecyclerView() {
        return this.rvList;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.rvList.showEmptyView(1);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showEmptyView() {
        this.rvList.showEmptyView(2);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void showErrorView() {
        this.rvList.showEmptyView(3);
    }

    @Override // com.seven.movie.common.base.BaseFilterFragment
    public void setClassificationValue(List<SearchTypep> list) {
        ((SearchFilterPresenter) this.mPresenter).setClassificationValue(list);
        onRefreshData();
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onRefreshData() {
        ((SearchFilterPresenter) this.mPresenter).refreshData(true, true);
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onLoadMoreData() {
        ((SearchFilterPresenter) this.mPresenter).refreshData(false, false);
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onRefreshNoData() {
        onRefreshData();
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onRefreshErrorData() {
        onRefreshData();
    }
}
