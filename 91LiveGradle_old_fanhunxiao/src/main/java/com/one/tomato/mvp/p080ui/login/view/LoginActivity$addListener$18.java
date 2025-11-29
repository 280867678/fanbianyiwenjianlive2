package com.one.tomato.mvp.p080ui.login.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.LoginActivity$addListener$18 */
/* compiled from: LoginActivity.kt */
public final class LoginActivity$addListener$18 implements View.OnClickListener {
    final /* synthetic */ LoginActivity this$0;

    LoginActivity$addListener$18(LoginActivity loginActivity) {
        this.this$0 = loginActivity;
    }

    public final void onClick(View view) {
        Intent intent = new Intent(this.this$0, AccoutnAprealActivity.class);
        Context context = this.this$0.getMContext();
        if (context != null) {
            context.startActivity(intent);
        }
    }
}
