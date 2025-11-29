package com.one.tomato.mvp.p080ui.start.view;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.start.view.SplashActivity$initFailDialog$1 */
/* compiled from: SplashActivity.kt */
public final class SplashActivity$initFailDialog$1 implements View.OnClickListener {
    final /* synthetic */ SplashActivity this$0;

    SplashActivity$initFailDialog$1(SplashActivity splashActivity) {
        this.this$0 = splashActivity;
    }

    public final void onClick(View view) {
        SplashActivity.access$getInitFailDialog$p(this.this$0).dismiss();
        this.this$0.startActivity();
    }
}
