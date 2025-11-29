package com.alipay.sdk.app;

/* renamed from: com.alipay.sdk.app.h */
/* loaded from: classes.dex */
final class RunnableC1878h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f8214a;

    /* renamed from: b */
    final /* synthetic */ boolean f8215b;

    /* renamed from: c */
    final /* synthetic */ H5PayCallback f8216c;

    /* renamed from: d */
    final /* synthetic */ PayTask f8217d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1878h(PayTask payTask, String str, boolean z, H5PayCallback h5PayCallback) {
        this.f8217d = payTask;
        this.f8214a = str;
        this.f8215b = z;
        this.f8216c = h5PayCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8216c.onPayResult(this.f8217d.h5Pay(this.f8214a, this.f8215b));
    }
}
