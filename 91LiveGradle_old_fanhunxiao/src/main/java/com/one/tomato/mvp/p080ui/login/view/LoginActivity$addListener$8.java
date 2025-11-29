package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$addListener$8 */
/* compiled from: LoginActivity.kt */
public final class LoginActivity$addListener$8 implements View.OnClickListener {
    final /* synthetic */ LoginActivity this$0;

    LoginActivity$addListener$8(LoginActivity loginActivity) {
        this.this$0 = loginActivity;
    }

    public final void onClick(View view) {
        if (this.this$0.loginType == 3) {
            this.this$0.loginType = 2;
        } else {
            this.this$0.loginType = 3;
        }
        this.this$0.changeUI();
    }
}
