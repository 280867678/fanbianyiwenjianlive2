package com.one.tomato.mvp.base.view;

/* compiled from: MvpBaseRecyclerViewFragment.kt */
final class MvpBaseRecyclerViewFragment$initRefreshLayout$1$onRefresh$1 implements Runnable {
    final /* synthetic */ MvpBaseRecyclerViewFragment$initRefreshLayout$1 this$0;

    MvpBaseRecyclerViewFragment$initRefreshLayout$1$onRefresh$1(MvpBaseRecyclerViewFragment$initRefreshLayout$1 mvpBaseRecyclerViewFragment$initRefreshLayout$1) {
        this.this$0 = mvpBaseRecyclerViewFragment$initRefreshLayout$1;
    }

    public final void run() {
        this.this$0.this$0.setPageNo(1);
        MvpBaseRecyclerViewFragment mvpBaseRecyclerViewFragment = this.this$0.this$0;
        mvpBaseRecyclerViewFragment.setState(mvpBaseRecyclerViewFragment.getGET_LIST_REFRESH());
        this.this$0.this$0.refresh();
    }
}
