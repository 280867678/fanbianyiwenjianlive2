package com.alipay.sdk.widget;

import android.content.DialogInterface;
import com.alipay.sdk.app.C2743j;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;

/* renamed from: com.alipay.sdk.widget.o */
/* loaded from: classes2.dex */
class DialogInterface$OnClickListenerC2818o implements DialogInterface.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ RunnableC2817n f5841a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC2818o(RunnableC2817n nVar) {
        this.f5841a = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C2773a aVar;
        this.f5841a.f5839a.cancel();
        aVar = this.f5841a.f5840b.f5829w;
        C2728a.m66836a(aVar, C2734c.f5474a, C2734c.f5511t, "2");
        C2743j.m66790a(C2743j.m66787c());
        this.f5841a.f5840b.f5804a.finish();
    }
}
