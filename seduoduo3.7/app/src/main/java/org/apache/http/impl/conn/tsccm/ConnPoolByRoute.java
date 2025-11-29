package org.apache.http.impl.conn.tsccm;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.conn.params.ConnManagerParams;
import org.apache.http.conn.params.ConnPerRoute;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class ConnPoolByRoute extends AbstractConnPool {

    /* renamed from: e */
    public final Log f43781e;

    /* renamed from: f */
    public final Lock f43782f;

    /* renamed from: g */
    public final ClientConnectionOperator f43783g;

    /* renamed from: h */
    public final ConnPerRoute f43784h;

    /* renamed from: i */
    public final Set<BasicPoolEntry> f43785i;

    /* renamed from: j */
    public final Queue<BasicPoolEntry> f43786j;

    /* renamed from: k */
    public final Queue<WaitingThread> f43787k;

    /* renamed from: l */
    public final Map<HttpRoute, RouteSpecificPool> f43788l;

    /* renamed from: m */
    public final long f43789m;

    /* renamed from: n */
    public final TimeUnit f43790n;

    /* renamed from: o */
    public volatile boolean f43791o;

    /* renamed from: p */
    public volatile int f43792p;

    /* renamed from: q */
    public volatile int f43793q;

    public ConnPoolByRoute(ClientConnectionOperator clientConnectionOperator, ConnPerRoute connPerRoute, int i) {
        this(clientConnectionOperator, connPerRoute, i, -1L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: b */
    public Map<HttpRoute, RouteSpecificPool> m935b() {
        return new HashMap();
    }

    /* renamed from: c */
    public Queue<WaitingThread> m933c() {
        return new LinkedList();
    }

    /* renamed from: d */
    public void m932d() {
        this.f43782f.lock();
        try {
            BasicPoolEntry remove = this.f43786j.remove();
            if (remove != null) {
                m934b(remove);
            } else if (this.f43781e.mo2133c()) {
                this.f43781e.mo2143a("No free connection to delete");
            }
        } finally {
            this.f43782f.unlock();
        }
    }

    /* renamed from: e */
    public void m931e() {
        this.f43782f.lock();
        try {
            if (!this.f43791o) {
                this.f43791o = true;
                Iterator<BasicPoolEntry> it = this.f43785i.iterator();
                while (it.hasNext()) {
                    it.remove();
                    m941a(it.next());
                }
                Iterator<BasicPoolEntry> it2 = this.f43786j.iterator();
                while (it2.hasNext()) {
                    BasicPoolEntry next = it2.next();
                    it2.remove();
                    if (this.f43781e.mo2133c()) {
                        Log log = this.f43781e;
                        log.mo2143a("Closing connection [" + next.m951d() + "][" + next.m1100a() + "]");
                    }
                    m941a(next);
                }
                Iterator<WaitingThread> it3 = this.f43787k.iterator();
                while (it3.hasNext()) {
                    it3.remove();
                    it3.next().m903b();
                }
                this.f43788l.clear();
            }
        } finally {
            this.f43782f.unlock();
        }
    }

    public ConnPoolByRoute(ClientConnectionOperator clientConnectionOperator, ConnPerRoute connPerRoute, int i, long j, TimeUnit timeUnit) {
        this.f43781e = LogFactory.m2191c(ConnPoolByRoute.class);
        Args.m475a(clientConnectionOperator, "Connection operator");
        Args.m475a(connPerRoute, "Connections per route");
        this.f43782f = this.f43774b;
        this.f43785i = this.f43775c;
        this.f43783g = clientConnectionOperator;
        this.f43784h = connPerRoute;
        this.f43792p = i;
        this.f43786j = m947a();
        this.f43787k = m933c();
        this.f43788l = m935b();
        this.f43789m = j;
        this.f43790n = timeUnit;
    }

    /* renamed from: a */
    public Queue<BasicPoolEntry> m947a() {
        return new LinkedList();
    }

    /* renamed from: b */
    public void m934b(BasicPoolEntry basicPoolEntry) {
        HttpRoute d = basicPoolEntry.m951d();
        if (this.f43781e.mo2133c()) {
            this.f43781e.mo2143a("Deleting connection [" + d + "][" + basicPoolEntry.m1100a() + "]");
        }
        this.f43782f.lock();
        try {
            m941a(basicPoolEntry);
            RouteSpecificPool a = m942a(d, true);
            a.m923b(basicPoolEntry);
            this.f43793q--;
            if (a.m917f()) {
                this.f43788l.remove(d);
            }
        } finally {
            this.f43782f.unlock();
        }
    }

    /* renamed from: a */
    public RouteSpecificPool m945a(HttpRoute httpRoute) {
        return new RouteSpecificPool(httpRoute, this.f43784h);
    }

    /* renamed from: a */
    public WaitingThread m946a(Condition condition, RouteSpecificPool routeSpecificPool) {
        return new WaitingThread(condition, routeSpecificPool);
    }

    /* renamed from: a */
    public final void m941a(BasicPoolEntry basicPoolEntry) {
        OperatedClientConnection c = basicPoolEntry.m952c();
        if (c != null) {
            try {
                c.close();
            } catch (IOException e) {
                this.f43781e.mo2135b("I/O error closing connection", e);
            }
        }
    }

    /* renamed from: a */
    public RouteSpecificPool m942a(HttpRoute httpRoute, boolean z) {
        this.f43782f.lock();
        try {
            RouteSpecificPool routeSpecificPool = this.f43788l.get(httpRoute);
            if (routeSpecificPool == null && z) {
                routeSpecificPool = m945a(httpRoute);
                this.f43788l.put(httpRoute, routeSpecificPool);
            }
            return routeSpecificPool;
        } finally {
            this.f43782f.unlock();
        }
    }

    /* renamed from: a */
    public PoolEntryRequest m944a(final HttpRoute httpRoute, final Object obj) {
        final WaitingThreadAborter waitingThreadAborter = new WaitingThreadAborter();
        return new PoolEntryRequest() { // from class: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.1
            @Override // org.apache.http.impl.conn.tsccm.PoolEntryRequest
            /* renamed from: a */
            public void mo930a() {
                ConnPoolByRoute.this.f43782f.lock();
                try {
                    waitingThreadAborter.m902a();
                } finally {
                    ConnPoolByRoute.this.f43782f.unlock();
                }
            }

            @Override // org.apache.http.impl.conn.tsccm.PoolEntryRequest
            /* renamed from: a */
            public BasicPoolEntry mo929a(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException {
                return ConnPoolByRoute.this.m943a(httpRoute, obj, j, timeUnit, waitingThreadAborter);
            }
        };
    }

    /* renamed from: a */
    public BasicPoolEntry m943a(HttpRoute httpRoute, Object obj, long j, TimeUnit timeUnit, WaitingThreadAborter waitingThreadAborter) throws ConnectionPoolTimeoutException, InterruptedException {
        BasicPoolEntry basicPoolEntry = null;
        Date date = j > 0 ? new Date(System.currentTimeMillis() + timeUnit.toMillis(j)) : null;
        this.f43782f.lock();
        try {
            RouteSpecificPool a = m942a(httpRoute, true);
            WaitingThread waitingThread = null;
            while (basicPoolEntry == null) {
                boolean z = false;
                Asserts.m467a(!this.f43791o, "Connection pool shut down");
                if (this.f43781e.mo2133c()) {
                    this.f43781e.mo2143a("[" + httpRoute + "] total kept alive: " + this.f43786j.size() + ", total issued: " + this.f43785i.size() + ", total allocated: " + this.f43793q + " out of " + this.f43792p);
                }
                basicPoolEntry = m937a(a, obj);
                if (basicPoolEntry != null) {
                    break;
                }
                if (a.m924b() > 0) {
                    z = true;
                }
                if (this.f43781e.mo2133c()) {
                    this.f43781e.mo2143a("Available capacity: " + a.m924b() + " out of " + a.m921c() + " [" + httpRoute + "][" + obj + "]");
                }
                if (z && this.f43793q < this.f43792p) {
                    basicPoolEntry = m936a(a, this.f43783g);
                } else if (!z || this.f43786j.isEmpty()) {
                    if (this.f43781e.mo2133c()) {
                        this.f43781e.mo2143a("Need to wait for connection [" + httpRoute + "][" + obj + "]");
                    }
                    if (waitingThread == null) {
                        waitingThread = m946a(this.f43782f.newCondition(), a);
                        waitingThreadAborter.m901a(waitingThread);
                    }
                    a.m925a(waitingThread);
                    this.f43787k.add(waitingThread);
                    boolean a2 = waitingThread.m904a(date);
                    a.m922b(waitingThread);
                    this.f43787k.remove(waitingThread);
                    if (!a2 && date != null && date.getTime() <= System.currentTimeMillis()) {
                        throw new ConnectionPoolTimeoutException("Timeout waiting for connection from pool");
                    }
                } else {
                    m932d();
                    a = m942a(httpRoute, true);
                    basicPoolEntry = m936a(a, this.f43783g);
                }
            }
            return basicPoolEntry;
        } finally {
            this.f43782f.unlock();
        }
    }

    @Deprecated
    public ConnPoolByRoute(ClientConnectionOperator clientConnectionOperator, HttpParams httpParams) {
        this(clientConnectionOperator, ConnManagerParams.m1856a(httpParams), ConnManagerParams.m1852b(httpParams));
    }

    /* renamed from: a */
    public void m940a(BasicPoolEntry basicPoolEntry, boolean z, long j, TimeUnit timeUnit) {
        String str;
        HttpRoute d = basicPoolEntry.m951d();
        if (this.f43781e.mo2133c()) {
            this.f43781e.mo2143a("Releasing connection [" + d + "][" + basicPoolEntry.m1100a() + "]");
        }
        this.f43782f.lock();
        try {
            if (this.f43791o) {
                m941a(basicPoolEntry);
                return;
            }
            this.f43785i.remove(basicPoolEntry);
            RouteSpecificPool a = m942a(d, true);
            if (!z || a.m924b() < 0) {
                m941a(basicPoolEntry);
                a.m928a();
                this.f43793q--;
            } else {
                if (this.f43781e.mo2133c()) {
                    if (j > 0) {
                        str = "for " + j + " " + timeUnit;
                    } else {
                        str = "indefinitely";
                    }
                    this.f43781e.mo2143a("Pooling connection [" + d + "][" + basicPoolEntry.m1100a() + "]; keep alive " + str);
                }
                a.m920c(basicPoolEntry);
                basicPoolEntry.m954a(j, timeUnit);
                this.f43786j.add(basicPoolEntry);
            }
            m938a(a);
        } finally {
            this.f43782f.unlock();
        }
    }

    /* renamed from: a */
    public BasicPoolEntry m937a(RouteSpecificPool routeSpecificPool, Object obj) {
        this.f43782f.lock();
        boolean z = false;
        BasicPoolEntry basicPoolEntry = null;
        while (!z) {
            try {
                basicPoolEntry = routeSpecificPool.m927a(obj);
                if (basicPoolEntry != null) {
                    if (this.f43781e.mo2133c()) {
                        this.f43781e.mo2143a("Getting free connection [" + routeSpecificPool.m919d() + "][" + obj + "]");
                    }
                    this.f43786j.remove(basicPoolEntry);
                    if (basicPoolEntry.m955a(System.currentTimeMillis())) {
                        if (this.f43781e.mo2133c()) {
                            this.f43781e.mo2143a("Closing expired free connection [" + routeSpecificPool.m919d() + "][" + obj + "]");
                        }
                        m941a(basicPoolEntry);
                        routeSpecificPool.m928a();
                        this.f43793q--;
                    } else {
                        this.f43785i.add(basicPoolEntry);
                    }
                } else if (this.f43781e.mo2133c()) {
                    this.f43781e.mo2143a("No free connections [" + routeSpecificPool.m919d() + "][" + obj + "]");
                }
                z = true;
            } finally {
                this.f43782f.unlock();
            }
        }
        return basicPoolEntry;
    }

    /* renamed from: a */
    public BasicPoolEntry m936a(RouteSpecificPool routeSpecificPool, ClientConnectionOperator clientConnectionOperator) {
        if (this.f43781e.mo2133c()) {
            this.f43781e.mo2143a("Creating new connection [" + routeSpecificPool.m919d() + "]");
        }
        BasicPoolEntry basicPoolEntry = new BasicPoolEntry(clientConnectionOperator, routeSpecificPool.m919d(), this.f43789m, this.f43790n);
        this.f43782f.lock();
        try {
            routeSpecificPool.m926a(basicPoolEntry);
            this.f43793q++;
            this.f43785i.add(basicPoolEntry);
            return basicPoolEntry;
        } finally {
            this.f43782f.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006b A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0015, B:9:0x0034, B:10:0x0039, B:12:0x0041, B:14:0x0049, B:15:0x0050, B:16:0x0059, B:18:0x0061, B:21:0x006b), top: B:27:0x0007 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m938a(org.apache.http.impl.conn.tsccm.RouteSpecificPool r4) {
        /*
            r3 = this;
            java.util.concurrent.locks.Lock r0 = r3.f43782f
            r0.lock()
            if (r4 == 0) goto L39
            boolean r0 = r4.m918e()     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L39
            org.apache.commons.logging.Log r0 = r3.f43781e     // Catch: java.lang.Throwable -> L74
            boolean r0 = r0.mo2133c()     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L34
            org.apache.commons.logging.Log r0 = r3.f43781e     // Catch: java.lang.Throwable -> L74
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r1.<init>()     // Catch: java.lang.Throwable -> L74
            java.lang.String r2 = "Notifying thread waiting on pool ["
            r1.append(r2)     // Catch: java.lang.Throwable -> L74
            org.apache.http.conn.routing.HttpRoute r2 = r4.m919d()     // Catch: java.lang.Throwable -> L74
            r1.append(r2)     // Catch: java.lang.Throwable -> L74
            java.lang.String r2 = "]"
            r1.append(r2)     // Catch: java.lang.Throwable -> L74
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L74
            r0.mo2143a(r1)     // Catch: java.lang.Throwable -> L74
        L34:
            org.apache.http.impl.conn.tsccm.WaitingThread r4 = r4.m916g()     // Catch: java.lang.Throwable -> L74
            goto L69
        L39:
            java.util.Queue<org.apache.http.impl.conn.tsccm.WaitingThread> r4 = r3.f43787k     // Catch: java.lang.Throwable -> L74
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L74
            if (r4 != 0) goto L59
            org.apache.commons.logging.Log r4 = r3.f43781e     // Catch: java.lang.Throwable -> L74
            boolean r4 = r4.mo2133c()     // Catch: java.lang.Throwable -> L74
            if (r4 == 0) goto L50
            org.apache.commons.logging.Log r4 = r3.f43781e     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = "Notifying thread waiting on any pool"
            r4.mo2143a(r0)     // Catch: java.lang.Throwable -> L74
        L50:
            java.util.Queue<org.apache.http.impl.conn.tsccm.WaitingThread> r4 = r3.f43787k     // Catch: java.lang.Throwable -> L74
            java.lang.Object r4 = r4.remove()     // Catch: java.lang.Throwable -> L74
            org.apache.http.impl.conn.tsccm.WaitingThread r4 = (org.apache.http.impl.conn.tsccm.WaitingThread) r4     // Catch: java.lang.Throwable -> L74
            goto L69
        L59:
            org.apache.commons.logging.Log r4 = r3.f43781e     // Catch: java.lang.Throwable -> L74
            boolean r4 = r4.mo2133c()     // Catch: java.lang.Throwable -> L74
            if (r4 == 0) goto L68
            org.apache.commons.logging.Log r4 = r3.f43781e     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = "Notifying no-one, there are no waiting threads"
            r4.mo2143a(r0)     // Catch: java.lang.Throwable -> L74
        L68:
            r4 = 0
        L69:
            if (r4 == 0) goto L6e
            r4.m903b()     // Catch: java.lang.Throwable -> L74
        L6e:
            java.util.concurrent.locks.Lock r4 = r3.f43782f
            r4.unlock()
            return
        L74:
            r4 = move-exception
            java.util.concurrent.locks.Lock r0 = r3.f43782f
            r0.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.m938a(org.apache.http.impl.conn.tsccm.RouteSpecificPool):void");
    }
}
