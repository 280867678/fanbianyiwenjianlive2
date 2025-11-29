package com.one.tomato.mvp.p080ui.peripheral.view;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$requestCollect$1 */
/* compiled from: PeripheralDetailActivity.kt */
public final class PeripheralDetailActivity$requestCollect$1<T> implements Consumer<Disposable> {
    final /* synthetic */ PeripheralDetailActivity this$0;

    PeripheralDetailActivity$requestCollect$1(PeripheralDetailActivity peripheralDetailActivity) {
        this.this$0 = peripheralDetailActivity;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showWaitingDialog();
    }
}
