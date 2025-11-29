package com.one.tomato.p083ui.income;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.income.IncomeActivity$getIncomeAccountBalance$1 */
/* compiled from: IncomeActivity.kt */
public final class IncomeActivity$getIncomeAccountBalance$1<T> implements Consumer<Disposable> {
    final /* synthetic */ IncomeActivity this$0;

    IncomeActivity$getIncomeAccountBalance$1(IncomeActivity incomeActivity) {
        this.this$0 = incomeActivity;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showWaitingDialog();
    }
}
