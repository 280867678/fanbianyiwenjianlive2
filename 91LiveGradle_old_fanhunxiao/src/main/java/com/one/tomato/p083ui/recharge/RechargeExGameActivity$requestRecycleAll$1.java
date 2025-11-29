package com.one.tomato.p083ui.recharge;

import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeExGameActivity$requestRecycleAll$1 */
/* compiled from: RechargeExGameActivity.kt */
public final class RechargeExGameActivity$requestRecycleAll$1 extends ApiDisposableObserver<Object> {
    final /* synthetic */ RechargeExGameActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RechargeExGameActivity$requestRecycleAll$1(RechargeExGameActivity rechargeExGameActivity) {
        this.this$0 = rechargeExGameActivity;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResult(Object obj) {
        this.this$0.requestData();
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.hideWaitingDialog();
    }
}
