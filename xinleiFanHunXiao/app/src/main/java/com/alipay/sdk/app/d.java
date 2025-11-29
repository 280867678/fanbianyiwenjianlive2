package com.alipay.sdk.app;

import android.content.DialogInterface;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.a;

/* loaded from: classes.dex */
class d implements DialogInterface.OnClickListener {
    final /* synthetic */ c a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar) {
        this.a = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        a aVar;
        this.a.b.cancel();
        aVar = this.a.c.c;
        com.alipay.sdk.app.statistic.a.a(aVar, c.a, c.t, "1");
        j.a(j.c());
        this.a.a.finish();
    }
}
