package com.alipay.sdk.app;

import android.content.DialogInterface;

/* renamed from: com.alipay.sdk.app.e */
/* loaded from: classes.dex */
final class DialogInterface$OnClickListenerC1875e implements DialogInterface.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ RunnableC1874d f8211a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC1875e(RunnableC1874d dVar) {
        this.f8211a = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.f8211a.f8210b.f8206d = true;
        this.f8211a.f8209a.proceed();
        dialogInterface.dismiss();
    }
}
