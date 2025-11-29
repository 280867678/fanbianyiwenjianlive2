package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$addListener$2 */
/* compiled from: LoginActivity.kt */
public final class LoginActivity$addListener$2 implements View.OnClickListener {
    final /* synthetic */ LoginActivity this$0;

    LoginActivity$addListener$2(LoginActivity loginActivity) {
        this.this$0 = loginActivity;
    }

    public final void onClick(View view) {
        CountryCodeActivity.Companion.startActivity(this.this$0, 111);
    }
}
