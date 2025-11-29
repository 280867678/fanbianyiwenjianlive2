package com.one.tomato.mvp.base.view;

import com.chad.library.adapter.base.BaseQuickAdapter;

/* compiled from: MvpBaseRecyclerViewFragment.kt */
final class MvpBaseRecyclerViewFragment$onLodeMore$1 implements BaseQuickAdapter.RequestLoadMoreListener {
    final /* synthetic */ MvpBaseRecyclerViewFragment this$0;

    MvpBaseRecyclerViewFragment$onLodeMore$1(MvpBaseRecyclerViewFragment mvpBaseRecyclerViewFragment) {
        this.this$0 = mvpBaseRecyclerViewFragment;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.RequestLoadMoreListener
    public final void onLoadMoreRequested() {
        MvpBaseRecyclerViewFragment mvpBaseRecyclerViewFragment = this.this$0;
        mvpBaseRecyclerViewFragment.setState(mvpBaseRecyclerViewFragment.getGET_LIST_LOAD());
        this.this$0.loadMore();
    }
}
