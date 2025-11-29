package com.alipay.sdk.app;

import android.app.Activity;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2783a;
import com.alipay.sdk.util.C2788e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.app.g */
/* loaded from: classes2.dex */
public class RunnableC2740g implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f5537a;

    /* renamed from: b */
    final /* synthetic */ boolean f5538b;

    /* renamed from: c */
    final /* synthetic */ H5PayCallback f5539c;

    /* renamed from: d */
    final /* synthetic */ PayTask f5540d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2740g(PayTask payTask, String str, boolean z, H5PayCallback h5PayCallback) {
        this.f5540d = payTask;
        this.f5537a = str;
        this.f5538b = z;
        this.f5539c = h5PayCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity;
        activity = this.f5540d.f5430b;
        C2783a h5Pay = this.f5540d.h5Pay(new C2773a(activity, this.f5537a, "payInterceptorWithUrl"), this.f5537a, this.f5538b);
        C2788e.m66576b(C2719a.f5359x, "inc finished: " + h5Pay.m66595b());
        this.f5539c.onPayResult(h5Pay);
    }
}
