package com.alipay.sdk.app;

import android.content.DialogInterface;
import com.alipay.sdk.app.statistic.C0944a;

/* renamed from: com.alipay.sdk.app.d */
class DialogInterface$OnClickListenerC0937d implements DialogInterface.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ RunnableC0936c f936a;

    DialogInterface$OnClickListenerC0937d(RunnableC0936c cVar) {
        this.f936a = cVar;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        this.f936a.f934b.cancel();
        C0944a.m1107a(this.f936a.f935c.f932c, "net", "SSLDenied", "1");
        C0942j.m1094a(C0942j.m1097c());
        this.f936a.f933a.finish();
    }
}
