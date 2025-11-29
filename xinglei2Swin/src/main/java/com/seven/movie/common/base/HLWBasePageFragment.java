package com.seven.movie.common.base;

import androidx.annotation.NonNull;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.common.R;
import com.seven.movie.common.mvp.IPagePresenter;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.view.WrapContentLinearLayoutManager;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;
import java.util.List;

public abstract class HLWBasePageFragment<P extends IPagePresenter> extends HLWBaseFragment<P> implements IPageView, OnRefreshLoadMoreListener {
    protected BaseQuickAdapter mAdapter;
    protected PullToRefreshRecyclerView ptrRecyclerView;
    protected boolean sUserVisibleHint;

    protected boolean isUseDefaultRecycleView() {
        return true;
    }

    public void initWidget() {
        super.initWidget();
        if (isUseDefaultRecycleView()) {
            this.ptrRecyclerView = (PullToRefreshRecyclerView) findViewById(R.id.ptr_recycler_view);
        }
    }

    public void finishPullToRefresh(int i) {
        PullToRefreshRecyclerView pullToRefreshRecyclerView = this.ptrRecyclerView;
        if (pullToRefreshRecyclerView != null) {
            pullToRefreshRecyclerView.doRefresh(i);
        }
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new WrapContentLinearLayoutManager(getContext()));
    }

    public void setAdapter(BaseQuickAdapter baseQuickAdapter) {
        this.mAdapter = baseQuickAdapter;
        if (isUseDefaultRecycleView()) {
            this.ptrRecyclerView.setAdapter(baseQuickAdapter);
            this.ptrRecyclerView.setOnRefreshLoadMoreListener(this);
            initRecyclerView();
        }
    }

    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        ((IPagePresenter) this.mPresenter).onLoadMore();
    }

    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        ((IPagePresenter) this.mPresenter).onRefresh();
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        ((IPagePresenter) this.mPresenter).loadFirstData();
    }

    public int getItemCount() {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter == null) {
            return 0;
        }
        List data = baseQuickAdapter.getData();
        if (data == null) {
            return 0;
        }
        return data.size();
    }

    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.sUserVisibleHint = z;
    }
}
