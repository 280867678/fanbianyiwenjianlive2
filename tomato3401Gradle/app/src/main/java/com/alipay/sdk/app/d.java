package com.alipay.sdk.app;

import android.content.DialogInterface;
import com.alipay.sdk.sys.a;

/* loaded from: classes2.dex */
class d implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ c f360a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar) {
        this.f360a = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        a aVar;
        this.f360a.f359b.cancel();
        aVar = this.f360a.c.c;
        com.alipay.sdk.app.statistic.a.a(aVar, "net", "SSLDenied", "1");
        j.a(j.c());
        this.f360a.f358a.finish();
    }
}
