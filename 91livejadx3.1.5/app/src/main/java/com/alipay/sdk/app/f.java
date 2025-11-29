package com.alipay.sdk.app;

import android.app.Activity;

/* loaded from: classes2.dex */
final class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Activity f345a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Activity activity) {
        this.f345a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f345a.finish();
    }
}
