package com.one.tomato.mvp.p080ui.login.presenter;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.RegisterPresenter$varifyEmail$1 */
/* compiled from: RegisterPresenter.kt */
final class RegisterPresenter$varifyEmail$1<T> implements Consumer<Disposable> {
    final /* synthetic */ RegisterPresenter this$0;

    RegisterPresenter$varifyEmail$1(RegisterPresenter registerPresenter) {
        this.this$0 = registerPresenter;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showDialog();
    }
}
