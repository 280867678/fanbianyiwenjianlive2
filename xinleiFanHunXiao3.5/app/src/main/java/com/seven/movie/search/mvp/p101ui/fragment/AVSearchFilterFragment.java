package com.seven.movie.search.mvp.p101ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.BaseFilterFragment;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonres.utils.MovieDataHelper;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.search.C5441R;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract;
import com.seven.movie.search.mvp.presenter.AVSearchFilterPresenter;
import com.seven.movie.search.p100di.component.DaggerAVSearchFilterComponent;
import java.util.List;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.AVSearchFilterFragment */
/* loaded from: classes3.dex */
public class AVSearchFilterFragment extends BaseFilterFragment<AVSearchFilterPresenter> implements AVSearchFilterContract.View {
    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.search.mvp.contract.AVSearchFilterContract.View
    public void setTitle(String str) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useLoadingView() {
        return false;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerAVSearchFilterComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5441R.C5448layout.fragment_a_v_search_filter, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.BaseFilterFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.common.base.BaseFilterFragment
    protected void setSearchInfo(int i, int i2, String str) {
        ((AVSearchFilterPresenter) this.mPresenter).searchOnClick(i, i2, str);
    }

    @Override // com.seven.movie.search.mvp.contract.AVSearchFilterContract.View
    public void showTypeError(boolean z) {
        showErrorView();
    }

    @Override // com.seven.movie.search.mvp.contract.AVSearchFilterContract.View
    public void setData(List<PVideoPage> list) {
        this.rvList.setData(((AVSearchFilterPresenter) this.mPresenter).getPvideoPage(MovieDataHelper.getInstance().getMovieDatas(list)), list.size());
    }

    @Override // com.seven.movie.search.mvp.contract.AVSearchFilterContract.View
    public void setMoreData(List<PVideoPage> list) {
        this.rvList.setMoreData(((AVSearchFilterPresenter) this.mPresenter).getPvideoPage(MovieDataHelper.getInstance().getMovieDatas(list)), list.size());
    }

    @Override // com.seven.movie.search.mvp.contract.AVSearchFilterContract.View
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
        ((AVSearchFilterPresenter) this.mPresenter).setClassificationValue(list);
        onRefreshData();
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onRefreshData() {
        ((AVSearchFilterPresenter) this.mPresenter).refreshData(true, true);
    }

    @Override // com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener
    public void onLoadMoreData() {
        ((AVSearchFilterPresenter) this.mPresenter).refreshData(false, false);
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
