package com.xiaomi.push.service.receivers;

import android.content.Context;

/* renamed from: com.xiaomi.push.service.receivers.a */
/* loaded from: classes2.dex */
class RunnableC6740a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f26091a;

    /* renamed from: a */
    final /* synthetic */ NetworkStatusReceiver f26092a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6740a(NetworkStatusReceiver networkStatusReceiver, Context context) {
        this.f26092a = networkStatusReceiver;
        this.f26091a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f26092a.m441a(this.f26091a);
    }
}
