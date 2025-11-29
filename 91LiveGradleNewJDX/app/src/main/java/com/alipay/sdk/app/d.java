package com.alipay.sdk.app;

import android.content.DialogInterface;
import com.alipay.sdk.sys.a;

/* loaded from: classes2.dex */
class d implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ c f344a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar) {
        this.f344a = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        a aVar;
        this.f344a.f343b.cancel();
        aVar = this.f344a.c.c;
        com.alipay.sdk.app.statistic.a.a(aVar, "net", "SSLDenied", "1");
        j.a(j.c());
        this.f344a.f342a.finish();
    }
}
