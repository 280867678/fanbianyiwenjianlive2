package com.one.tomato.mvp.p080ui.login.presenter;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.LoginPresenter$forgetPsBySendPhone$1 */
/* compiled from: LoginPresenter.kt */
final class LoginPresenter$forgetPsBySendPhone$1<T> implements Consumer<Disposable> {
    final /* synthetic */ LoginPresenter this$0;

    LoginPresenter$forgetPsBySendPhone$1(LoginPresenter loginPresenter) {
        this.this$0 = loginPresenter;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showDialog();
    }
}
