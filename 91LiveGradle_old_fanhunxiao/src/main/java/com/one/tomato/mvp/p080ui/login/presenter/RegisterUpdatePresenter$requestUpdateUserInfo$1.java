package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.login.impl.IRegisterUpdateContact$IRegisterUpdateView;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.RegisterUpdatePresenter$requestUpdateUserInfo$1 */
/* compiled from: RegisterUpdatePresenter.kt */
public final class RegisterUpdatePresenter$requestUpdateUserInfo$1 extends ApiDisposableObserver<Object> {
    final /* synthetic */ RegisterUpdatePresenter this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RegisterUpdatePresenter$requestUpdateUserInfo$1(RegisterUpdatePresenter registerUpdatePresenter) {
        this.this$0 = registerUpdatePresenter;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResult(Object obj) {
        IRegisterUpdateContact$IRegisterUpdateView access$getMView$p = RegisterUpdatePresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handleUpdateUserInfo();
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        IRegisterUpdateContact$IRegisterUpdateView access$getMView$p = RegisterUpdatePresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.dismissDialog();
        }
    }
}
