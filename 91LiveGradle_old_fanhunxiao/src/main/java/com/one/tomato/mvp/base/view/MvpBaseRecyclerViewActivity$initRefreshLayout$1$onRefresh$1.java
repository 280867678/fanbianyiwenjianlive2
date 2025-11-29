package com.one.tomato.mvp.base.view;

/* compiled from: MvpBaseRecyclerViewActivity.kt */
final class MvpBaseRecyclerViewActivity$initRefreshLayout$1$onRefresh$1 implements Runnable {
    final /* synthetic */ MvpBaseRecyclerViewActivity$initRefreshLayout$1 this$0;

    MvpBaseRecyclerViewActivity$initRefreshLayout$1$onRefresh$1(MvpBaseRecyclerViewActivity$initRefreshLayout$1 mvpBaseRecyclerViewActivity$initRefreshLayout$1) {
        this.this$0 = mvpBaseRecyclerViewActivity$initRefreshLayout$1;
    }

    public final void run() {
        MvpBaseRecyclerViewActivity mvpBaseRecyclerViewActivity = this.this$0.this$0;
        mvpBaseRecyclerViewActivity.setState(mvpBaseRecyclerViewActivity.getGET_LIST_REFRESH());
        this.this$0.this$0.refresh();
    }
}
