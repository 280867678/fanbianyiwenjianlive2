package com.alipay.sdk.app;

import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.H5PayResultModel;
import com.alipay.sdk.util.c;

class g implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ boolean b;
    final /* synthetic */ H5PayCallback c;
    final /* synthetic */ PayTask d;

    g(PayTask payTask, String str, boolean z, H5PayCallback h5PayCallback) {
        this.d = payTask;
        this.a = str;
        this.b = z;
        this.c = h5PayCallback;
    }

    public void run() {
        H5PayResultModel h5Pay = this.d.h5Pay(new a(this.d.b, this.a, "payInterceptorWithUrl"), this.a, this.b);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("inc finished: ");
        stringBuilder.append(h5Pay.getResultCode());
        c.b(com.alipay.sdk.cons.a.x, stringBuilder.toString());
        this.c.onPayResult(h5Pay);
    }
}
