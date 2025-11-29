package com.one.tomato.mvp.p080ui.peripheral.view;

import com.one.tomato.entity.PeriDetailBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$requestCollect$2 */
/* compiled from: PeripheralDetailActivity.kt */
public final class PeripheralDetailActivity$requestCollect$2 extends ApiDisposableObserver<Object> {
    final /* synthetic */ PeripheralDetailActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    PeripheralDetailActivity$requestCollect$2(PeripheralDetailActivity peripheralDetailActivity) {
        this.this$0 = peripheralDetailActivity;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResult(Object obj) {
        this.this$0.hideWaitingDialog();
        PeriDetailBean periDetailBean = this.this$0.periDetailBean;
        if (periDetailBean != null) {
            PeriDetailBean periDetailBean2 = this.this$0.periDetailBean;
            boolean z = true;
            if (periDetailBean2 != null && periDetailBean2.isFavorFlag()) {
                z = false;
            }
            periDetailBean.setFavorFlag(z);
        }
        this.this$0.updateCollect();
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.hideWaitingDialog();
    }
}
