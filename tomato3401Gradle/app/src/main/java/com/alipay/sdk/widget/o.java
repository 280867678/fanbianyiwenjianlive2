package com.alipay.sdk.widget;

import android.content.DialogInterface;
import com.alipay.sdk.app.j;
import com.alipay.sdk.sys.a;

/* loaded from: classes2.dex */
class o implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ n f425a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(n nVar) {
        this.f425a = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        a aVar;
        this.f425a.f423a.cancel();
        aVar = this.f425a.f424b.w;
        com.alipay.sdk.app.statistic.a.a(aVar, "net", "SSLDenied", "2");
        j.a(j.c());
        this.f425a.f424b.f415a.finish();
    }
}
