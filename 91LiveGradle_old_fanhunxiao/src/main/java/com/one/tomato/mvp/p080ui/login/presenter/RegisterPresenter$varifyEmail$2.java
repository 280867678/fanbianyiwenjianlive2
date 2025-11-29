package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.entity.ForgetPsSec;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.RegisterPresenter$varifyEmail$2 */
/* compiled from: RegisterPresenter.kt */
public final class RegisterPresenter$varifyEmail$2 extends ApiDisposableObserver<ForgetPsSec> {
    final /* synthetic */ RegisterPresenter this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RegisterPresenter$varifyEmail$2(RegisterPresenter registerPresenter) {
        this.this$0 = registerPresenter;
    }

    public void onResult(ForgetPsSec forgetPsSec) {
        this.this$0.dismissDialog();
        ILoginContact$ILoginView access$getMView$p = RegisterPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handleVerifyPhoneCode(forgetPsSec);
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.dismissDialog();
    }
}
