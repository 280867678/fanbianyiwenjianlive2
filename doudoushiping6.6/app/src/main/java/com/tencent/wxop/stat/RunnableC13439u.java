package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13414b;
import com.tencent.wxop.stat.event.C13415c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.u */
/* loaded from: classes5.dex */
public final class RunnableC13439u implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f47001a;

    /* renamed from: b */
    final /* synthetic */ StatSpecifyReportedInfo f47002b;

    /* renamed from: c */
    final /* synthetic */ C13415c f47003c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13439u(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo, C13415c cVar) {
        this.f47001a = context;
        this.f47002b = statSpecifyReportedInfo;
        this.f47003c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        try {
            C13414b bVar = new C13414b(this.f47001a, StatServiceImpl.m26375a(this.f47001a, false, this.f47002b), this.f47003c.f46938a, this.f47002b);
            bVar.m26182b().f46940c = this.f47003c.f46940c;
            new C13377aq(bVar).m26335a();
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f47001a, th);
        }
    }
}
