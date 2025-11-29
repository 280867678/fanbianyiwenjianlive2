package com.alipay.sdk.widget;

import android.content.DialogInterface;
import com.alipay.sdk.app.j;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.a;

/* loaded from: classes.dex */
class o implements DialogInterface.OnClickListener {
    final /* synthetic */ n a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(n nVar) {
        this.a = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        a aVar;
        this.a.a.cancel();
        aVar = this.a.b.w;
        com.alipay.sdk.app.statistic.a.a(aVar, c.a, c.t, "2");
        j.a(j.c());
        this.a.b.a.finish();
    }
}
