package com.alipay.sdk.widget;

import android.content.DialogInterface;
import com.alipay.sdk.app.j;
import com.alipay.sdk.sys.a;

/* loaded from: classes2.dex */
class o implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ n f409a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(n nVar) {
        this.f409a = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        a aVar;
        this.f409a.f407a.cancel();
        aVar = this.f409a.f408b.w;
        com.alipay.sdk.app.statistic.a.a(aVar, "net", "SSLDenied", "2");
        j.a(j.c());
        this.f409a.f408b.f399a.finish();
    }
}
