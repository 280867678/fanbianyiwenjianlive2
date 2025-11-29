package com.alipay.sdk.app;

import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.H5PayResultModel;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.app.g */
public class RunnableC0939g implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f938a;

    /* renamed from: b */
    final /* synthetic */ boolean f939b;

    /* renamed from: c */
    final /* synthetic */ H5PayCallback f940c;

    /* renamed from: d */
    final /* synthetic */ PayTask f941d;

    RunnableC0939g(PayTask payTask, String str, boolean z, H5PayCallback h5PayCallback) {
        this.f941d = payTask;
        this.f938a = str;
        this.f939b = z;
        this.f940c = h5PayCallback;
    }

    public void run() {
        H5PayResultModel h5Pay = this.f941d.h5Pay(new C0978a(this.f941d.f919b, this.f938a, "payInterceptorWithUrl"), this.f938a, this.f939b);
        C0986c.m1319b("mspl", "inc finished: " + h5Pay.getResultCode());
        this.f940c.onPayResult(h5Pay);
    }
}
