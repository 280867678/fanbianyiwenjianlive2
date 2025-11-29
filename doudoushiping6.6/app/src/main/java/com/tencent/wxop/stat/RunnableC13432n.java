package com.tencent.wxop.stat;

import android.content.Context;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.StatLogger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.n */
/* loaded from: classes5.dex */
public final class RunnableC13432n implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46988a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13432n(Context context) {
        this.f46988a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatLogger statLogger;
        StatLogger statLogger2;
        Context context = this.f46988a;
        if (context == null) {
            statLogger2 = StatServiceImpl.f46738q;
            statLogger2.error("The Context of StatService.onStop() can not be null!");
            return;
        }
        StatServiceImpl.flushDataToDB(context);
        if (!StatServiceImpl.m26381a()) {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (C13404l.m26212z(this.f46988a)) {
                if (StatConfig.isDebugEnable()) {
                    statLogger = StatServiceImpl.f46738q;
                    statLogger.m26285i("onStop isBackgroundRunning flushDataToDB");
                }
                StatServiceImpl.commitEvents(this.f46988a, -1);
            }
        }
    }
}
