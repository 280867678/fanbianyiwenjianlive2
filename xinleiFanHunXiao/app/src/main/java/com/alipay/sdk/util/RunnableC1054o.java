package com.alipay.sdk.util;

import android.app.Activity;

/* renamed from: com.alipay.sdk.util.o */
/* loaded from: classes.dex */
final class RunnableC1054o implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f672a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1054o(Activity activity) {
        this.f672a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f672a.finish();
    }
}
