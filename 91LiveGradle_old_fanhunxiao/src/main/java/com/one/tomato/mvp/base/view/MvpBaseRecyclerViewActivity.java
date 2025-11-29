package com.one.tomato.mvp.base.view;

import android.support.p005v7.widget.RecyclerView;
import android.support.p005v7.widget.SimpleItemAnimator;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.thirdpart.recyclerview.BaseLinearLayoutManager;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.widget.EmptyViewLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;

/* compiled from: MvpBaseRecyclerViewActivity.kt */
public abstract class MvpBaseRecyclerViewActivity<V extends IBaseView, P extends MvpBasePresenter<V>, ADAPTER extends BaseRecyclerViewAdapter<DATA>, DATA> extends MvpBaseActivity<V, P> {
    private final int GET_LIST_LOAD = 2;
    private final int GET_LIST_REFRESH = 1;
    private ADAPTER adapter;
    private final EmptyViewLayout.ButtonClickListener emptyOnClick = new MvpBaseRecyclerViewActivity$emptyOnClick$1(this);
    private final BaseQuickAdapter.RequestLoadMoreListener onLodeMore = new MvpBaseRecyclerViewActivity$onLodeMore$1(this);
    private int pageNo = 1;
    private int pageSize = 10;
    private RecyclerView recyclerView;
    private SmartRefreshLayout refreshLayout;
    private int state = this.GET_LIST_REFRESH;

    public abstract ADAPTER createAdapter();

    /* access modifiers changed from: protected */
    public abstract void loadMore();

    /* access modifiers changed from: protected */
    public abstract void onEmptyRefresh(View view, int i);

    /* access modifiers changed from: protected */
    public abstract void refresh();

    public final int getGET_LIST_REFRESH() {
        return this.GET_LIST_REFRESH;
    }

    public final int getGET_LIST_LOAD() {
        return this.GET_LIST_LOAD;
    }

    /* access modifiers changed from: protected */
    public final int getPageNo() {
        return this.pageNo;
    }

    /* access modifiers changed from: protected */
    public final void setPageNo(int i) {
        this.pageNo = i;
    }

    /* access modifiers changed from: protected */
    public final int getPageSize() {
        return this.pageSize;
    }

    /* access modifiers changed from: protected */
    public final SmartRefreshLayout getRefreshLayout() {
        return this.refreshLayout;
    }

    /* access modifiers changed from: protected */
    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    /* access modifiers changed from: protected */
    public final ADAPTER getAdapter() {
        return this.adapter;
    }

    /* access modifiers changed from: protected */
    public final int getState() {
        return this.state;
    }

    /* access modifiers changed from: protected */
    public final void setState(int i) {
        this.state = i;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        initRefreshLayout();
        initRecyclerView();
        initAdapter();
    }

    /* access modifiers changed from: protected */
    public void initRefreshLayout() {
        this.refreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.setEnableRefresh(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.refreshLayout;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.setEnableLoadMore(false);
        }
        SmartRefreshLayout smartRefreshLayout3 = this.refreshLayout;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.setEnableAutoLoadMore(false);
        }
        SmartRefreshLayout smartRefreshLayout4 = this.refreshLayout;
        if (smartRefreshLayout4 != null) {
            smartRefreshLayout4.setOnRefreshLoadMoreListener(new MvpBaseRecyclerViewActivity$initRefreshLayout$1(this));
        }
    }

    /* access modifiers changed from: protected */
    public void initRecyclerView() {
        this.recyclerView = (RecyclerView) findViewById(R.id.recyclerView);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        RecyclerView recyclerView3 = this.recyclerView;
        RecyclerView.ItemAnimator itemAnimator = recyclerView3 != null ? recyclerView3.getItemAnimator() : null;
        if (itemAnimator != null) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            configLinearLayoutVerticalManager(this.recyclerView);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.support.v7.widget.SimpleItemAnimator");
    }

    /* access modifiers changed from: protected */
    public void initAdapter() {
        EmptyViewLayout emptyViewLayout;
        this.adapter = createAdapter();
        ADAPTER adapter2 = this.adapter;
        if (adapter2 != null) {
            adapter2.setOnLoadMoreListener(this.onLodeMore, this.recyclerView);
        }
        ADAPTER adapter3 = this.adapter;
        if (!(adapter3 == null || (emptyViewLayout = adapter3.getEmptyViewLayout()) == null)) {
            emptyViewLayout.setButtonClickListener(this.emptyOnClick);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
    }

    /* access modifiers changed from: protected */
    public void updateData(int i, ArrayList<DATA> arrayList) {
        ADAPTER adapter2;
        if (arrayList == null || arrayList.isEmpty()) {
            if (i == this.GET_LIST_REFRESH) {
                SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.finishRefresh();
                }
                ADAPTER adapter3 = this.adapter;
                if (adapter3 != null) {
                    adapter3.setEmptyViewState(2, this.refreshLayout);
                }
            }
            if (i == this.GET_LIST_LOAD && (adapter2 = this.adapter) != null) {
                adapter2.loadMoreEnd();
                return;
            }
            return;
        }
        boolean z = true;
        if (i == this.GET_LIST_REFRESH) {
            SmartRefreshLayout smartRefreshLayout2 = this.refreshLayout;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.finishRefresh();
            }
            this.pageNo = 2;
            ADAPTER adapter4 = this.adapter;
            if (adapter4 != null) {
                adapter4.setNewData(arrayList);
            }
        } else {
            this.pageNo++;
            ADAPTER adapter5 = this.adapter;
            if (adapter5 != null) {
                adapter5.addData(arrayList);
            }
        }
        if (arrayList.size() < this.pageSize) {
            z = false;
        }
        if (z) {
            ADAPTER adapter6 = this.adapter;
            if (adapter6 != null) {
                adapter6.loadMoreComplete();
                return;
            }
            return;
        }
        ADAPTER adapter7 = this.adapter;
        if (adapter7 != null) {
            adapter7.loadMoreEnd();
        }
    }

    /* access modifiers changed from: protected */
    public void updateDataFail() {
        List data;
        ADAPTER adapter2;
        if (this.state == this.GET_LIST_REFRESH) {
            SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.finishRefresh();
            }
            ADAPTER adapter3 = this.adapter;
            if (adapter3 != null) {
                adapter3.setEmptyViewState(1, this.refreshLayout);
            }
        } else {
            ADAPTER adapter4 = this.adapter;
            if (adapter4 != null) {
                adapter4.loadMoreFail();
            }
        }
        ADAPTER adapter5 = this.adapter;
        if (adapter5 != null && (data = adapter5.getData()) != null && data.size() == 0 && (adapter2 = this.adapter) != null) {
            adapter2.setEmptyViewState(1, this.refreshLayout);
        }
    }

    /* access modifiers changed from: protected */
    public final void configLinearLayoutVerticalManager(RecyclerView recyclerView2) {
        BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(this, 1, false);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(baseLinearLayoutManager);
        }
    }
}
