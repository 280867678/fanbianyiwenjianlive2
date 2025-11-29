package com.alipay.sdk.app;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import com.alipay.sdk.app.statistic.a;
import com.alipay.sdk.app.statistic.c;

class d implements OnClickListener {
    final /* synthetic */ c a;

    d(c cVar) {
        this.a = cVar;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.b.cancel();
        a.a(this.a.c.c, c.a, c.t, "1");
        j.a(j.c());
        this.a.a.finish();
    }
}
