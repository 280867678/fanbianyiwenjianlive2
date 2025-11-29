package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;

/* renamed from: com.one.tomato.mvp.ui.login.view.ForgetPsActivity$addListener$6 */
/* compiled from: ForgetPsActivity.kt */
final class ForgetPsActivity$addListener$6 implements View.OnClickListener {
    final /* synthetic */ ForgetPsActivity this$0;

    ForgetPsActivity$addListener$6(ForgetPsActivity forgetPsActivity) {
        this.this$0 = forgetPsActivity;
    }

    public final void onClick(View view) {
        CountryCodeActivity.Companion.startActivity(this.this$0, 111);
    }
}
