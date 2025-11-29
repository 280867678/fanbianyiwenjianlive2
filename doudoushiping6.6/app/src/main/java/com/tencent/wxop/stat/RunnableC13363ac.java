package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13414b;
import com.tencent.wxop.stat.event.C13415c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.ac */
/* loaded from: classes5.dex */
public final class RunnableC13363ac implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46759a;

    /* renamed from: b */
    final /* synthetic */ StatSpecifyReportedInfo f46760b;

    /* renamed from: c */
    final /* synthetic */ C13415c f46761c;

    /* renamed from: d */
    final /* synthetic */ int f46762d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13363ac(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo, C13415c cVar, int i) {
        this.f46759a = context;
        this.f46760b = statSpecifyReportedInfo;
        this.f46761c = cVar;
        this.f46762d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        try {
            C13414b bVar = new C13414b(this.f46759a, StatServiceImpl.m26375a(this.f46759a, false, this.f46760b), this.f46761c.f46938a, this.f46760b);
            bVar.m26182b().f46940c = this.f46761c.f46940c;
            Long valueOf = Long.valueOf(this.f46762d);
            bVar.m26183a(Long.valueOf(valueOf.longValue() <= 0 ? 1L : valueOf.longValue()).longValue());
            new C13377aq(bVar).m26335a();
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f46759a, th);
        }
    }
}
