package com.alipay.sdk.app;

import android.app.Activity;
import android.content.DialogInterface;

/* renamed from: com.alipay.sdk.app.f */
/* loaded from: classes.dex */
final class DialogInterface$OnClickListenerC1876f implements DialogInterface.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ RunnableC1874d f8212a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC1876f(RunnableC1874d dVar) {
        this.f8212a = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Activity activity;
        this.f8212a.f8209a.cancel();
        this.f8212a.f8210b.f8206d = false;
        C1880j.f8219a = C1880j.m16474a();
        activity = this.f8212a.f8210b.f8203a;
        activity.finish();
    }
}
