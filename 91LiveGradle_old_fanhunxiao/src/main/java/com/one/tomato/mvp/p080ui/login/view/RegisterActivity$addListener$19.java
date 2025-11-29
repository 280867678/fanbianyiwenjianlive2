package com.one.tomato.mvp.p080ui.login.view;

import com.one.tomato.thirdpart.captcha.CaptchaUtil;

/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$addListener$19 */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity$addListener$19 implements CaptchaUtil.CaptchaUtilListener {
    final /* synthetic */ RegisterActivity this$0;

    @Override // com.one.tomato.thirdpart.captcha.CaptchaUtil.CaptchaUtilListener
    public void validateFail() {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RegisterActivity$addListener$19(RegisterActivity registerActivity) {
        this.this$0 = registerActivity;
    }

    @Override // com.one.tomato.thirdpart.captcha.CaptchaUtil.CaptchaUtilListener
    public void validateSuccess(String str) {
        this.this$0.registerVer(str);
    }
}
