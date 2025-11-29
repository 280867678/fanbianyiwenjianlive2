package com.alipay.sdk.auth;

import android.content.DialogInterface;

/* renamed from: com.alipay.sdk.auth.f */
/* loaded from: classes.dex */
final class DialogInterface$OnClickListenerC1889f implements DialogInterface.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ RunnableC1888e f8246a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC1889f(RunnableC1888e eVar) {
        this.f8246a = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AuthActivity.this.f8234e = true;
        this.f8246a.f8244a.proceed();
        dialogInterface.dismiss();
    }
}
