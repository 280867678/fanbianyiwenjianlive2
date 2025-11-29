package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.xiaomi.push.m */
/* loaded from: classes3.dex */
public class C17088m {

    /* renamed from: a */
    private static volatile C17088m f54430a;

    /* renamed from: b */
    private ScheduledThreadPoolExecutor f54431b = new ScheduledThreadPoolExecutor(1);

    /* renamed from: c */
    private Map<String, ScheduledFuture> f54432c = new HashMap();

    /* renamed from: d */
    private Object f54433d = new Object();

    /* renamed from: e */
    private SharedPreferences f54434e;

    /* renamed from: com.xiaomi.push.m$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractRunnableC17089a implements Runnable {
        /* renamed from: a */
        public abstract String mo19187a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.m$b */
    /* loaded from: classes3.dex */
    public static class RunnableC17090b implements Runnable {

        /* renamed from: a */
        AbstractRunnableC17089a f54435a;

        public RunnableC17090b(AbstractRunnableC17089a aVar) {
            this.f54435a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void mo19599a() {
        }

        /* renamed from: b */
        void mo19598b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            mo19599a();
            this.f54435a.run();
            mo19598b();
        }
    }

    private C17088m(Context context) {
        this.f54434e = context.getSharedPreferences("mipush_extra", 0);
    }

    /* renamed from: a */
    public static C17088m m19613a(Context context) {
        if (f54430a == null) {
            synchronized (C17088m.class) {
                if (f54430a == null) {
                    f54430a = new C17088m(context);
                }
            }
        }
        return f54430a;
    }

    /* renamed from: b */
    private static String m19601b(String str) {
        return "last_job_time" + str;
    }

    /* renamed from: b */
    private ScheduledFuture m19604b(AbstractRunnableC17089a aVar) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f54433d) {
            scheduledFuture = this.f54432c.get(aVar.mo19187a());
        }
        return scheduledFuture;
    }

    /* renamed from: a */
    public void m19607a(Runnable runnable) {
        m19606a(runnable, 0);
    }

    /* renamed from: a */
    public void m19606a(Runnable runnable, int i) {
        this.f54431b.schedule(runnable, i, TimeUnit.SECONDS);
    }

    /* renamed from: a */
    public boolean m19612a(AbstractRunnableC17089a aVar) {
        return m19603b(aVar, 0);
    }

    /* renamed from: a */
    public boolean m19611a(AbstractRunnableC17089a aVar, int i) {
        return m19610a(aVar, i, 0);
    }

    /* renamed from: a */
    public boolean m19610a(AbstractRunnableC17089a aVar, int i, int i2) {
        return m19609a(aVar, i, i2, false);
    }

    /* renamed from: a */
    public boolean m19609a(AbstractRunnableC17089a aVar, int i, int i2, boolean z) {
        if (aVar == null || m19604b(aVar) != null) {
            return false;
        }
        String b = m19601b(aVar.mo19187a());
        C17091n nVar = new C17091n(this, aVar, z, b);
        if (!z) {
            long abs = Math.abs(System.currentTimeMillis() - this.f54434e.getLong(b, 0L)) / 1000;
            if (abs < i - i2) {
                i2 = (int) (i - abs);
            }
        }
        try {
            ScheduledFuture<?> scheduleAtFixedRate = this.f54431b.scheduleAtFixedRate(nVar, i2, i, TimeUnit.SECONDS);
            synchronized (this.f54433d) {
                this.f54432c.put(aVar.mo19187a(), scheduleAtFixedRate);
            }
            return true;
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
            return true;
        }
    }

    /* renamed from: a */
    public boolean m19605a(String str) {
        synchronized (this.f54433d) {
            ScheduledFuture scheduledFuture = this.f54432c.get(str);
            if (scheduledFuture == null) {
                return false;
            }
            this.f54432c.remove(str);
            return scheduledFuture.cancel(false);
        }
    }

    /* renamed from: b */
    public boolean m19603b(AbstractRunnableC17089a aVar, int i) {
        if (aVar == null || m19604b(aVar) != null) {
            return false;
        }
        ScheduledFuture<?> schedule = this.f54431b.schedule(new C17093p(this, aVar), i, TimeUnit.SECONDS);
        synchronized (this.f54433d) {
            this.f54432c.put(aVar.mo19187a(), schedule);
        }
        return true;
    }
}
