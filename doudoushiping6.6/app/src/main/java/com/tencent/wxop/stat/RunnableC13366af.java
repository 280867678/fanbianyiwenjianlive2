package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.af */
/* loaded from: classes5.dex */
public final class RunnableC13366af implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46766a;

    /* renamed from: b */
    final /* synthetic */ Map f46767b;

    /* renamed from: c */
    final /* synthetic */ StatSpecifyReportedInfo f46768c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13366af(Context context, Map map, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46766a = context;
        this.f46767b = map;
        this.f46768c = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        try {
            new Thread(new RunnableC13376ap(this.f46766a, this.f46767b, this.f46768c), "NetworkMonitorTask").start();
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f46766a, th);
        }
    }
}
