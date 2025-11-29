package com.one.tomato.thirdpart.recyclerview;

import android.os.Bundle;
import android.support.p005v7.widget.RecyclerView;
import android.support.p005v7.widget.SimpleItemAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.one.tomato.base.BaseFragment;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import com.totfq.liverr.R;

public abstract class BaseRecyclerViewFragment extends BaseFragment {
    protected int pageNo = 1;
    protected int pageSize = 10;
    protected RecyclerView recyclerView;
    protected SmartRefreshLayout refreshLayout;
    private View view;

    /* access modifiers changed from: protected */
    public void refresh() {
    }

    @Override // com.one.tomato.base.BaseFragment, android.support.p002v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.view = super.onCreateView(layoutInflater, viewGroup, bundle);
        initRecyclerView();
        initRefreshLayout();
        return this.view;
    }

    /* access modifiers changed from: protected */
    public void initRefreshLayout() {
        this.refreshLayout = (SmartRefreshLayout) this.view.findViewById(R.id.refreshLayout);
        this.refreshLayout.setEnableRefresh(true);
        this.refreshLayout.setEnableLoadMore(false);
        this.refreshLayout.setEnableAutoLoadMore(false);
        this.refreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewFragment.C25091 */

            @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
            public void onLoadMore(RefreshLayout refreshLayout) {
                refreshLayout.getLayout().postDelayed(new Runnable(this) {
                    /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewFragment.C25091.RunnableC25101 */

                    public void run() {
                    }
                }, 500);
            }

            @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
            public void onRefresh(RefreshLayout refreshLayout) {
                refreshLayout.getLayout().postDelayed(new Runnable() {
                    /* class com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewFragment.C25091.RunnableC25112 */

                    public void run() {
                        BaseRecyclerViewFragment.this.refresh();
                    }
                }, 500);
            }
        });
    }

    /* access modifiers changed from: protected */
    public void initRecyclerView() {
        this.recyclerView = (RecyclerView) this.view.findViewById(R.id.recyclerView);
        this.recyclerView.setHasFixedSize(true);
        ((SimpleItemAnimator) this.recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        configLinearLayoutVerticalManager(this.recyclerView);
    }

    /* access modifiers changed from: protected */
    public final void configLinearLayoutVerticalManager(RecyclerView recyclerView2) {
        recyclerView2.setLayoutManager(new BaseLinearLayoutManager(this.mContext, 1, false));
    }
}
