package com.alipay.sdk.app;

import android.content.DialogInterface;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;

/* renamed from: com.alipay.sdk.app.d */
/* loaded from: classes.dex */
class DialogInterface$OnClickListenerC0986d implements DialogInterface.OnClickListener {

    /* renamed from: a */
    final /* synthetic */ RunnableC0985c f298a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC0986d(RunnableC0985c cVar) {
        this.f298a = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C1031a aVar;
        this.f298a.f296b.cancel();
        aVar = this.f298a.f297c.f294c;
        C0994a.m2374a(aVar, C1000c.f354a, C1000c.f391t, "1");
        C0992j.m2388a(C0992j.m2385c());
        this.f298a.f295a.finish();
    }
}
