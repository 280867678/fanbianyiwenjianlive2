package com.alipay.sdk.app;

import android.app.Activity;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.H5PayResultModel;
import com.alipay.sdk.util.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f346a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ boolean f347b;
    final /* synthetic */ H5PayCallback c;
    final /* synthetic */ PayTask d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(PayTask payTask, String str, boolean z, H5PayCallback h5PayCallback) {
        this.d = payTask;
        this.f346a = str;
        this.f347b = z;
        this.c = h5PayCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity;
        activity = this.d.f337b;
        H5PayResultModel h5Pay = this.d.h5Pay(new a(activity, this.f346a, "payInterceptorWithUrl"), this.f346a, this.f347b);
        c.b("mspl", "inc finished: " + h5Pay.getResultCode());
        this.c.onPayResult(h5Pay);
    }
}
