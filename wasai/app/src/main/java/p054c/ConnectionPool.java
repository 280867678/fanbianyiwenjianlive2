package p054c;

import com.zhihu.matisse.filter.Filter;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import p054c.p055a.Util;
import p054c.p055a.p057b.RealConnection;
import p054c.p055a.p057b.RouteDatabase;
import p054c.p055a.p057b.StreamAllocation;
import p054c.p055a.p062g.Platform;

/* renamed from: c.j */
/* loaded from: classes.dex */
public final class ConnectionPool {

    /* renamed from: c */
    static final /* synthetic */ boolean f5011c = !ConnectionPool.class.desiredAssertionStatus();

    /* renamed from: d */
    private static final Executor f5012d = new ThreadPoolExecutor(0, (int) Filter.MAX, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.m21472a("OkHttp ConnectionPool", true));

    /* renamed from: a */
    final RouteDatabase f5013a;

    /* renamed from: b */
    boolean f5014b;

    /* renamed from: e */
    private final int f5015e;

    /* renamed from: f */
    private final long f5016f;

    /* renamed from: g */
    private final Runnable f5017g;

    /* renamed from: h */
    private final Deque<RealConnection> f5018h;

    public ConnectionPool() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public ConnectionPool(int i, long j, TimeUnit timeUnit) {
        this.f5017g = new Runnable() { // from class: c.j.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    long a = ConnectionPool.this.m21101a(System.nanoTime());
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
        this.f5018h = new ArrayDeque();
        this.f5013a = new RouteDatabase();
        this.f5015e = i;
        this.f5016f = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public RealConnection m21097a(Address aVar, StreamAllocation gVar, Route aeVar) {
        if (f5011c || Thread.holdsLock(this)) {
            for (RealConnection cVar : this.f5018h) {
                if (cVar.m21527a(aVar, aeVar)) {
                    gVar.m21496a(cVar);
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
    public Socket m21098a(Address aVar, StreamAllocation gVar) {
        if (f5011c || Thread.holdsLock(this)) {
            for (RealConnection cVar : this.f5018h) {
                if (cVar.m21527a(aVar, (Route) null) && cVar.m21519f() && cVar != gVar.m21491b()) {
                    return gVar.m21490b(cVar);
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21100a(RealConnection cVar) {
        if (f5011c || Thread.holdsLock(this)) {
            if (!this.f5014b) {
                this.f5014b = true;
                f5012d.execute(this.f5017g);
            }
            this.f5018h.add(cVar);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m21096b(RealConnection cVar) {
        if (!f5011c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        } else if (cVar.f4478a || this.f5015e == 0) {
            this.f5018h.remove(cVar);
            return true;
        } else {
            notifyAll();
            return false;
        }
    }

    /* renamed from: a */
    long m21101a(long j) {
        synchronized (this) {
            RealConnection cVar = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            for (RealConnection cVar2 : this.f5018h) {
                if (m21099a(cVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - cVar2.f4482e;
                    if (j3 > j2) {
                        cVar = cVar2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.f5016f && i <= this.f5015e) {
                if (i > 0) {
                    return this.f5016f - j2;
                } else if (i2 > 0) {
                    return this.f5016f;
                } else {
                    this.f5014b = false;
                    return -1L;
                }
            }
            this.f5018h.remove(cVar);
            Util.m21470a(cVar.m21521d());
            return 0L;
        }
    }

    /* renamed from: a */
    private int m21099a(RealConnection cVar, long j) {
        List<Reference<StreamAllocation>> list = cVar.f4481d;
        int i = 0;
        while (i < list.size()) {
            Reference<StreamAllocation> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                Platform.m21225b().mo21231a("A connection to " + cVar.mo21103a().m21137a().m21575a() + " was leaked. Did you forget to close a response body?", ((StreamAllocation.C0831a) reference).f4515a);
                list.remove(i);
                cVar.f4478a = true;
                if (list.isEmpty()) {
                    cVar.f4482e = j - this.f5016f;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
