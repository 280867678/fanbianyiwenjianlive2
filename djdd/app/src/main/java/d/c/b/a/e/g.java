package d.c.b.a.e;

import a.b.a.w0;
import android.os.Process;
import d.c.b.a.e.c;
import d.c.b.a.g.b;
import d.c.b.a.g.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CacheDispatcher.java */
/* loaded from: classes.dex */
public class g extends Thread {

    /* renamed from: g  reason: collision with root package name */
    private static final boolean f7401g = r.f7469a;

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<c<?>> f7402a;

    /* renamed from: b  reason: collision with root package name */
    private final BlockingQueue<c<?>> f7403b;

    /* renamed from: c  reason: collision with root package name */
    private final d.c.b.a.g.b f7404c;

    /* renamed from: d  reason: collision with root package name */
    private final d f7405d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f7406e = false;

    /* renamed from: f  reason: collision with root package name */
    private final b f7407f = new b(this);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CacheDispatcher.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f7408a;

        a(c cVar) {
            this.f7408a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                g.this.f7403b.put(this.f7408a);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CacheDispatcher.java */
    /* loaded from: classes.dex */
    public static class b implements c.b {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, List<c<?>>> f7410a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private final g f7411b;

        b(g gVar) {
            this.f7411b = gVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized boolean b(c<?> cVar) {
            String cacheKey = cVar.getCacheKey();
            if (this.f7410a.containsKey(cacheKey)) {
                List<c<?>> list = this.f7410a.get(cacheKey);
                if (list == null) {
                    list = new ArrayList<>();
                }
                cVar.addMarker("waiting-for-response");
                list.add(cVar);
                this.f7410a.put(cacheKey, list);
                if (r.f7469a) {
                    r.b("Request for cacheKey=%s is in flight, putting on hold.", cacheKey);
                }
                return true;
            }
            this.f7410a.put(cacheKey, null);
            cVar.a(this);
            if (r.f7469a) {
                r.b("new request, sending to network %s", cacheKey);
            }
            return false;
        }

        @Override // d.c.b.a.e.c.b
        public void a(c<?> cVar, p<?> pVar) {
            List<c<?>> remove;
            b.a aVar = pVar.f7463b;
            if (aVar == null || aVar.a()) {
                a(cVar);
                return;
            }
            String cacheKey = cVar.getCacheKey();
            synchronized (this) {
                remove = this.f7410a.remove(cacheKey);
            }
            if (remove != null) {
                if (r.f7469a) {
                    r.a("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(remove.size()), cacheKey);
                }
                for (c<?> cVar2 : remove) {
                    this.f7411b.f7405d.a(cVar2, pVar);
                }
            }
        }

        @Override // d.c.b.a.e.c.b
        public synchronized void a(c<?> cVar) {
            String cacheKey = cVar.getCacheKey();
            List<c<?>> remove = this.f7410a.remove(cacheKey);
            if (remove != null && !remove.isEmpty()) {
                if (r.f7469a) {
                    r.a("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(remove.size()), cacheKey);
                }
                c<?> remove2 = remove.remove(0);
                this.f7410a.put(cacheKey, remove);
                remove2.a(this);
                try {
                    this.f7411b.f7403b.put(remove2);
                } catch (InterruptedException e2) {
                    r.c("Couldn't add request to queue. %s", e2.toString());
                    Thread.currentThread().interrupt();
                    this.f7411b.a();
                }
            }
        }
    }

    public g(BlockingQueue<c<?>> blockingQueue, BlockingQueue<c<?>> blockingQueue2, d.c.b.a.g.b bVar, d dVar) {
        this.f7402a = blockingQueue;
        this.f7403b = blockingQueue2;
        this.f7404c = bVar;
        this.f7405d = dVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (f7401g) {
            r.a("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f7404c.a();
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.f7406e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                r.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    private void b() throws InterruptedException {
        a(this.f7402a.take());
    }

    public void a() {
        this.f7406e = true;
        interrupt();
    }

    @w0
    void a(c<?> cVar) throws InterruptedException {
        cVar.addMarker("cache-queue-take");
        cVar.a(1);
        try {
        } finally {
            try {
            } finally {
            }
        }
        if (cVar.isCanceled()) {
            cVar.a("cache-discard-canceled");
            return;
        }
        b.a a2 = this.f7404c.a(cVar.getCacheKey());
        if (a2 == null) {
            cVar.addMarker("cache-miss");
            if (!this.f7407f.b(cVar)) {
                this.f7403b.put(cVar);
            }
        } else if (a2.a()) {
            cVar.addMarker("cache-hit-expired");
            cVar.setCacheEntry(a2);
            if (!this.f7407f.b(cVar)) {
                this.f7403b.put(cVar);
            }
        } else {
            cVar.addMarker("cache-hit");
            p<?> a3 = cVar.a(new m(a2.f7481b, a2.f7487h));
            cVar.addMarker("cache-hit-parsed");
            if (!a2.b()) {
                this.f7405d.a(cVar, a3);
            } else {
                cVar.addMarker("cache-hit-refresh-needed");
                cVar.setCacheEntry(a2);
                a3.f7465d = true;
                if (!this.f7407f.b(cVar)) {
                    this.f7405d.a(cVar, a3, new a(cVar));
                } else {
                    this.f7405d.a(cVar, a3);
                }
            }
        }
    }
}
