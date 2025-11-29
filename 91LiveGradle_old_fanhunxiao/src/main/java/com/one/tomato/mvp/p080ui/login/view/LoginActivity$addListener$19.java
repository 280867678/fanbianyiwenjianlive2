package com.one.tomato.mvp.p080ui.login.view;

import com.one.tomato.thirdpart.captcha.CaptchaUtil;

/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$addListener$19 */
/* compiled from: LoginActivity.kt */
public final class LoginActivity$addListener$19 implements CaptchaUtil.CaptchaUtilListener {
    final /* synthetic */ LoginActivity this$0;

    @Override // com.one.tomato.thirdpart.captcha.CaptchaUtil.CaptchaUtilListener
    public void validateFail() {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    LoginActivity$addListener$19(LoginActivity loginActivity) {
        this.this$0 = loginActivity;
    }

    @Override // com.one.tomato.thirdpart.captcha.CaptchaUtil.CaptchaUtilListener
    public void validateSuccess(String str) {
        this.this$0.login(str);
    }
}
