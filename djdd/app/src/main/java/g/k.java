package g;

import g.k0.c;
import g.k0.h.d;
import g.k0.h.g;
import g.k0.m.f;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: ConnectionPool.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: g  reason: collision with root package name */
    private static final Executor f11868g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), c.a("OkHttp ConnectionPool", true));

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ boolean f11869h = false;

    /* renamed from: a  reason: collision with root package name */
    private final int f11870a;

    /* renamed from: b  reason: collision with root package name */
    private final long f11871b;

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f11872c;

    /* renamed from: d  reason: collision with root package name */
    private final Deque<g.k0.h.c> f11873d;

    /* renamed from: e  reason: collision with root package name */
    final d f11874e;

    /* renamed from: f  reason: collision with root package name */
    boolean f11875f;

    /* compiled from: ConnectionPool.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                long a2 = k.this.a(System.nanoTime());
                if (a2 != -1) {
                    if (a2 > 0) {
                        long j2 = a2 / 1000000;
                        long j3 = a2 - (1000000 * j2);
                        synchronized (k.this) {
                            try {
                                k.this.wait(j2, (int) j3);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    public k() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public synchronized int a() {
        return this.f11873d.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(g.k0.h.c cVar) {
        if (!this.f11875f) {
            this.f11875f = true;
            f11868g.execute(this.f11872c);
        }
        this.f11873d.add(cVar);
    }

    public synchronized int c() {
        int i2;
        i2 = 0;
        for (g.k0.h.c cVar : this.f11873d) {
            if (cVar.m.isEmpty()) {
                i2++;
            }
        }
        return i2;
    }

    public k(int i2, long j2, TimeUnit timeUnit) {
        this.f11872c = new a();
        this.f11873d = new ArrayDeque();
        this.f11874e = new d();
        this.f11870a = i2;
        this.f11871b = timeUnit.toNanos(j2);
        if (j2 <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: " + j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public g.k0.h.c a(g.a aVar, g gVar, g0 g0Var) {
        for (g.k0.h.c cVar : this.f11873d) {
            if (cVar.a(aVar, g0Var)) {
                gVar.a(cVar, true);
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public Socket a(g.a aVar, g gVar) {
        for (g.k0.h.c cVar : this.f11873d) {
            if (cVar.a(aVar, null) && cVar.f() && cVar != gVar.c()) {
                return gVar.a(cVar);
            }
        }
        return null;
    }

    public void b() {
        ArrayList<g.k0.h.c> arrayList = new ArrayList();
        synchronized (this) {
            Iterator<g.k0.h.c> it = this.f11873d.iterator();
            while (it.hasNext()) {
                g.k0.h.c next = it.next();
                if (next.m.isEmpty()) {
                    next.f11977j = true;
                    arrayList.add(next);
                    it.remove();
                }
            }
        }
        for (g.k0.h.c cVar : arrayList) {
            c.a(cVar.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(g.k0.h.c cVar) {
        if (cVar.f11977j || this.f11870a == 0) {
            this.f11873d.remove(cVar);
            return true;
        }
        notifyAll();
        return false;
    }

    long a(long j2) {
        synchronized (this) {
            g.k0.h.c cVar = null;
            long j3 = Long.MIN_VALUE;
            int i2 = 0;
            int i3 = 0;
            for (g.k0.h.c cVar2 : this.f11873d) {
                if (a(cVar2, j2) > 0) {
                    i3++;
                } else {
                    i2++;
                    long j4 = j2 - cVar2.n;
                    if (j4 > j3) {
                        cVar = cVar2;
                        j3 = j4;
                    }
                }
            }
            if (j3 < this.f11871b && i2 <= this.f11870a) {
                if (i2 > 0) {
                    return this.f11871b - j3;
                } else if (i3 > 0) {
                    return this.f11871b;
                } else {
                    this.f11875f = false;
                    return -1L;
                }
            }
            this.f11873d.remove(cVar);
            c.a(cVar.d());
            return 0L;
        }
    }

    private int a(g.k0.h.c cVar, long j2) {
        List<Reference<g>> list = cVar.m;
        int i2 = 0;
        while (i2 < list.size()) {
            Reference<g> reference = list.get(i2);
            if (reference.get() != null) {
                i2++;
            } else {
                f.d().a("A connection to " + cVar.b().a().k() + " was leaked. Did you forget to close a response body?", ((g.a) reference).f12005a);
                list.remove(i2);
                cVar.f11977j = true;
                if (list.isEmpty()) {
                    cVar.n = j2 - this.f11871b;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
