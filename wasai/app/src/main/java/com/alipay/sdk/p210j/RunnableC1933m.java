package com.alipay.sdk.p210j;

import android.app.Activity;

/* renamed from: com.alipay.sdk.j.m */
/* loaded from: classes.dex */
final class RunnableC1933m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f8336a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1933m(Activity activity) {
        this.f8336a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8336a.finish();
    }
}
