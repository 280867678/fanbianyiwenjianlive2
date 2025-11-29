package com.one.tomato.mvp.p080ui.cinema.view;

import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHomeFragment$requestData$1 */
/* compiled from: CinemaHomeFragment.kt */
public final class CinemaHomeFragment$requestData$1 extends ApiDisposableObserver<ArrayList<CinemaBean>> {
    final /* synthetic */ CinemaHomeFragment this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    CinemaHomeFragment$requestData$1(CinemaHomeFragment cinemaHomeFragment) {
        this.this$0 = cinemaHomeFragment;
    }

    public void onResult(ArrayList<CinemaBean> arrayList) {
        if (this.this$0.getState() == this.this$0.getGET_LIST_REFRESH()) {
            if (arrayList == null || arrayList.isEmpty()) {
                SmartRefreshLayout refreshLayout = this.this$0.getRefreshLayout();
                if (refreshLayout != null) {
                    refreshLayout.finishRefresh();
                }
                CinemaHomeHeadView cinemaHomeHeadView = this.this$0.headView;
                if (cinemaHomeHeadView != null) {
                    cinemaHomeHeadView.showNoData(true);
                    return;
                }
                return;
            }
        }
        CinemaHomeHeadView cinemaHomeHeadView2 = this.this$0.headView;
        if (cinemaHomeHeadView2 != null) {
            cinemaHomeHeadView2.showNoData(false);
        }
        this.this$0.updateData(arrayList);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        if (this.this$0.getState() == this.this$0.getGET_LIST_REFRESH()) {
            SmartRefreshLayout refreshLayout = this.this$0.getRefreshLayout();
            if (refreshLayout != null) {
                refreshLayout.finishRefresh();
            }
            CinemaHomeHeadView cinemaHomeHeadView = this.this$0.headView;
            if (cinemaHomeHeadView != null) {
                cinemaHomeHeadView.showNoData(true);
            }
        }
    }
}
