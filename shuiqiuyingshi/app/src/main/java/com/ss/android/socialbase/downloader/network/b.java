package com.ss.android.socialbase.downloader.network;

import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: DeviceBandwidthSampler.java */
/* loaded from: classes6.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f4854a = false;

    /* renamed from: b  reason: collision with root package name */
    private static final String f4855b = "b";
    private static long g = -1;
    private static volatile b h;
    private final k c = k.a();
    private final AtomicInteger d = new AtomicInteger();
    private final a e = new a(com.ss.android.socialbase.downloader.h.e.a());
    private long f;

    public static b a() {
        if (h == null) {
            synchronized (b.class) {
                if (h == null) {
                    h = new b();
                }
            }
        }
        return h;
    }

    private b() {
    }

    public void b() {
        try {
            String str = f4855b;
            com.ss.android.socialbase.downloader.c.a.c(str, "startSampling: mSamplingCounter = " + this.d);
            if (this.d.getAndIncrement() != 0) {
                return;
            }
            this.e.a();
            this.f = SystemClock.uptimeMillis();
        } catch (Throwable unused) {
        }
    }

    public void c() {
        try {
            String str = f4855b;
            com.ss.android.socialbase.downloader.c.a.c(str, "stopSampling: mSamplingCounter = " + this.d);
            if (this.d.decrementAndGet() != 0) {
                return;
            }
            this.e.b();
            g();
        } catch (Throwable unused) {
        }
    }

    public static long d() {
        return TrafficStats.getTotalRxBytes() - TrafficStats.getMobileRxBytes();
    }

    public static void e() {
        f4854a = com.ss.android.socialbase.downloader.i.f.b(com.ss.android.socialbase.downloader.downloader.c.N());
    }

    protected void f() {
        long mobileRxBytes;
        try {
            e();
            if (f4854a) {
                mobileRxBytes = d();
            } else {
                mobileRxBytes = TrafficStats.getMobileRxBytes();
            }
            long j = g;
            long j2 = mobileRxBytes - j;
            if (j >= 0) {
                synchronized (this) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    this.c.a(j2, uptimeMillis - this.f);
                    this.f = uptimeMillis;
                }
            }
            g = mobileRxBytes;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void g() {
        f();
        g = -1L;
    }

    /* compiled from: DeviceBandwidthSampler.java */
    /* loaded from: classes6.dex */
    private class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            b.this.f();
            sendEmptyMessageDelayed(1, 1000L);
        }

        public void a() {
            sendEmptyMessage(1);
        }

        public void b() {
            removeMessages(1);
        }
    }
}
