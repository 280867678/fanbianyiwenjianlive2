package com.seven.movie.common.base;

import androidx.annotation.NonNull;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.mvp.IPagePresenter;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.view.WrapContentLinearLayoutManager;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import java.util.List;

/* loaded from: classes.dex */
public abstract class HLWBasePageFragment<P extends IPagePresenter> extends HLWBaseFragment<P> implements IPageView, OnRefreshLoadMoreListener {
    protected BaseQuickAdapter mAdapter;
    protected PullToRefreshRecyclerView ptrRecyclerView;
    protected boolean sUserVisibleHint;

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isUseDefaultRecycleView() {
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        if (isUseDefaultRecycleView()) {
            this.ptrRecyclerView = (PullToRefreshRecyclerView) findViewById(C3954R.C3959id.ptr_recycler_view);
        }
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void finishPullToRefresh(int i) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.ptrRecyclerView;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.doRefresh(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new WrapContentLinearLayoutManager(getContext()));
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void setAdapter(BaseQuickAdapter baseQuickAdapter) {
        this.mAdapter = baseQuickAdapter;
        if (isUseDefaultRecycleView()) {
            this.ptrRecyclerView.setAdapter(baseQuickAdapter);
            this.ptrRecyclerView.setOnRefreshLoadMoreListener(this);
            initRecyclerView();
        }
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        ((IPagePresenter) this.mPresenter).onLoadMore();
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        ((IPagePresenter) this.mPresenter).onRefresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        ((IPagePresenter) this.mPresenter).loadFirstData();
    }

    public int getItemCount() {
        List data;
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter == null || (data = baseQuickAdapter.getData()) == null) {
            return 0;
        }
        return data.size();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.sUserVisibleHint = z;
    }
}
