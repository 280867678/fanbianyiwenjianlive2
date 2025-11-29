package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterActivity$addListener$3 */
/* compiled from: RegisterActivity.kt */
public final class RegisterActivity$addListener$3 implements View.OnClickListener {
    final /* synthetic */ RegisterActivity this$0;

    RegisterActivity$addListener$3(RegisterActivity registerActivity) {
        this.this$0 = registerActivity;
    }

    public final void onClick(View view) {
        if (2 != this.this$0.type) {
            this.this$0.type = 2;
            this.this$0.changeUI();
        }
    }
}
