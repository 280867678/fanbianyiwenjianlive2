package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13416d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.r */
/* loaded from: classes5.dex */
public final class RunnableC13436r implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Throwable f46995a;

    /* renamed from: b */
    final /* synthetic */ Context f46996b;

    /* renamed from: c */
    final /* synthetic */ StatSpecifyReportedInfo f46997c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13436r(Throwable th, Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46995a = th;
        this.f46996b = context;
        this.f46997c = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        if (this.f46995a == null) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.error("The Throwable error message of StatService.reportException() can not be null!");
            return;
        }
        Context context = this.f46996b;
        new C13377aq(new C13416d(context, StatServiceImpl.m26375a(context, false, this.f46997c), 1, this.f46995a, this.f46997c)).m26335a();
    }
}
