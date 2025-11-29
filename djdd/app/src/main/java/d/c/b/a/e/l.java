package d.c.b.a.e;

import a.b.a.w0;
import android.annotation.TargetApi;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import d.c.b.a.f.a;
import d.c.b.a.g.b;
import d.c.b.a.g.c;
import d.c.b.a.g.d;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NetworkDispatcher.java */
/* loaded from: classes.dex */
public class l extends Thread {

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<c<?>> f7440a;

    /* renamed from: b  reason: collision with root package name */
    private final c f7441b;

    /* renamed from: c  reason: collision with root package name */
    private final b f7442c;

    /* renamed from: d  reason: collision with root package name */
    private final d f7443d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f7444e = false;

    public l(BlockingQueue<c<?>> blockingQueue, c cVar, b bVar, d dVar) {
        this.f7440a = blockingQueue;
        this.f7441b = cVar;
        this.f7442c = bVar;
        this.f7443d = dVar;
    }

    @TargetApi(14)
    private void b(c<?> cVar) {
        if (Build.VERSION.SDK_INT >= 14) {
            TrafficStats.setThreadStatsTag(cVar.getTrafficStatsTag());
        }
    }

    public void a() {
        this.f7444e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.f7444e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                r.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    private void b() throws InterruptedException {
        a(this.f7440a.take());
    }

    @w0
    void a(c<?> cVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        cVar.a(3);
        try {
            try {
                cVar.addMarker("network-queue-take");
            } catch (a e2) {
                e2.a(SystemClock.elapsedRealtime() - elapsedRealtime);
                a(cVar, e2);
                cVar.e();
            } catch (Exception e3) {
                r.a(e3, "Unhandled exception %s", e3.toString());
                a aVar = new a(e3);
                aVar.a(SystemClock.elapsedRealtime() - elapsedRealtime);
                this.f7443d.a(cVar, aVar);
                cVar.e();
            }
            if (cVar.isCanceled()) {
                cVar.a("network-discard-cancelled");
                cVar.e();
                cVar.a(4);
                return;
            }
            b(cVar);
            m a2 = this.f7441b.a(cVar);
            cVar.setNetDuration(a2.f7450f);
            cVar.addMarker("network-http-complete");
            if (!a2.f7449e || !cVar.hasHadResponseDelivered()) {
                p<?> a3 = cVar.a(a2);
                cVar.setNetDuration(a2.f7450f);
                cVar.addMarker("network-parse-complete");
                if (cVar.shouldCache() && a3.f7463b != null) {
                    this.f7442c.a(cVar.getCacheKey(), a3.f7463b);
                    cVar.addMarker("network-cache-written");
                }
                cVar.markDelivered();
                this.f7443d.a(cVar, a3);
                cVar.b(a3);
                cVar.a(4);
                return;
            }
            cVar.a("not-modified");
            cVar.e();
            cVar.a(4);
        }
    }

    private void a(c<?> cVar, a aVar) {
        this.f7443d.a(cVar, cVar.a(aVar));
    }
}
