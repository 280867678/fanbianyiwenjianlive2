package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13414b;
import com.tencent.wxop.stat.event.C13415c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.s */
/* loaded from: classes5.dex */
public final class RunnableC13437s implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46998a;

    /* renamed from: b */
    final /* synthetic */ StatSpecifyReportedInfo f46999b;

    /* renamed from: c */
    final /* synthetic */ C13415c f47000c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13437s(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo, C13415c cVar) {
        this.f46998a = context;
        this.f46999b = statSpecifyReportedInfo;
        this.f47000c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        try {
            C13414b bVar = new C13414b(this.f46998a, StatServiceImpl.m26375a(this.f46998a, false, this.f46999b), this.f47000c.f46938a, this.f46999b);
            bVar.m26182b().f46939b = this.f47000c.f46939b;
            new C13377aq(bVar).m26335a();
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f46998a, th);
        }
    }
}
