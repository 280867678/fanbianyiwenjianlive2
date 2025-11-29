package com.alipay.sdk.util;

import android.app.Activity;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.util.o */
public final class RunnableC1000o implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f1085a;

    RunnableC1000o(Activity activity) {
        this.f1085a = activity;
    }

    public void run() {
        this.f1085a.finish();
    }
}
