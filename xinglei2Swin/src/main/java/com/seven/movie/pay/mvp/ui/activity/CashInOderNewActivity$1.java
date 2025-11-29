package com.seven.movie.pay.mvp.ui.activity;

import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.seven.movie.pay.mvp.presenter.CashInOderNewPresenter;
import com.seven.movie.pay.mvp.ui.widget.AccountRefreshView.OnAccountRefreshListener;

class CashInOderNewActivity$1 implements OnAccountRefreshListener {
    final /* synthetic */ CashInOderNewActivity this$0;

    CashInOderNewActivity$1(CashInOderNewActivity cashInOderNewActivity) {
        this.this$0 = cashInOderNewActivity;
    }

    public void onRefresh(RefreshLayout refreshLayout) {
        ((CashInOderNewPresenter) CashInOderNewActivity.access$000(this.this$0)).getAccountRequestBuilder().setShowLoading(false).setRefresh(true);
        ((CashInOderNewPresenter) CashInOderNewActivity.access$100(this.this$0)).refreshData();
    }

    public void onLoadMore(RefreshLayout refreshLayout) {
        ((CashInOderNewPresenter) CashInOderNewActivity.access$200(this.this$0)).getAccountRequestBuilder().setShowLoading(false).setRefresh(false);
        ((CashInOderNewPresenter) CashInOderNewActivity.access$300(this.this$0)).refreshData();
    }

    public void onReloadRefresh() {
        ((CashInOderNewPresenter) CashInOderNewActivity.access$400(this.this$0)).getAccountRequestBuilder().setShowLoading(true).setRefresh(true);
        ((CashInOderNewPresenter) CashInOderNewActivity.access$500(this.this$0)).refreshData();
    }
}
