package com.alipay.sdk.widget;

import android.content.DialogInterface;
import com.alipay.sdk.app.C0992j;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;

/* renamed from: com.alipay.sdk.widget.o */
/* loaded from: classes.dex */
class DialogInterface$OnClickListenerC1071o implements DialogInterface.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ RunnableC1070n f726a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC1071o(RunnableC1070n nVar) {
        this.f726a = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C1031a aVar;
        this.f726a.f724a.cancel();
        aVar = this.f726a.f725b.f714w;
        C0994a.m2374a(aVar, C1000c.f354a, C1000c.f391t, "2");
        C0992j.m2388a(C0992j.m2385c());
        this.f726a.f725b.f689a.finish();
    }
}
