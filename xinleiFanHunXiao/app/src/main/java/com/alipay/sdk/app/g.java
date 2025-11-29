package com.alipay.sdk.app;

import android.app.Activity;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.H5PayResultModel;
import com.alipay.sdk.util.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ boolean b;
    final /* synthetic */ H5PayCallback c;
    final /* synthetic */ PayTask d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(PayTask payTask, String str, boolean z, H5PayCallback h5PayCallback) {
        this.d = payTask;
        this.a = str;
        this.b = z;
        this.c = h5PayCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity;
        activity = this.d.b;
        H5PayResultModel h5Pay = this.d.h5Pay(new a(activity, this.a, "payInterceptorWithUrl"), this.a, this.b);
        c.b(com.alipay.sdk.cons.a.x, "inc finished: " + h5Pay.getResultCode());
        this.c.onPayResult(h5Pay);
    }
}
