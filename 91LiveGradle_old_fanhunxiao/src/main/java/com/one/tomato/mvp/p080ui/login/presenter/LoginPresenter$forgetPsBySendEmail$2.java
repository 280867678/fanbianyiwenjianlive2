package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.LoginPresenter$forgetPsBySendEmail$2 */
/* compiled from: LoginPresenter.kt */
public final class LoginPresenter$forgetPsBySendEmail$2 extends ApiDisposableObserver<Object> {
    final /* synthetic */ LoginPresenter this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    LoginPresenter$forgetPsBySendEmail$2(LoginPresenter loginPresenter) {
        this.this$0 = loginPresenter;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResult(Object obj) {
        ToastUtil.showCenterToast(AppUtil.getString(R.string.get_code_success));
        this.this$0.dismissDialog();
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.dismissDialog();
    }
}
