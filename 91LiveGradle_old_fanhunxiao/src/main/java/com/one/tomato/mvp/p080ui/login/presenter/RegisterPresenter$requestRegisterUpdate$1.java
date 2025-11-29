package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.UserInfoManager;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.RegisterPresenter$requestRegisterUpdate$1 */
/* compiled from: RegisterPresenter.kt */
public final class RegisterPresenter$requestRegisterUpdate$1 extends ApiDisposableObserver<Object> {
    final /* synthetic */ RegisterPresenter this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RegisterPresenter$requestRegisterUpdate$1(RegisterPresenter registerPresenter) {
        this.this$0 = registerPresenter;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResult(Object obj) {
        UserInfoManager.requestUserInfo(true);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.dismissDialog();
    }
}
