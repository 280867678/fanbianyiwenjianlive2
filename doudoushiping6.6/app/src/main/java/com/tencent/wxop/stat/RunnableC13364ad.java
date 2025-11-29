package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.ad */
/* loaded from: classes5.dex */
public final class RunnableC13364ad implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46763a;

    /* renamed from: b */
    final /* synthetic */ int f46764b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13364ad(Context context, int i) {
        this.f46763a = context;
        this.f46764b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        try {
            StatServiceImpl.flushDataToDB(this.f46763a);
            C13381au.m26324a(this.f46763a).m26326a(this.f46764b);
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f46763a, th);
        }
    }
}
