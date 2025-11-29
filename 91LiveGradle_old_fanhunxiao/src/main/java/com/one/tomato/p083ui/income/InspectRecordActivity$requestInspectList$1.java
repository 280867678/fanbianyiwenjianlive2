package com.one.tomato.p083ui.income;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.income.InspectRecordActivity$requestInspectList$1 */
/* compiled from: InspectRecordActivity.kt */
public final class InspectRecordActivity$requestInspectList$1<T> implements Consumer<Disposable> {
    final /* synthetic */ InspectRecordActivity this$0;

    InspectRecordActivity$requestInspectList$1(InspectRecordActivity inspectRecordActivity) {
        this.this$0 = inspectRecordActivity;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showWaitingDialog();
    }
}
