package com.alipay.sdk.util;

import android.app.Activity;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class o implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Activity f394a;

    public o(Activity activity) {
        this.f394a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f394a.finish();
    }
}
