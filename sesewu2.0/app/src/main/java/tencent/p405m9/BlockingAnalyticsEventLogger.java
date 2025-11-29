package tencent.p405m9;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import tencent.p374l9.Logger;

/* renamed from: tencent.m9.c */
/* loaded from: classes.dex */
public class BlockingAnalyticsEventLogger implements AnalyticsEventReceiver, AnalyticsEventLogger {

    /* renamed from: a */
    public final CrashlyticsOriginAnalyticsEventLogger f13715a;

    /* renamed from: b */
    public final Object f13716b = new Object();

    /* renamed from: c */
    public CountDownLatch f13717c;

    public BlockingAnalyticsEventLogger(CrashlyticsOriginAnalyticsEventLogger eVar, int i, TimeUnit timeUnit) {
        this.f13715a = eVar;
    }

    @Override // tencent.p405m9.AnalyticsEventLogger
    /* renamed from: a */
    public void mo7055a(String str, Bundle bundle) {
        synchronized (this.f13716b) {
            Logger fVar = Logger.f13258a;
            fVar.m7184e("Logging event " + str + " to Firebase Analytics with params " + bundle);
            this.f13717c = new CountDownLatch(1);
            this.f13715a.f13719a.mo8435b("clx", str, bundle);
            fVar.m7184e("Awaiting app exception callback from Analytics...");
            try {
                if (this.f13717c.await(500, TimeUnit.MILLISECONDS)) {
                    fVar.m7184e("App exception callback received from Analytics listener.");
                } else {
                    fVar.m7183f("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                }
            } catch (InterruptedException unused) {
                Logger.f13258a.m7186c("Interrupted while awaiting app exception callback from Analytics listener.");
            }
            this.f13717c = null;
        }
    }

    @Override // tencent.p405m9.AnalyticsEventReceiver
    /* renamed from: b */
    public void mo7057b(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f13717c;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
