package com.one.tomato.mvp.p080ui.login.presenter;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.LoginPresenter$forgetPsBySendEmail$1 */
/* compiled from: LoginPresenter.kt */
final class LoginPresenter$forgetPsBySendEmail$1<T> implements Consumer<Disposable> {
    final /* synthetic */ LoginPresenter this$0;

    LoginPresenter$forgetPsBySendEmail$1(LoginPresenter loginPresenter) {
        this.this$0 = loginPresenter;
    }

    public final void accept(Disposable disposable) {
        this.this$0.showDialog();
    }
}
