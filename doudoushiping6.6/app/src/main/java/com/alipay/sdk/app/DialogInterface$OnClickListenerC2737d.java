package com.alipay.sdk.app;

import android.content.DialogInterface;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;

/* renamed from: com.alipay.sdk.app.d */
/* loaded from: classes2.dex */
class DialogInterface$OnClickListenerC2737d implements DialogInterface.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ RunnableC2736c f5534a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC2737d(RunnableC2736c cVar) {
        this.f5534a = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C2773a aVar;
        this.f5534a.f5532b.cancel();
        aVar = this.f5534a.f5533c.f5530c;
        C2728a.m66836a(aVar, C2734c.f5474a, C2734c.f5511t, "1");
        C2743j.m66790a(C2743j.m66787c());
        this.f5534a.f5531a.finish();
    }
}
