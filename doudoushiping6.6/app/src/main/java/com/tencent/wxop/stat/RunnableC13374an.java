package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.an */
/* loaded from: classes5.dex */
public final class RunnableC13374an implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46786a;

    /* renamed from: b */
    final /* synthetic */ StatSpecifyReportedInfo f46787b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13374an(Context context, StatSpecifyReportedInfo statSpecifyReportedInfo) {
        this.f46786a = context;
        this.f46787b = statSpecifyReportedInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        try {
            StatServiceImpl.m26375a(this.f46786a, false, this.f46787b);
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26286e(th);
        }
    }
}
