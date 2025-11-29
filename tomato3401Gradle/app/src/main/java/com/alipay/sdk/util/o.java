package com.alipay.sdk.util;

import android.app.Activity;

/* loaded from: classes2.dex */
final class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Activity f410a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Activity activity) {
        this.f410a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f410a.finish();
    }
}
