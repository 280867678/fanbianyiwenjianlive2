package com.one.tomato.mvp.base.view;

import com.chad.library.adapter.base.BaseQuickAdapter;

/* compiled from: MvpBaseRecyclerViewActivity.kt */
final class MvpBaseRecyclerViewActivity$onLodeMore$1 implements BaseQuickAdapter.RequestLoadMoreListener {
    final /* synthetic */ MvpBaseRecyclerViewActivity this$0;

    MvpBaseRecyclerViewActivity$onLodeMore$1(MvpBaseRecyclerViewActivity mvpBaseRecyclerViewActivity) {
        this.this$0 = mvpBaseRecyclerViewActivity;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.RequestLoadMoreListener
    public final void onLoadMoreRequested() {
        MvpBaseRecyclerViewActivity mvpBaseRecyclerViewActivity = this.this$0;
        mvpBaseRecyclerViewActivity.setState(mvpBaseRecyclerViewActivity.getGET_LIST_LOAD());
        this.this$0.loadMore();
    }
}
