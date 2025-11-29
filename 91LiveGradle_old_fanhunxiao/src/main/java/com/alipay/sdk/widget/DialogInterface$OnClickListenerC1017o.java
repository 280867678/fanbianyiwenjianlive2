package com.alipay.sdk.widget;

import android.content.DialogInterface;
import com.alipay.sdk.app.C0942j;
import com.alipay.sdk.app.statistic.C0944a;

/* renamed from: com.alipay.sdk.widget.o */
class DialogInterface$OnClickListenerC1017o implements DialogInterface.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ RunnableC1016n f1114a;

    DialogInterface$OnClickListenerC1017o(RunnableC1016n nVar) {
        this.f1114a = nVar;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        this.f1114a.f1112a.cancel();
        C0944a.m1107a(this.f1114a.f1113b.f1103w, "net", "SSLDenied", "2");
        C0942j.m1094a(C0942j.m1097c());
        this.f1114a.f1113b.f1096a.finish();
    }
}
