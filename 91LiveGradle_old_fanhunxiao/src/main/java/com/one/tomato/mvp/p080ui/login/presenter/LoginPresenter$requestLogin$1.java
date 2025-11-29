package com.one.tomato.mvp.p080ui.login.presenter;

import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.login.impl.ILoginContact$ILoginView;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.UserInfoManager;

/* renamed from: com.one.tomato.mvp.ui.login.presenter.LoginPresenter$requestLogin$1 */
/* compiled from: LoginPresenter.kt */
public final class LoginPresenter$requestLogin$1 extends ApiDisposableObserver<LoginInfo> {
    final /* synthetic */ boolean $requestUserInfo;
    final /* synthetic */ LoginPresenter this$0;

    LoginPresenter$requestLogin$1(LoginPresenter loginPresenter, boolean z) {
        this.this$0 = loginPresenter;
        this.$requestUserInfo = z;
    }

    public void onResult(LoginInfo loginInfo) {
        if (loginInfo != null) {
            loginInfo.setUserType(2);
        }
        DBUtil.saveLoginInfo(loginInfo);
        ILoginContact$ILoginView access$getMView$p = LoginPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handlerLogin(loginInfo);
        }
        if (this.$requestUserInfo) {
            UserInfoManager.requestUserInfo(true);
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.dismissDialog();
        ILoginContact$ILoginView access$getMView$p = LoginPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.onError(responseThrowable != null ? responseThrowable.getThrowableMessage() : null);
        }
    }

    /* access modifiers changed from: protected */
    public void onLoginResultCode(LoginInfo loginInfo) {
        ILoginContact$ILoginView access$getMView$p = LoginPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handlerSafetyVerify(loginInfo);
        }
    }
}
