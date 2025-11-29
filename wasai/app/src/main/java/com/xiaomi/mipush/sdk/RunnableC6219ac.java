package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.ac */
/* loaded from: classes2.dex */
public final class RunnableC6219ac implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f23810a;

    /* renamed from: b */
    final /* synthetic */ Intent f23811b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6219ac(Context context, Intent intent) {
        this.f23810a = context;
        this.f23811b = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        PushMessageHandler.m3049b(this.f23810a, this.f23811b);
    }
}
