package okhttp3;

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
import okhttp3.i0.c;
import okhttp3.internal.connection.d;
import okhttp3.internal.connection.f;

/* compiled from: ConnectionPool.java */
/* loaded from: classes2.dex */
public final class k {
    private static final Executor g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), c.a("OkHttp ConnectionPool", true));
    static final /* synthetic */ boolean h = false;

    /* renamed from: a  reason: collision with root package name */
    private final int f10510a;

    /* renamed from: b  reason: collision with root package name */
    private final long f10511b;

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f10512c;

    /* renamed from: d  reason: collision with root package name */
    private final Deque<okhttp3.internal.connection.c> f10513d;
    final d e;
    boolean f;

    /* compiled from: ConnectionPool.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                long a2 = k.this.a(System.nanoTime());
                if (a2 != -1) {
                    if (a2 > 0) {
                        long j = a2 / 1000000;
                        long j2 = a2 - (1000000 * j);
                        synchronized (k.this) {
                            try {
                                k.this.wait(j, (int) j2);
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
        return this.f10513d.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(okhttp3.internal.connection.c cVar) {
        if (!this.f) {
            this.f = true;
            g.execute(this.f10512c);
        }
        this.f10513d.add(cVar);
    }

    public synchronized int c() {
        int i;
        i = 0;
        for (okhttp3.internal.connection.c cVar : this.f10513d) {
            if (cVar.n.isEmpty()) {
                i++;
            }
        }
        return i;
    }

    public k(int i, long j, TimeUnit timeUnit) {
        this.f10512c = new a();
        this.f10513d = new ArrayDeque();
        this.e = new d();
        this.f10510a = i;
        this.f10511b = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public okhttp3.internal.connection.c a(okhttp3.a aVar, f fVar, f0 f0Var) {
        for (okhttp3.internal.connection.c cVar : this.f10513d) {
            if (cVar.a(aVar, f0Var)) {
                fVar.a(cVar, true);
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public Socket a(okhttp3.a aVar, f fVar) {
        for (okhttp3.internal.connection.c cVar : this.f10513d) {
            if (cVar.a(aVar, null) && cVar.f() && cVar != fVar.c()) {
                return fVar.a(cVar);
            }
        }
        return null;
    }

    public void b() {
        ArrayList<okhttp3.internal.connection.c> arrayList = new ArrayList();
        synchronized (this) {
            Iterator<okhttp3.internal.connection.c> it = this.f10513d.iterator();
            while (it.hasNext()) {
                okhttp3.internal.connection.c next = it.next();
                if (next.n.isEmpty()) {
                    next.k = true;
                    arrayList.add(next);
                    it.remove();
                }
            }
        }
        for (okhttp3.internal.connection.c cVar : arrayList) {
            c.a(cVar.d());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(okhttp3.internal.connection.c cVar) {
        if (cVar.k || this.f10510a == 0) {
            this.f10513d.remove(cVar);
            return true;
        }
        notifyAll();
        return false;
    }

    long a(long j) {
        synchronized (this) {
            okhttp3.internal.connection.c cVar = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            for (okhttp3.internal.connection.c cVar2 : this.f10513d) {
                if (a(cVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - cVar2.o;
                    if (j3 > j2) {
                        cVar = cVar2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.f10511b && i <= this.f10510a) {
                if (i > 0) {
                    return this.f10511b - j2;
                } else if (i2 > 0) {
                    return this.f10511b;
                } else {
                    this.f = false;
                    return -1L;
                }
            }
            this.f10513d.remove(cVar);
            c.a(cVar.d());
            return 0L;
        }
    }

    private int a(okhttp3.internal.connection.c cVar, long j) {
        List<Reference<f>> list = cVar.n;
        int i = 0;
        while (i < list.size()) {
            Reference<f> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                okhttp3.i0.j.f.d().a("A connection to " + cVar.b().a().k() + " was leaked. Did you forget to close a response body?", ((f.a) reference).f10461a);
                list.remove(i);
                cVar.k = true;
                if (list.isEmpty()) {
                    cVar.o = j - this.f10511b;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
