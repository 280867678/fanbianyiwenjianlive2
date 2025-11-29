package e.j0.f;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class d {
    public static final d h;
    public static final Logger i;
    public static final b j = new b(null);

    /* renamed from: b  reason: collision with root package name */
    public boolean f3062b;

    /* renamed from: c  reason: collision with root package name */
    public long f3063c;

    /* renamed from: g  reason: collision with root package name */
    public final a f3067g;

    /* renamed from: a  reason: collision with root package name */
    public int f3061a = 10000;

    /* renamed from: d  reason: collision with root package name */
    public final List<e.j0.f.c> f3064d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final List<e.j0.f.c> f3065e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public final Runnable f3066f = new RunnableC0066d();

    /* loaded from: classes.dex */
    public interface a {
        void a(d dVar);

        void b(Runnable runnable);

        void c(d dVar, long j);

        long d();
    }

    /* loaded from: classes.dex */
    public static final class b {
        public b(d.j.b.c cVar) {
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements a {

        /* renamed from: a  reason: collision with root package name */
        public final ThreadPoolExecutor f3068a;

        public c(ThreadFactory threadFactory) {
            d.j.b.d.d(threadFactory, "threadFactory");
            this.f3068a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // e.j0.f.d.a
        public void a(d dVar) {
            d.j.b.d.d(dVar, "taskRunner");
            dVar.notify();
        }

        @Override // e.j0.f.d.a
        public void b(Runnable runnable) {
            d.j.b.d.d(runnable, "runnable");
            this.f3068a.execute(runnable);
        }

        @Override // e.j0.f.d.a
        public void c(d dVar, long j) {
            d.j.b.d.d(dVar, "taskRunner");
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                dVar.wait(j2, (int) j3);
            }
        }

        @Override // e.j0.f.d.a
        public long d() {
            return System.nanoTime();
        }
    }

    /* renamed from: e.j0.f.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class RunnableC0066d implements Runnable {
        public RunnableC0066d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.j0.f.a c2;
            while (true) {
                synchronized (d.this) {
                    c2 = d.this.c();
                }
                if (c2 != null) {
                    e.j0.f.c cVar = c2.f3050a;
                    d.j.b.d.b(cVar);
                    long j = -1;
                    b bVar = d.j;
                    boolean isLoggable = d.i.isLoggable(Level.FINE);
                    if (isLoggable) {
                        j = cVar.f3059e.f3067g.d();
                        b.b.a.a.a.a(c2, cVar, "starting");
                    }
                    try {
                        d.a(d.this, c2);
                        if (isLoggable) {
                            long d2 = cVar.f3059e.f3067g.d() - j;
                            StringBuilder i = b.a.a.a.a.i("finished run in ");
                            i.append(b.b.a.a.a.t(d2));
                            b.b.a.a.a.a(c2, cVar, i.toString());
                        }
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th) {
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    static {
        String str = e.j0.c.f3044g + " TaskRunner";
        d.j.b.d.d(str, "name");
        h = new d(new c(new e.j0.b(str, true)));
        Logger logger = Logger.getLogger(d.class.getName());
        d.j.b.d.c(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        i = logger;
    }

    public d(a aVar) {
        d.j.b.d.d(aVar, "backend");
        this.f3067g = aVar;
    }

    public static final void a(d dVar, e.j0.f.a aVar) {
        dVar.getClass();
        byte[] bArr = e.j0.c.f3038a;
        Thread currentThread = Thread.currentThread();
        d.j.b.d.c(currentThread, "currentThread");
        String name = currentThread.getName();
        currentThread.setName(aVar.f3052c);
        try {
            long a2 = aVar.a();
            synchronized (dVar) {
                dVar.b(aVar, a2);
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (dVar) {
                dVar.b(aVar, -1L);
                currentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(e.j0.f.a aVar, long j2) {
        byte[] bArr = e.j0.c.f3038a;
        e.j0.f.c cVar = aVar.f3050a;
        d.j.b.d.b(cVar);
        if (cVar.f3056b == aVar) {
            boolean z = cVar.f3058d;
            cVar.f3058d = false;
            cVar.f3056b = null;
            this.f3064d.remove(cVar);
            if (j2 != -1 && !z && !cVar.f3055a) {
                cVar.d(aVar, j2, true);
            }
            if (!cVar.f3057c.isEmpty()) {
                this.f3065e.add(cVar);
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final e.j0.f.a c() {
        boolean z;
        byte[] bArr = e.j0.c.f3038a;
        while (!this.f3065e.isEmpty()) {
            long d2 = this.f3067g.d();
            long j2 = Long.MAX_VALUE;
            Iterator<e.j0.f.c> it = this.f3065e.iterator();
            e.j0.f.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                e.j0.f.a aVar2 = it.next().f3057c.get(0);
                long max = Math.max(0L, aVar2.f3051b - d2);
                if (max > 0) {
                    j2 = Math.min(max, j2);
                } else if (aVar != null) {
                    z = true;
                    break;
                } else {
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                byte[] bArr2 = e.j0.c.f3038a;
                aVar.f3051b = -1L;
                e.j0.f.c cVar = aVar.f3050a;
                d.j.b.d.b(cVar);
                cVar.f3057c.remove(aVar);
                this.f3065e.remove(cVar);
                cVar.f3056b = aVar;
                this.f3064d.add(cVar);
                if (z || (!this.f3062b && (!this.f3065e.isEmpty()))) {
                    this.f3067g.b(this.f3066f);
                }
                return aVar;
            } else if (this.f3062b) {
                if (j2 < this.f3063c - d2) {
                    this.f3067g.a(this);
                }
                return null;
            } else {
                this.f3062b = true;
                this.f3063c = d2 + j2;
                try {
                    try {
                        this.f3067g.c(this, j2);
                    } catch (InterruptedException unused) {
                        d();
                    }
                } finally {
                    this.f3062b = false;
                }
            }
        }
        return null;
    }

    public final void d() {
        for (int size = this.f3064d.size() - 1; size >= 0; size--) {
            this.f3064d.get(size).b();
        }
        for (int size2 = this.f3065e.size() - 1; size2 >= 0; size2--) {
            e.j0.f.c cVar = this.f3065e.get(size2);
            cVar.b();
            if (cVar.f3057c.isEmpty()) {
                this.f3065e.remove(size2);
            }
        }
    }

    public final void e(e.j0.f.c cVar) {
        d.j.b.d.d(cVar, "taskQueue");
        byte[] bArr = e.j0.c.f3038a;
        if (cVar.f3056b == null) {
            if (!cVar.f3057c.isEmpty()) {
                List<e.j0.f.c> list = this.f3065e;
                d.j.b.d.d(list, "$this$addIfAbsent");
                if (!list.contains(cVar)) {
                    list.add(cVar);
                }
            } else {
                this.f3065e.remove(cVar);
            }
        }
        if (this.f3062b) {
            this.f3067g.a(this);
        } else {
            this.f3067g.b(this.f3066f);
        }
    }

    public final e.j0.f.c f() {
        int i2;
        synchronized (this) {
            i2 = this.f3061a;
            this.f3061a = i2 + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i2);
        return new e.j0.f.c(this, sb.toString());
    }
}
