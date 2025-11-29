package com.alipay.sdk.app;

import android.app.Activity;

/* renamed from: com.alipay.sdk.app.f */
/* loaded from: classes.dex */
final class RunnableC0988f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f300a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC0988f(Activity activity) {
        this.f300a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f300a.finish();
    }
}
