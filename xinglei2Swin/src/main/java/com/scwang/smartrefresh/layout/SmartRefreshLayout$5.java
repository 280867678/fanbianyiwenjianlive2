package com.scwang.smartrefresh.layout;

import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;

class SmartRefreshLayout$5 implements Runnable {
    final /* synthetic */ SmartRefreshLayout this$0;

    SmartRefreshLayout$5(SmartRefreshLayout smartRefreshLayout) {
        this.this$0 = smartRefreshLayout;
    }

    public void run() {
        SmartRefreshLayout smartRefreshLayout = this.this$0;
        OnLoadMoreListener onLoadMoreListener = smartRefreshLayout.mLoadMoreListener;
        if (onLoadMoreListener != null) {
            onLoadMoreListener.onLoadMore(smartRefreshLayout);
        } else if (smartRefreshLayout.mOnMultiPurposeListener == null) {
            smartRefreshLayout.finishLoadMore(2000);
        }
        RefreshLayout refreshLayout = this.this$0;
        onLoadMoreListener = refreshLayout.mOnMultiPurposeListener;
        if (onLoadMoreListener != null) {
            onLoadMoreListener.onLoadMore(refreshLayout);
        }
    }
}
