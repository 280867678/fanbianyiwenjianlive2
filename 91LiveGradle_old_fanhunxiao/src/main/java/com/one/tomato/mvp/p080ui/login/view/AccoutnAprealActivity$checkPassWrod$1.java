package com.one.tomato.mvp.p080ui.login.view;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.one.tomato.mvp.ui.login.view.AccoutnAprealActivity$checkPassWrod$1 */
/* compiled from: AccoutnAprealActivity.kt */
final class AccoutnAprealActivity$checkPassWrod$1<T> implements Consumer<Disposable> {
    final /* synthetic */ AccoutnAprealActivity this$0;

    AccoutnAprealActivity$checkPassWrod$1(AccoutnAprealActivity accoutnAprealActivity) {
        this.this$0 = accoutnAprealActivity;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showWaitingDialog();
    }
}
