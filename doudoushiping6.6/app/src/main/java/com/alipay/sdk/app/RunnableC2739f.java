package com.alipay.sdk.app;

import android.app.Activity;

/* renamed from: com.alipay.sdk.app.f */
/* loaded from: classes2.dex */
final class RunnableC2739f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f5536a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2739f(Activity activity) {
        this.f5536a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5536a.finish();
    }
}
