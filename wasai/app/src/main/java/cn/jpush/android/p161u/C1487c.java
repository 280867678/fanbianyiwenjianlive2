package cn.jpush.android.p161u;

import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import com.p416ut.device.AidConstants;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.jpush.android.u.c */
/* loaded from: classes.dex */
public class C1487c {

    /* renamed from: a */
    private static volatile C1487c f7146a;

    /* renamed from: b */
    private static AtomicInteger f7147b = new AtomicInteger(0);

    /* renamed from: c */
    private long f7148c = 0;

    /* renamed from: d */
    private AbstractC1490e f7149d = new AbstractC1490e() { // from class: cn.jpush.android.u.c.1
        @Override // cn.jpush.android.p161u.AbstractC1490e
        /* renamed from: a */
        public void mo17755a(Message message) {
            Logger.m18398d("InAppPeriodWorker", "time is up, next period=" + C1484b.m17793a().m17776e());
            C1487c.this.m17762d(JPushConstants.mApplicationContext);
        }
    };

    private C1487c() {
    }

    /* renamed from: a */
    public static C1487c m17769a() {
        if (f7146a == null) {
            synchronized (C1487c.class) {
                if (f7146a == null) {
                    f7146a = new C1487c();
                }
            }
        }
        return f7146a;
    }

    /* renamed from: b */
    private void m17764b(Context context) {
        C1491f.m17754a().m17752a(8000, C1484b.m17793a().m17778d() * AidConstants.EVENT_REQUEST_STARTED, this.f7149d);
    }

    /* renamed from: c */
    private void m17763c(Context context) {
        this.f7148c = SystemClock.elapsedRealtime();
        if (!C1352a.m18471d(context)) {
            C1484b.m17793a().m17781c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m17762d(Context context) {
        Logger.m18398d("InAppPeriodWorker", "periodTask...");
        m17763c(context);
        C1484b.m17793a().m17789a(context, "tcp_rtc", false, 0L);
    }

    /* renamed from: a */
    public void m17768a(Context context) {
        if (C1491f.m17754a().m17753a(8000)) {
            C1491f.m17754a().m17749b(8000);
        }
    }

    /* renamed from: a */
    public void m17767a(Context context, boolean z) {
        Logger.m18392i("InAppPeriodWorker", "PeriodWorker resume, reset: " + z);
        if (this.f7148c > 0 && SystemClock.elapsedRealtime() > this.f7148c + ((C1484b.m17793a().m17778d() + 5) * AidConstants.EVENT_REQUEST_STARTED)) {
            Logger.m18392i("InAppPeriodWorker", "schedule time is expired, execute now");
            m17764b(context);
            m17762d(context);
        } else if (z) {
            Logger.m18392i("InAppPeriodWorker", "force reset init send task and update interval...");
            m17764b(context);
            m17763c(context);
        } else {
            Logger.m18398d("InAppPeriodWorker", "need not change period task");
        }
    }

    /* renamed from: b */
    public void m17765b() {
        this.f7148c = SystemClock.elapsedRealtime();
        C1491f.m17754a().m17752a(8000, C1484b.m17793a().m17778d() * AidConstants.EVENT_REQUEST_STARTED, this.f7149d);
    }
}
