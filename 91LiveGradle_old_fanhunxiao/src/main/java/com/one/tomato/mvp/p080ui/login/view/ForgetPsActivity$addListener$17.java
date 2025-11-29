package com.one.tomato.mvp.p080ui.login.view;

import com.one.tomato.thirdpart.captcha.CaptchaUtil;

/* renamed from: com.one.tomato.mvp.ui.login.view.ForgetPsActivity$addListener$17 */
/* compiled from: ForgetPsActivity.kt */
public final class ForgetPsActivity$addListener$17 implements CaptchaUtil.CaptchaUtilListener {
    final /* synthetic */ ForgetPsActivity this$0;

    @Override // com.one.tomato.thirdpart.captcha.CaptchaUtil.CaptchaUtilListener
    public void validateFail() {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    ForgetPsActivity$addListener$17(ForgetPsActivity forgetPsActivity) {
        this.this$0 = forgetPsActivity;
    }

    @Override // com.one.tomato.thirdpart.captcha.CaptchaUtil.CaptchaUtilListener
    public void validateSuccess(String str) {
        this.this$0.login(str);
    }
}
