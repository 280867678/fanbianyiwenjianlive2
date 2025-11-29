package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$addListener$6 */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity$addListener$6 implements View.OnClickListener {
    final /* synthetic */ RegisterActivity this$0;

    RegisterActivity$addListener$6(RegisterActivity registerActivity) {
        this.this$0 = registerActivity;
    }

    public final void onClick(View view) {
        CountryCodeActivity.Companion.startActivity(this.this$0, 111);
    }
}
