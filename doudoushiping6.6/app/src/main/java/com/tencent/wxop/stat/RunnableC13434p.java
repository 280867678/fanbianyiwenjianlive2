package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13416d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.p */
/* loaded from: classes5.dex */
public final class RunnableC13434p implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f46990a;

    /* renamed from: b */
    final /* synthetic */ Context f46991b;

    /* renamed from: c */
    final /* synthetic */ StatSpecifyReportedInfo f46992c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13434p(String str, Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46990a = str;
        this.f46991b = context;
        this.f46992c = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        StatLogger statLogger2;
        try {
            if (StatServiceImpl.m26374a(this.f46990a)) {
                statLogger2 = StatServiceImpl.f46738q;
                statLogger2.error("Error message in StatService.reportError() is empty.");
                return;
            }
            new C13377aq(new C13416d(this.f46991b, StatServiceImpl.m26375a(this.f46991b, false, this.f46992c), this.f46990a, 0, StatConfig.getMaxReportEventLength(), null, this.f46992c)).m26335a();
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
            StatServiceImpl.m26376a(this.f46991b, th);
        }
    }
}
