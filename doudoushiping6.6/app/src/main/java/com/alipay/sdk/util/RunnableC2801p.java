package com.alipay.sdk.util;

import android.app.Activity;

/* renamed from: com.alipay.sdk.util.p */
/* loaded from: classes2.dex */
final class RunnableC2801p implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f5787a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2801p(Activity activity) {
        this.f5787a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5787a.finish();
    }
}
