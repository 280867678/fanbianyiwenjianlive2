package com.one.tomato.p083ui.income;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.income.IncomeCenterActivity$requestAccountAll$1 */
/* compiled from: IncomeCenterActivity.kt */
public final class IncomeCenterActivity$requestAccountAll$1<T> implements Consumer<Disposable> {
    final /* synthetic */ IncomeCenterActivity this$0;

    IncomeCenterActivity$requestAccountAll$1(IncomeCenterActivity incomeCenterActivity) {
        this.this$0 = incomeCenterActivity;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showWaitingDialog();
    }
}
