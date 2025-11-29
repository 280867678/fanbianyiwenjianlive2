package com.seven.movie.common.base;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.mvp.IPagePresenter;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;

/* loaded from: classes.dex */
public abstract class HLWBasePageActivity<P extends IPagePresenter> extends HLWBaseActivity<P> implements IPageView, OnRefreshLoadMoreListener {
    private boolean isDisplayRefreshEffect = false;
    protected BaseQuickAdapter mAdapter;
    protected PullToRefreshRecyclerView ptrRecyclerView;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.ptrRecyclerView = (PullToRefreshRecyclerView) findViewById(C3954R.C3959id.ptr_recycler_view);
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void finishPullToRefresh(int i) {
        this.ptrRecyclerView.doRefresh(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initRecyclerView() {
        this.ptrRecyclerView.configRecyclerView(new LinearLayoutManager(getBaseContext()));
    }

    @Override // com.seven.movie.common.mvp.IPageView
    public void setAdapter(BaseQuickAdapter baseQuickAdapter) {
        this.mAdapter = baseQuickAdapter;
        this.ptrRecyclerView.setAdapter(baseQuickAdapter);
        initRecyclerView();
        this.ptrRecyclerView.setOnRefreshLoadMoreListener(this);
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        ((IPagePresenter) this.mPresenter).onLoadMore();
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
    public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        if (this.isDisplayRefreshEffect) {
            finishPullToRefresh(2);
        } else {
            ((IPagePresenter) this.mPresenter).onRefresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onLoadRetry() {
        super.onLoadRetry();
        ((IPagePresenter) this.mPresenter).loadFirstData();
    }

    public void setDisplayRefreshEffect(boolean z) {
        this.isDisplayRefreshEffect = z;
    }
}
