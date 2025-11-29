package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13419g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.aa */
/* loaded from: classes5.dex */
public final class RunnableC13361aa implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46756a;

    /* renamed from: b */
    final /* synthetic */ StatSpecifyReportedInfo f46757b;

    /* renamed from: c */
    final /* synthetic */ StatAppMonitor f46758c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13361aa(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo, StatAppMonitor statAppMonitor) {
        this.f46756a = context;
        this.f46757b = statSpecifyReportedInfo;
        this.f46758c = statAppMonitor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        try {
            new C13377aq(new C13419g(this.f46756a, StatServiceImpl.m26375a(this.f46756a, false, this.f46757b), this.f46758c, this.f46757b)).m26335a();
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f46756a, th);
        }
    }
}
