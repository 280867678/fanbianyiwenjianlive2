package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.StatLogger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.aj */
/* loaded from: classes5.dex */
public final class RunnableC13370aj implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46775a;

    /* renamed from: b */
    final /* synthetic */ StatSpecifyReportedInfo f46776b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13370aj(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46775a = context;
        this.f46776b = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        Context context = this.f46775a;
        if (context == null) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.error("The Context of StatService.onResume() can not be null!");
            return;
        }
        StatServiceImpl.trackBeginPage(context, C13404l.m26234f(context), this.f46776b);
    }
}
