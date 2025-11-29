package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.StatLogger;
import java.lang.Thread;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.l */
/* loaded from: classes5.dex */
public final class RunnableC13430l implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46985a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13430l(Context context) {
        this.f46985a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        StatLogger statLogger;
        context = StatServiceImpl.f46741t;
        C13360a.m26352a(context).m26342h();
        C13404l.m26250a(this.f46985a, true);
        C13381au.m26324a(this.f46985a);
        C13427i.m26159b(this.f46985a);
        Thread.UncaughtExceptionHandler unused = StatServiceImpl.f46739r = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new C13375ao());
        if (StatConfig.getStatSendStrategy() == StatReportStrategy.APP_LAUNCH) {
            StatServiceImpl.commitEvents(this.f46985a, -1);
        }
        if (StatConfig.isDebugEnable()) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26288d("Init MTA StatService success.");
        }
    }
}
