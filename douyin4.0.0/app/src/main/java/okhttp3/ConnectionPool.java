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
import okhttp3.internal.C7516c;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p352f.Platform;

/* renamed from: okhttp3.k */
/* loaded from: classes2.dex */
public final class ConnectionPool {

    /* renamed from: c */
    static final /* synthetic */ boolean f37240c = !ConnectionPool.class.desiredAssertionStatus();

    /* renamed from: d */
    private static final Executor f37241d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C7516c.m1631a("OkHttp ConnectionPool", true));

    /* renamed from: a */
    final RouteDatabase f37242a;

    /* renamed from: b */
    boolean f37243b;

    /* renamed from: e */
    private final int f37244e;

    /* renamed from: f */
    private final long f37245f;

    /* renamed from: g */
    private final Runnable f37246g;

    /* renamed from: h */
    private final Deque<RealConnection> f37247h;

    public ConnectionPool() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public ConnectionPool(int i, long j, TimeUnit timeUnit) {
        this.f37246g = new Runnable() { // from class: okhttp3.k.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    long a = ConnectionPool.this.m1180a(System.nanoTime());
                    if (a != -1) {
                        if (a > 0) {
                            long j2 = a / 1000000;
                            long j3 = a - (1000000 * j2);
                            synchronized (ConnectionPool.this) {
                                try {
                                    ConnectionPool.this.wait(j2, (int) j3);
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        };
        this.f37247h = new ArrayDeque();
        this.f37242a = new RouteDatabase();
        this.f37244e = i;
        this.f37245f = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
        }
    }

    /* renamed from: a */
    public synchronized int m1181a() {
        int i;
        i = 0;
        for (RealConnection cVar : this.f37247h) {
            if (cVar.f36813d.isEmpty()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public synchronized int m1175b() {
        return this.f37247h.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public RealConnection m1178a(Address aVar, StreamAllocation fVar, Route afVar) {
        if (f37240c || Thread.holdsLock(this)) {
            for (RealConnection cVar : this.f37247h) {
                if (cVar.m1545a(aVar, afVar)) {
                    fVar.m1515a(cVar, true);
                    return cVar;
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public Socket m1179a(Address aVar, StreamAllocation fVar) {
        if (f37240c || Thread.holdsLock(this)) {
            for (RealConnection cVar : this.f37247h) {
                if (cVar.m1545a(aVar, null) && cVar.m1536f() && cVar != fVar.m1509c()) {
                    return fVar.m1516a(cVar);
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1177a(RealConnection cVar) {
        if (f37240c || Thread.holdsLock(this)) {
            if (!this.f37243b) {
                this.f37243b = true;
                f37241d.execute(this.f37246g);
            }
            this.f37247h.add(cVar);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m1174b(RealConnection cVar) {
        if (!f37240c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        } else if (cVar.f36810a || this.f37244e == 0) {
            this.f37247h.remove(cVar);
            return true;
        } else {
            notifyAll();
            return false;
        }
    }

    /* renamed from: c */
    public void m1173c() {
        ArrayList<RealConnection> arrayList = new ArrayList();
        synchronized (this) {
            Iterator<RealConnection> it = this.f37247h.iterator();
            while (it.hasNext()) {
                RealConnection next = it.next();
                if (next.f36813d.isEmpty()) {
                    next.f36810a = true;
                    arrayList.add(next);
                    it.remove();
                }
            }
        }
        for (RealConnection cVar : arrayList) {
            C7516c.m1627a(cVar.mo1184b());
        }
    }

    /* renamed from: a */
    long m1180a(long j) {
        synchronized (this) {
            RealConnection cVar = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            for (RealConnection cVar2 : this.f37247h) {
                if (m1176a(cVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - cVar2.f36814e;
                    if (j3 > j2) {
                        cVar = cVar2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.f37245f && i <= this.f37244e) {
                if (i > 0) {
                    return this.f37245f - j2;
                } else if (i2 > 0) {
                    return this.f37245f;
                } else {
                    this.f37243b = false;
                    return -1L;
                }
            }
            this.f37247h.remove(cVar);
            C7516c.m1627a(cVar.mo1184b());
            return 0L;
        }
    }

    /* renamed from: a */
    private int m1176a(RealConnection cVar, long j) {
        List<Reference<StreamAllocation>> list = cVar.f36813d;
        int i = 0;
        while (i < list.size()) {
            Reference<StreamAllocation> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                Platform.m1446c().mo1459a("A connection to " + cVar.mo1185a().m1809a().m1917a() + " was leaked. Did you forget to close a response body?", ((StreamAllocation.C7523a) reference).f36852a);
                list.remove(i);
                cVar.f36810a = true;
                if (list.isEmpty()) {
                    cVar.f36814e = j - this.f37245f;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
