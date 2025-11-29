package d.k.a.d.a.g;

import android.net.TrafficStats;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.ss.android.socialbase.downloader.downloader.b;
import d.k.a.d.a.i.d;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: DeviceBandwidthSampler.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: e  reason: collision with root package name */
    private static final String f9857e = "a";

    /* renamed from: f  reason: collision with root package name */
    private static long f9858f = -1;

    /* renamed from: g  reason: collision with root package name */
    private static volatile a f9859g;

    /* renamed from: a  reason: collision with root package name */
    private final g f9860a = g.b();

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f9861b = new AtomicInteger();

    /* renamed from: c  reason: collision with root package name */
    private final HandlerC0304a f9862c;

    /* renamed from: d  reason: collision with root package name */
    private long f9863d;

    /* compiled from: DeviceBandwidthSampler.java */
    /* renamed from: d.k.a.d.a.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private class HandlerC0304a extends Handler {
        public HandlerC0304a(Looper looper) {
            super(looper);
        }

        public void a() {
            sendEmptyMessage(1);
        }

        public void b() {
            removeMessages(1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                a.this.c();
                sendEmptyMessageDelayed(1, 1000L);
            }
        }
    }

    private a() {
        HandlerThread handlerThread = new HandlerThread("ParseThread");
        handlerThread.start();
        this.f9862c = new HandlerC0304a(handlerThread.getLooper());
    }

    public static a e() {
        if (f9859g == null) {
            synchronized (a.class) {
                if (f9859g == null) {
                    f9859g = new a();
                }
            }
        }
        return f9859g;
    }

    public static long f() {
        return TrafficStats.getTotalRxBytes() - TrafficStats.getMobileRxBytes();
    }

    public void a() {
        try {
            if (this.f9861b.getAndIncrement() == 0) {
                if (d.k.a.d.a.e.a.a()) {
                    d.k.a.d.a.e.a.b(f9857e, "startSampling");
                }
                this.f9862c.a();
                this.f9863d = SystemClock.uptimeMillis();
            }
        } catch (Throwable unused) {
        }
    }

    public void b() {
        try {
            if (this.f9861b.decrementAndGet() == 0) {
                if (d.k.a.d.a.e.a.a()) {
                    d.k.a.d.a.e.a.b(f9857e, "stopSampling");
                }
                this.f9862c.b();
                d();
            }
        } catch (Throwable unused) {
        }
    }

    protected void c() {
        long j2;
        try {
            if (d.a(b.y())) {
                j2 = f();
            } else {
                j2 = TrafficStats.getMobileRxBytes();
            }
            long j3 = j2 - f9858f;
            if (f9858f >= 0) {
                synchronized (this) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    this.f9860a.a(j3, uptimeMillis - this.f9863d);
                    this.f9863d = uptimeMillis;
                }
            }
            f9858f = j2;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    protected void d() {
        c();
        f9858f = -1L;
    }
}
