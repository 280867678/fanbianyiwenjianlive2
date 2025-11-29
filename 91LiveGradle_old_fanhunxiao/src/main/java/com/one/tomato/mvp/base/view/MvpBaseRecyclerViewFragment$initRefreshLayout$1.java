package com.one.tomato.mvp.base.view;

import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MvpBaseRecyclerViewFragment.kt */
public final class MvpBaseRecyclerViewFragment$initRefreshLayout$1 implements OnRefreshLoadMoreListener {
    final /* synthetic */ MvpBaseRecyclerViewFragment this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    MvpBaseRecyclerViewFragment$initRefreshLayout$1(MvpBaseRecyclerViewFragment mvpBaseRecyclerViewFragment) {
        this.this$0 = mvpBaseRecyclerViewFragment;
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
    public void onLoadMore(RefreshLayout refreshLayout) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        refreshLayout.getLayout().postDelayed(MvpBaseRecyclerViewFragment$initRefreshLayout$1$onLoadMore$1.INSTANCE, 500);
    }

    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
    public void onRefresh(RefreshLayout refreshLayout) {
        Intrinsics.checkParameterIsNotNull(refreshLayout, "refreshLayout");
        refreshLayout.getLayout().postDelayed(new MvpBaseRecyclerViewFragment$initRefreshLayout$1$onRefresh$1(this), 500);
    }
}
