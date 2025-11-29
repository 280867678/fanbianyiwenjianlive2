package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.ae */
/* loaded from: classes5.dex */
public final class RunnableC13365ae implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46765a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13365ae(Context context) {
        this.f46765a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        try {
            new Thread(new RunnableC13376ap(this.f46765a, null, null), "NetworkMonitorTask").start();
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f46765a, th);
        }
    }
}
