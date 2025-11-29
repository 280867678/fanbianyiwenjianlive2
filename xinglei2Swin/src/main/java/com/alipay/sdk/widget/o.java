package com.alipay.sdk.widget;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import com.alipay.sdk.app.j;
import com.alipay.sdk.app.statistic.a;
import com.alipay.sdk.app.statistic.c;

class o implements OnClickListener {
    final /* synthetic */ n a;

    o(n nVar) {
        this.a = nVar;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.a.cancel();
        a.a(this.a.b.w, c.a, c.t, "2");
        j.a(j.c());
        this.a.b.a.finish();
    }
}
