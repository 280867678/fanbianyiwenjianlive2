package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.StatLogger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.m */
/* loaded from: classes5.dex */
public final class RunnableC13431m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46986a;

    /* renamed from: b */
    final /* synthetic */ StatSpecifyReportedInfo f46987b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13431m(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46986a = context;
        this.f46987b = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        Context context = this.f46986a;
        if (context == null) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.error("The Context of StatService.onPause() can not be null!");
            return;
        }
        StatServiceImpl.trackEndPage(context, C13404l.m26234f(context), this.f46987b);
    }
}
