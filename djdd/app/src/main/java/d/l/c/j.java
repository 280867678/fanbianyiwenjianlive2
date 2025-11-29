package d.l.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.SparseArray;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class j {

    /* renamed from: e  reason: collision with root package name */
    private static volatile j f10376e;

    /* renamed from: a  reason: collision with root package name */
    private ScheduledThreadPoolExecutor f10377a = new ScheduledThreadPoolExecutor(1);

    /* renamed from: b  reason: collision with root package name */
    private SparseArray<ScheduledFuture> f10378b = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    private Object f10379c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private SharedPreferences f10380d;

    /* loaded from: classes.dex */
    public static abstract class a implements Runnable {
        /* renamed from: a */
        public abstract int mo6002a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        a f10381a;

        public b(a aVar) {
            this.f10381a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
        }

        void b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
            this.f10381a.run();
            b();
        }
    }

    private j(Context context) {
        this.f10380d = context.getSharedPreferences("mipush_extra", 0);
    }

    public static j a(Context context) {
        if (f10376e == null) {
            synchronized (j.class) {
                if (f10376e == null) {
                    f10376e = new j(context);
                }
            }
        }
        return f10376e;
    }

    private static String a(int i2) {
        return "last_job_time" + i2;
    }

    private ScheduledFuture a(a aVar) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f10379c) {
            scheduledFuture = this.f10378b.get(aVar.mo6002a());
        }
        return scheduledFuture;
    }

    public void a(Runnable runnable) {
        a(runnable, 0);
    }

    public void a(Runnable runnable, int i2) {
        this.f10377a.schedule(runnable, i2, TimeUnit.SECONDS);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5747a(int i2) {
        synchronized (this.f10379c) {
            ScheduledFuture scheduledFuture = this.f10378b.get(i2);
            if (scheduledFuture == null) {
                return false;
            }
            this.f10378b.remove(i2);
            return scheduledFuture.cancel(false);
        }
    }

    public boolean a(a aVar, int i2) {
        return a(aVar, i2, 0);
    }

    public boolean a(a aVar, int i2, int i3) {
        if (aVar == null || a(aVar) != null) {
            return false;
        }
        String a2 = a(aVar.mo6002a());
        k kVar = new k(this, aVar, a2);
        long abs = Math.abs(System.currentTimeMillis() - this.f10380d.getLong(a2, 0L)) / 1000;
        if (abs < i2 - i3) {
            i3 = (int) (i2 - abs);
        }
        ScheduledFuture<?> scheduleAtFixedRate = this.f10377a.scheduleAtFixedRate(kVar, i3, i2, TimeUnit.SECONDS);
        synchronized (this.f10379c) {
            this.f10378b.put(aVar.mo6002a(), scheduleAtFixedRate);
        }
        return true;
    }

    public boolean b(a aVar, int i2) {
        if (aVar == null || a(aVar) != null) {
            return false;
        }
        ScheduledFuture<?> schedule = this.f10377a.schedule(new l(this, aVar), i2, TimeUnit.SECONDS);
        synchronized (this.f10379c) {
            this.f10378b.put(aVar.mo6002a(), schedule);
        }
        return true;
    }
}
