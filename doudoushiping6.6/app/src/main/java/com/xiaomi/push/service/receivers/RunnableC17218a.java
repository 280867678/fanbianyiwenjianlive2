package com.xiaomi.push.service.receivers;

import android.content.Context;

/* renamed from: com.xiaomi.push.service.receivers.a */
/* loaded from: classes3.dex */
class RunnableC17218a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f54806a;

    /* renamed from: b */
    final /* synthetic */ NetworkStatusReceiver f54807b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC17218a(NetworkStatusReceiver networkStatusReceiver, Context context) {
        this.f54807b = networkStatusReceiver;
        this.f54806a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f54807b.m19105a(this.f54806a);
    }
}
