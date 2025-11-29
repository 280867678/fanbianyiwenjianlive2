package com.android.volley;

import android.annotation.TargetApi;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* renamed from: com.android.volley.g */
/* loaded from: classes2.dex */
public class C3107g extends Thread {

    /* renamed from: a */
    private final BlockingQueue<Request<?>> f9316a;

    /* renamed from: b */
    private final AbstractC3106f f9317b;

    /* renamed from: c */
    private final AbstractC3098b f9318c;

    /* renamed from: d */
    private final AbstractC3115k f9319d;

    /* renamed from: e */
    private volatile boolean f9320e = false;

    public C3107g(BlockingQueue<Request<?>> blockingQueue, AbstractC3106f fVar, AbstractC3098b bVar, AbstractC3115k kVar) {
        this.f9316a = blockingQueue;
        this.f9317b = fVar;
        this.f9318c = bVar;
        this.f9319d = kVar;
    }

    /* renamed from: a */
    public void m61723a() {
        this.f9320e = true;
        interrupt();
    }

    @TargetApi(14)
    /* renamed from: a */
    private void m61722a(Request<?> request) {
        if (Build.VERSION.SDK_INT >= 14) {
            TrafficStats.setThreadStatsTag(request.m61745d());
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                Request<?> take = this.f9316a.take();
                try {
                    take.m61754a("network-queue-take");
                    if (take.mo61673j()) {
                        take.m61748b("network-discard-cancelled");
                    } else {
                        m61722a(take);
                        C3108h a = this.f9317b.mo61683a(take);
                        take.m61754a("network-http-complete");
                        if (!a.f9324d || !take.m61730y()) {
                            C3112j<?> a2 = take.mo61587a(a);
                            take.m61754a("network-parse-complete");
                            if (take.m61734t() && a2.f9340b != null) {
                                this.f9318c.mo61597a(take.m61742g(), a2.f9340b);
                                take.m61754a("network-cache-written");
                            }
                            take.m61731x();
                            this.f9319d.mo61707a(take, a2);
                        } else {
                            take.m61748b("not-modified");
                        }
                    }
                } catch (VolleyError e) {
                    e.setNetworkTimeMs(SystemClock.elapsedRealtime() - elapsedRealtime);
                    m61721a(take, e);
                } catch (Exception e2) {
                    C3117m.m61700a(e2, "Unhandled exception %s", e2.toString());
                    VolleyError volleyError = new VolleyError(e2);
                    volleyError.setNetworkTimeMs(SystemClock.elapsedRealtime() - elapsedRealtime);
                    this.f9319d.mo61708a(take, volleyError);
                }
            } catch (InterruptedException unused) {
                if (this.f9320e) {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private void m61721a(Request<?> request, VolleyError volleyError) {
        this.f9319d.mo61708a(request, request.m61759a(volleyError));
    }
}
