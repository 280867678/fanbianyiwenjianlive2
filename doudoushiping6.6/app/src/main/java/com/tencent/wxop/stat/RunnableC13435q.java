package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.C13416d;
import com.tencent.wxop.stat.event.C13420h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.q */
/* loaded from: classes5.dex */
public final class RunnableC13435q implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46993a;

    /* renamed from: b */
    final /* synthetic */ Throwable f46994b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13435q(Context context, Throwable th) {
        this.f46993a = context;
        this.f46994b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        try {
            if (StatConfig.isEnableStatService()) {
                new C13377aq(new C13416d(this.f46993a, StatServiceImpl.m26375a(this.f46993a, false, (StatSpecifyReportedInfo) null), 99, this.f46994b, C13420h.f46961a)).m26335a();
            }
        } catch (Throwable th) {
            statLogger = StatServiceImpl.f46738q;
            statLogger.m26287e("reportSdkSelfException error: " + th);
        }
    }
}
