package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;
import com.one.tomato.utils.DBUtil;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$addListener$12 */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity$addListener$12 implements View.OnClickListener {
    final /* synthetic */ RegisterActivity this$0;

    RegisterActivity$addListener$12(RegisterActivity registerActivity) {
        this.this$0 = registerActivity;
    }

    public final void onClick(View view) {
        if (DBUtil.getSystemParam().loginCaptcha == 0) {
            this.this$0.registerVer("");
        } else {
            RegisterActivity.access$getCaptchaUtil$p(this.this$0).validate();
        }
    }
}
