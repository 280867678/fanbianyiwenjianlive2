package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.ai */
/* loaded from: classes5.dex */
public final class RunnableC13369ai implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46773a;

    /* renamed from: b */
    final /* synthetic */ StatSpecifyReportedInfo f46774b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13369ai(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46773a = context;
        this.f46774b = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        try {
            StatServiceImpl.stopSession();
            StatServiceImpl.m26375a(this.f46773a, true, this.f46774b);
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f46773a, th);
        }
    }
}
