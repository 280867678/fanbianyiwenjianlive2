package com.one.tomato.mvp.p080ui.login.view;

import com.one.tomato.thirdpart.captcha.CaptchaUtil;

/* renamed from: com.one.tomato.mvp.ui.login.view.LoginVerifyAct$addOnclick$4 */
/* compiled from: LoginVerifyAct.kt */
public final class LoginVerifyAct$addOnclick$4 implements CaptchaUtil.CaptchaUtilListener {
    final /* synthetic */ LoginVerifyAct this$0;

    @Override // com.one.tomato.thirdpart.captcha.CaptchaUtil.CaptchaUtilListener
    public void validateFail() {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    LoginVerifyAct$addOnclick$4(LoginVerifyAct loginVerifyAct) {
        this.this$0 = loginVerifyAct;
    }

    @Override // com.one.tomato.thirdpart.captcha.CaptchaUtil.CaptchaUtilListener
    public void validateSuccess(String str) {
        this.this$0.login(str);
    }
}
