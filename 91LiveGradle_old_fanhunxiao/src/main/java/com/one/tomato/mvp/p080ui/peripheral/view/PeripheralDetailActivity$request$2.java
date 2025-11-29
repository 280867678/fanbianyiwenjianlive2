package com.one.tomato.mvp.p080ui.peripheral.view;

import com.one.tomato.entity.PeriDetailBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$request$2 */
/* compiled from: PeripheralDetailActivity.kt */
public final class PeripheralDetailActivity$request$2 extends ApiDisposableObserver<PeriDetailBean> {
    final /* synthetic */ PeripheralDetailActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    PeripheralDetailActivity$request$2(PeripheralDetailActivity peripheralDetailActivity) {
        this.this$0 = peripheralDetailActivity;
    }

    public void onResult(PeriDetailBean periDetailBean) {
        this.this$0.hideWaitingDialog();
        this.this$0.updateData(periDetailBean);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.hideWaitingDialog();
    }
}
