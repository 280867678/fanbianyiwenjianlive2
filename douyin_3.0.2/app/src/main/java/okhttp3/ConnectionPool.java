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
import okhttp3.internal.C6448c;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p325f.Platform;

/* renamed from: okhttp3.k */
/* loaded from: classes2.dex */
public final class ConnectionPool {

    /* renamed from: c */
    static final /* synthetic */ boolean f33722c = !ConnectionPool.class.desiredAssertionStatus();

    /* renamed from: d */
    private static final Executor f33723d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C6448c.m1631a("OkHttp ConnectionPool", true));

    /* renamed from: a */
    final RouteDatabase f33724a;

    /* renamed from: b */
    boolean f33725b;

    /* renamed from: e */
    private final int f33726e;

    /* renamed from: f */
    private final long f33727f;

    /* renamed from: g */
    private final Runnable f33728g;

    /* renamed from: h */
    private final Deque<RealConnection> f33729h;

    public ConnectionPool() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public ConnectionPool(int i, long j, TimeUnit timeUnit) {
        this.f33728g = new Runnable() { // from class: okhttp3.k.1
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
        this.f33729h = new ArrayDeque();
        this.f33724a = new RouteDatabase();
        this.f33726e = i;
        this.f33727f = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
        }
    }

    /* renamed from: a */
    public synchronized int m1181a() {
        int i;
        i = 0;
        for (RealConnection cVar : this.f33729h) {
            if (cVar.f33295d.isEmpty()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public synchronized int m1175b() {
        return this.f33729h.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public RealConnection m1178a(Address aVar, StreamAllocation fVar, Route afVar) {
        if (f33722c || Thread.holdsLock(this)) {
            for (RealConnection cVar : this.f33729h) {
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
        if (f33722c || Thread.holdsLock(this)) {
            for (RealConnection cVar : this.f33729h) {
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
        if (f33722c || Thread.holdsLock(this)) {
            if (!this.f33725b) {
                this.f33725b = true;
                f33723d.execute(this.f33728g);
            }
            this.f33729h.add(cVar);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m1174b(RealConnection cVar) {
        if (!f33722c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        } else if (cVar.f33292a || this.f33726e == 0) {
            this.f33729h.remove(cVar);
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
            Iterator<RealConnection> it = this.f33729h.iterator();
            while (it.hasNext()) {
                RealConnection next = it.next();
                if (next.f33295d.isEmpty()) {
                    next.f33292a = true;
                    arrayList.add(next);
                    it.remove();
                }
            }
        }
        for (RealConnection cVar : arrayList) {
            C6448c.m1627a(cVar.mo1184b());
        }
    }

    /* renamed from: a */
    long m1180a(long j) {
        synchronized (this) {
            RealConnection cVar = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            for (RealConnection cVar2 : this.f33729h) {
                if (m1176a(cVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - cVar2.f33296e;
                    if (j3 > j2) {
                        cVar = cVar2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.f33727f && i <= this.f33726e) {
                if (i > 0) {
                    return this.f33727f - j2;
                } else if (i2 > 0) {
                    return this.f33727f;
                } else {
                    this.f33725b = false;
                    return -1L;
                }
            }
            this.f33729h.remove(cVar);
            C6448c.m1627a(cVar.mo1184b());
            return 0L;
        }
    }

    /* renamed from: a */
    private int m1176a(RealConnection cVar, long j) {
        List<Reference<StreamAllocation>> list = cVar.f33295d;
        int i = 0;
        while (i < list.size()) {
            Reference<StreamAllocation> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                Platform.m1446c().mo1459a("A connection to " + cVar.mo1185a().m1809a().m1917a() + " was leaked. Did you forget to close a response body?", ((StreamAllocation.C6455a) reference).f33334a);
                list.remove(i);
                cVar.f33292a = true;
                if (list.isEmpty()) {
                    cVar.f33296e = j - this.f33727f;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
