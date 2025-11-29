package com.one.tomato.p083ui.recharge;

import com.one.tomato.adapter.RechargeExGameAdapter;
import com.one.tomato.entity.RechargeExGame;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeExGameActivity$requestList$1 */
/* compiled from: RechargeExGameActivity.kt */
public final class RechargeExGameActivity$requestList$1 extends ApiDisposableObserver<ArrayList<RechargeExGame>> {
    final /* synthetic */ RechargeExGameActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RechargeExGameActivity$requestList$1(RechargeExGameActivity rechargeExGameActivity) {
        this.this$0 = rechargeExGameActivity;
    }

    public void onResult(ArrayList<RechargeExGame> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "rechargeExGameArrayList");
        SmartRefreshLayout smartRefreshLayout = this.this$0.getRefreshLayout();
        if (smartRefreshLayout != null) {
            smartRefreshLayout.finishRefresh();
        }
        RechargeExGameAdapter access$getAdapter$p = RechargeExGameActivity.access$getAdapter$p(this.this$0);
        if (access$getAdapter$p != null) {
            access$getAdapter$p.setNewData(arrayList);
        }
        RechargeExGameAdapter access$getAdapter$p2 = RechargeExGameActivity.access$getAdapter$p(this.this$0);
        if (access$getAdapter$p2 != null) {
            access$getAdapter$p2.setEnableLoadMore(false);
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.updateDataFail();
    }
}
