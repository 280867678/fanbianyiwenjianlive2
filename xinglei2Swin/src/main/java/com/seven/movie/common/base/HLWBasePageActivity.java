package com.seven.movie.common.base;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.common.R;
import com.seven.movie.common.mvp.IPagePresenter;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;

public abstract class HLWBasePageActivity<P extends IPagePresenter> extends HLWBaseActivity<P> implements IPageView, OnRefreshLoadMoreListener {
    private boolean isDisplayRefreshEffect = false;
    protected BaseQuickAdapter mAdapter;
    protected PullToRefreshRecyclerView ptrRecyclerView;

    protected void initWidget() {
        super.initWidget();
        this.ptrRecyclerView = (PullToRefreshRecyclerView) findViewById(R.id.ptr_recycler_view);
    }

    public void finishPullToRefresh(int i) {
        this.ptrRecyclerView.doRefresh(i);
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new LinearLayoutManager(getBaseContext()));
    }

    public void setAdapter(BaseQuickAdapter baseQuickAdapter) {
        this.mAdapter = baseQuickAdapter;
        this.ptrRecyclerView.setAdapter(baseQuickAdapter);
        initRecyclerView();
        this.ptrRecyclerView.setOnRefreshLoadMoreListener(this);
    }

    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        ((IPagePresenter) this.mPresenter).onLoadMore();
    }

    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        if (this.isDisplayRefreshEffect != null) {
            finishPullToRefresh(2);
        } else {
            ((IPagePresenter) this.mPresenter).onRefresh();
        }
    }

    protected void onLoadRetry() {
        super.onLoadRetry();
        ((IPagePresenter) this.mPresenter).loadFirstData();
    }

    public void setDisplayRefreshEffect(boolean z) {
        this.isDisplayRefreshEffect = z;
    }
}
