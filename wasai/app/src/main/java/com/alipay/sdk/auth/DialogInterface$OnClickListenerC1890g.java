package com.alipay.sdk.auth;

import android.content.DialogInterface;

/* renamed from: com.alipay.sdk.auth.g */
/* loaded from: classes.dex */
final class DialogInterface$OnClickListenerC1890g implements DialogInterface.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ RunnableC1888e f8247a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC1890g(RunnableC1888e eVar) {
        this.f8247a = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        this.f8247a.f8244a.cancel();
        AuthActivity.this.f8234e = false;
        StringBuilder sb = new StringBuilder();
        str = AuthActivity.this.f8231b;
        sb.append(str);
        sb.append("?resultCode=150");
        C1891h.m16458a(AuthActivity.this, sb.toString());
        AuthActivity.this.finish();
    }
}
