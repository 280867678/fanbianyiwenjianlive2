package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;

/* renamed from: com.one.tomato.mvp.ui.login.view.ForgetPsActivity$addListener$3 */
/* compiled from: ForgetPsActivity.kt */
final class ForgetPsActivity$addListener$3 implements View.OnClickListener {
    final /* synthetic */ ForgetPsActivity this$0;

    ForgetPsActivity$addListener$3(ForgetPsActivity forgetPsActivity) {
        this.this$0 = forgetPsActivity;
    }

    public final void onClick(View view) {
        this.this$0.type = 2;
        this.this$0.step = 1;
        this.this$0.changeUI();
    }
}
