package com.alipay.sdk.app;

import android.app.Activity;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.H5PayResultModel;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.app.g */
/* loaded from: classes.dex */
public class RunnableC0989g implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f301a;

    /* renamed from: b */
    final /* synthetic */ boolean f302b;

    /* renamed from: c */
    final /* synthetic */ H5PayCallback f303c;

    /* renamed from: d */
    final /* synthetic */ PayTask f304d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC0989g(PayTask payTask, String str, boolean z, H5PayCallback h5PayCallback) {
        this.f304d = payTask;
        this.f301a = str;
        this.f302b = z;
        this.f303c = h5PayCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity;
        activity = this.f304d.f280b;
        H5PayResultModel h5Pay = this.f304d.h5Pay(new C1031a(activity, this.f301a, "payInterceptorWithUrl"), this.f301a, this.f302b);
        C1040c.m2030b(C1001a.f431x, "inc finished: " + h5Pay.getResultCode());
        this.f303c.onPayResult(h5Pay);
    }
}
