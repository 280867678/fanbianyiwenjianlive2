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
import java.util.HashMap;
import java.util.List;

/* compiled from: MvpBaseRecyclerViewFragment.kt */
public abstract class MvpBaseRecyclerViewFragment<V extends IBaseView, P extends MvpBasePresenter<V>, ADAPTER extends BaseRecyclerViewAdapter<DATA>, DATA> extends MvpBaseFragment<V, P> {
    private final int GET_LIST_LOAD = 2;
    private final int GET_LIST_REFRESH = 1;
    private HashMap _$_findViewCache;
    private ADAPTER adapter;
    private final EmptyViewLayout.ButtonClickListener emptyOnClick = new MvpBaseRecyclerViewFragment$emptyOnClick$1(this);
    private final BaseQuickAdapter.RequestLoadMoreListener onLodeMore = new MvpBaseRecyclerViewFragment$onLodeMore$1(this);
    private int pageNo = 1;
    private int pageSize = 10;
    private RecyclerView recyclerView;
    private SmartRefreshLayout refreshLayout;
    private int state = this.GET_LIST_REFRESH;

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* access modifiers changed from: protected */
    public abstract ADAPTER createAdapter();

    public int getPreLoadNumber() {
        return 2;
    }

    /* access modifiers changed from: protected */
    public abstract void loadMore();

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* access modifiers changed from: protected */
    public abstract void onEmptyRefresh(View view, int i);

    /* access modifiers changed from: protected */
    public abstract void refresh();

    /* access modifiers changed from: protected */
    public final int getGET_LIST_REFRESH() {
        return this.GET_LIST_REFRESH;
    }

    /* access modifiers changed from: protected */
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
    public int getPageSize() {
        return this.pageSize;
    }

    /* access modifiers changed from: protected */
    public final SmartRefreshLayout getRefreshLayout() {
        return this.refreshLayout;
    }

    /* access modifiers changed from: protected */
    public RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    /* access modifiers changed from: protected */
    public void setRecyclerView(RecyclerView recyclerView2) {
        this.recyclerView = recyclerView2;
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        initRefreshLayout();
        initRecyclerView();
        initAdapter();
    }

    /* access modifiers changed from: protected */
    public final void initRefreshLayout() {
        View layoutView = getLayoutView();
        this.refreshLayout = layoutView != null ? (SmartRefreshLayout) layoutView.findViewById(R.id.refreshLayout) : null;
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
            smartRefreshLayout4.setOnRefreshLoadMoreListener(new MvpBaseRecyclerViewFragment$initRefreshLayout$1(this));
        }
    }

    /* access modifiers changed from: protected */
    public void initRecyclerView() {
        View layoutView = getLayoutView();
        RecyclerView.ItemAnimator itemAnimator = null;
        setRecyclerView(layoutView != null ? (RecyclerView) layoutView.findViewById(R.id.recyclerView) : null);
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        RecyclerView recyclerView3 = getRecyclerView();
        if (recyclerView3 != null) {
            itemAnimator = recyclerView3.getItemAnimator();
        }
        SimpleItemAnimator simpleItemAnimator = (SimpleItemAnimator) itemAnimator;
        if (simpleItemAnimator != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        configLinearLayoutVerticalManager(getRecyclerView());
    }

    /* access modifiers changed from: protected */
    public void initAdapter() {
        EmptyViewLayout emptyViewLayout;
        this.adapter = createAdapter();
        ADAPTER adapter2 = this.adapter;
        if (adapter2 != null) {
            adapter2.setPreLoadNumber(getPreLoadNumber());
        }
        ADAPTER adapter3 = this.adapter;
        if (adapter3 != null) {
            adapter3.setOnLoadMoreListener(this.onLodeMore, getRecyclerView());
        }
        ADAPTER adapter4 = this.adapter;
        if (!(adapter4 == null || (emptyViewLayout = adapter4.getEmptyViewLayout()) == null)) {
            emptyViewLayout.setButtonClickListener(this.emptyOnClick);
        }
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
    }

    /* access modifiers changed from: protected */
    public void updateData(ArrayList<DATA> arrayList) {
        ADAPTER adapter2;
        ADAPTER adapter3;
        List data;
        ADAPTER adapter4;
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.finishRefresh();
        }
        if (arrayList == null || arrayList.isEmpty()) {
            if (this.state == this.GET_LIST_REFRESH && (adapter4 = this.adapter) != null) {
                adapter4.setEmptyViewState(2, this.refreshLayout);
            }
            if (this.state == this.GET_LIST_LOAD && (adapter3 = this.adapter) != null && (data = adapter3.getData()) != null && data.size() == 0) {
                ADAPTER adapter5 = this.adapter;
                if (adapter5 != null) {
                    adapter5.setEmptyViewState(2, this.refreshLayout);
                }
                ADAPTER adapter6 = this.adapter;
                if (adapter6 != null) {
                    adapter6.loadMoreEnd();
                }
            } else if (this.state == this.GET_LIST_LOAD && (adapter2 = this.adapter) != null) {
                adapter2.loadMoreEnd();
            }
        } else {
            boolean z = true;
            if (this.state == this.GET_LIST_REFRESH) {
                this.pageNo = 2;
                ADAPTER adapter7 = this.adapter;
                if (adapter7 != null) {
                    adapter7.setNewData(arrayList);
                }
            } else {
                this.pageNo++;
                ADAPTER adapter8 = this.adapter;
                if (adapter8 != null) {
                    adapter8.addData(arrayList);
                }
            }
            if (arrayList.size() < getPageSize()) {
                z = false;
            }
            if (z) {
                ADAPTER adapter9 = this.adapter;
                if (adapter9 != null) {
                    adapter9.loadMoreComplete();
                    return;
                }
                return;
            }
            ADAPTER adapter10 = this.adapter;
            if (adapter10 != null) {
                adapter10.loadMoreEnd();
            }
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
        BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(getMContext(), 1, false);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(baseLinearLayoutManager);
        }
    }
}
