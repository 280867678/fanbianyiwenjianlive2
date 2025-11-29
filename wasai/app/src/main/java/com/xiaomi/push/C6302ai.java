package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.xiaomi.push.ai */
/* loaded from: classes2.dex */
public class C6302ai {

    /* renamed from: a */
    private static volatile C6302ai f23990a;

    /* renamed from: a */
    private SharedPreferences f23991a;

    /* renamed from: a */
    private ScheduledThreadPoolExecutor f23994a = new ScheduledThreadPoolExecutor(1);

    /* renamed from: a */
    private Map<String, ScheduledFuture> f23993a = new HashMap();

    /* renamed from: a */
    private Object f23992a = new Object();

    /* renamed from: com.xiaomi.push.ai$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractRunnableC6303a implements Runnable {
        /* renamed from: a */
        public abstract String mo26299a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.ai$b */
    /* loaded from: classes2.dex */
    public static class RunnableC6304b implements Runnable {

        /* renamed from: a */
        AbstractRunnableC6303a f23995a;

        public RunnableC6304b(AbstractRunnableC6303a aVar) {
            this.f23995a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void mo2673a() {
        }

        /* renamed from: b */
        void mo2672b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mo2673a();
            this.f23995a.run();
            mo2672b();
        }
    }

    private C6302ai(Context context) {
        this.f23991a = context.getSharedPreferences("mipush_extra", 0);
    }

    /* renamed from: a */
    public static C6302ai m2687a(Context context) {
        if (f23990a == null) {
            synchronized (C6302ai.class) {
                if (f23990a == null) {
                    f23990a = new C6302ai(context);
                }
            }
        }
        return f23990a;
    }

    /* renamed from: a */
    private static String m2676a(String str) {
        return "last_job_time" + str;
    }

    /* renamed from: a */
    private ScheduledFuture m2686a(AbstractRunnableC6303a aVar) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f23992a) {
            scheduledFuture = this.f23993a.get(aVar.mo26299a());
        }
        return scheduledFuture;
    }

    /* renamed from: a */
    public void m2678a(Runnable runnable) {
        m2677a(runnable, 0);
    }

    /* renamed from: a */
    public void m2677a(Runnable runnable, int i) {
        this.f23994a.schedule(runnable, i, TimeUnit.SECONDS);
    }

    /* renamed from: a */
    public boolean m2685a(AbstractRunnableC6303a aVar) {
        return m2674b(aVar, 0);
    }

    /* renamed from: a */
    public boolean m2684a(AbstractRunnableC6303a aVar, int i) {
        return m2683a(aVar, i, 0);
    }

    /* renamed from: a */
    public boolean m2683a(AbstractRunnableC6303a aVar, int i, int i2) {
        return m2682a(aVar, i, i2, false);
    }

    /* renamed from: a */
    public boolean m2682a(AbstractRunnableC6303a aVar, int i, int i2, boolean z) {
        if (aVar == null || m2686a(aVar) != null) {
            return false;
        }
        String a = m2676a(aVar.mo26299a());
        C6305aj ajVar = new C6305aj(this, aVar, z, a);
        if (!z) {
            long abs = Math.abs(System.currentTimeMillis() - this.f23991a.getLong(a, 0L)) / 1000;
            if (abs < i - i2) {
                i2 = (int) (i - abs);
            }
        }
        try {
            ScheduledFuture<?> scheduleAtFixedRate = this.f23994a.scheduleAtFixedRate(ajVar, i2, i, TimeUnit.SECONDS);
            synchronized (this.f23992a) {
                this.f23993a.put(aVar.mo26299a(), scheduleAtFixedRate);
            }
            return true;
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
            return true;
        }
    }

    /* renamed from: a */
    public boolean m2675a(String str) {
        synchronized (this.f23992a) {
            ScheduledFuture scheduledFuture = this.f23993a.get(str);
            if (scheduledFuture == null) {
                return false;
            }
            this.f23993a.remove(str);
            return scheduledFuture.cancel(false);
        }
    }

    /* renamed from: b */
    public boolean m2674b(AbstractRunnableC6303a aVar, int i) {
        if (aVar == null || m2686a(aVar) != null) {
            return false;
        }
        ScheduledFuture<?> schedule = this.f23994a.schedule(new C6306ak(this, aVar), i, TimeUnit.SECONDS);
        synchronized (this.f23992a) {
            this.f23993a.put(aVar.mo26299a(), schedule);
        }
        return true;
    }
}
