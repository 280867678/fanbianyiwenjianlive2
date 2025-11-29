package org.apache.http.pool;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.http.concurrent.FutureCallback;
import org.apache.http.pool.PoolEntry;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

/* loaded from: classes3.dex */
public abstract class AbstractConnPool<T, C, E extends PoolEntry<T, C>> implements ConnPool<T, E>, ConnPoolControl<T> {

    /* renamed from: c */
    public final ConnFactory<T, C> f44131c;

    /* renamed from: i */
    public volatile boolean f44137i;

    /* renamed from: j */
    public volatile int f44138j;

    /* renamed from: k */
    public volatile int f44139k;

    /* renamed from: l */
    public volatile int f44140l;

    /* renamed from: a */
    public final Lock f44129a = new ReentrantLock();

    /* renamed from: b */
    public final Condition f44130b = this.f44129a.newCondition();

    /* renamed from: d */
    public final Map<T, RouteSpecificPool<T, C, E>> f44132d = new HashMap();

    /* renamed from: e */
    public final Set<E> f44133e = new HashSet();

    /* renamed from: f */
    public final LinkedList<E> f44134f = new LinkedList<>();

    /* renamed from: g */
    public final LinkedList<Future<E>> f44135g = new LinkedList<>();

    /* renamed from: h */
    public final Map<T, Integer> f44136h = new HashMap();

    public AbstractConnPool(ConnFactory<T, C> connFactory, int i, int i2) {
        Args.m475a(connFactory, "Connection factory");
        this.f44131c = connFactory;
        Args.m471b(i, "Max per route value");
        this.f44138j = i;
        Args.m471b(i2, "Max total value");
        this.f44139k = i2;
    }

    /* renamed from: d */
    public static Exception m582d() {
        return new CancellationException("Operation aborted");
    }

    /* renamed from: a */
    public abstract E mo600a(T t, C c);

    /* renamed from: a */
    public void m595a(E e) {
    }

    /* renamed from: b */
    public void m588b(E e) {
    }

    /* renamed from: c */
    public void m583c(E e) {
    }

    /* renamed from: d */
    public boolean mo580d(E e) {
        return true;
    }

    /* renamed from: e */
    public final void m579e() {
        Iterator<Map.Entry<T, RouteSpecificPool<T, C, E>>> it = this.f44132d.entrySet().iterator();
        while (it.hasNext()) {
            RouteSpecificPool<T, C, E> value = it.next().getValue();
            if (value.m548e() + value.m559a() == 0) {
                it.remove();
            }
        }
    }

    /* renamed from: f */
    public void m578f() throws IOException {
        if (!this.f44137i) {
            this.f44137i = true;
            this.f44129a.lock();
            try {
                Iterator<E> it = this.f44134f.iterator();
                while (it.hasNext()) {
                    it.next().mo574a();
                }
                for (E e : this.f44133e) {
                    e.mo574a();
                }
                for (RouteSpecificPool<T, C, E> routeSpecificPool : this.f44132d.values()) {
                    routeSpecificPool.m546g();
                }
                this.f44132d.clear();
                this.f44133e.clear();
                this.f44134f.clear();
            } finally {
                this.f44129a.unlock();
            }
        }
    }

    public String toString() {
        this.f44129a.lock();
        try {
            return "[leased: " + this.f44133e + "][available: " + this.f44134f + "][pending: " + this.f44135g + "]";
        } finally {
            this.f44129a.unlock();
        }
    }

    /* renamed from: b */
    public Future<E> m590b(T t, Object obj) {
        return m598a(t, obj, null);
    }

    /* renamed from: c */
    public final RouteSpecificPool<T, C, E> m585c(final T t) {
        RouteSpecificPool<T, C, E> routeSpecificPool = this.f44132d.get(t);
        if (routeSpecificPool != null) {
            return routeSpecificPool;
        }
        RouteSpecificPool<T, C, E> routeSpecificPool2 = (RouteSpecificPool<T, C, E>) new RouteSpecificPool<T, C, E>(t) { // from class: org.apache.http.pool.AbstractConnPool.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // org.apache.http.pool.RouteSpecificPool
            /* renamed from: b */
            public E mo553b(C c) {
                return (E) AbstractConnPool.this.mo600a((AbstractConnPool) t, (Object) c);
            }
        };
        this.f44132d.put(t, routeSpecificPool2);
        return routeSpecificPool2;
    }

    /* renamed from: d */
    public PoolStats m581d(T t) {
        Args.m475a(t, "Route");
        this.f44129a.lock();
        try {
            RouteSpecificPool<T, C, E> c = m585c((AbstractConnPool<T, C, E>) t);
            return new PoolStats(c.m549d(), c.m548e(), c.m554b(), m601a((AbstractConnPool<T, C, E>) t));
        } finally {
            this.f44129a.unlock();
        }
    }

    /* renamed from: b */
    public void m591b(int i) {
        Args.m471b(i, "Max value");
        this.f44129a.lock();
        try {
            this.f44139k = i;
        } finally {
            this.f44129a.unlock();
        }
    }

    /* renamed from: a */
    public Future<E> m598a(final T t, final Object obj, final FutureCallback<E> futureCallback) {
        Args.m475a(t, "Route");
        Asserts.m467a(!this.f44137i, "Connection pool shut down");
        return (Future<E>) new Future<E>() { // from class: org.apache.http.pool.AbstractConnPool.2

            /* renamed from: a */
            public final AtomicBoolean f44142a = new AtomicBoolean(false);

            /* renamed from: b */
            public final AtomicBoolean f44143b = new AtomicBoolean(false);

            /* renamed from: c */
            public final AtomicReference<E> f44144c = new AtomicReference<>(null);

            /* JADX WARN: Finally extract failed */
            @Override // java.util.concurrent.Future
            public boolean cancel(boolean z) {
                if (!this.f44143b.compareAndSet(false, true)) {
                    return false;
                }
                this.f44142a.set(true);
                AbstractConnPool.this.f44129a.lock();
                try {
                    AbstractConnPool.this.f44130b.signalAll();
                    AbstractConnPool.this.f44129a.unlock();
                    FutureCallback futureCallback2 = futureCallback;
                    if (futureCallback2 != null) {
                        futureCallback2.m1889b();
                    }
                    return true;
                } catch (Throwable th) {
                    AbstractConnPool.this.f44129a.unlock();
                    throw th;
                }
            }

            @Override // java.util.concurrent.Future
            public boolean isCancelled() {
                return this.f44142a.get();
            }

            @Override // java.util.concurrent.Future
            public boolean isDone() {
                return this.f44143b.get();
            }

            @Override // java.util.concurrent.Future
            public E get() throws InterruptedException, ExecutionException {
                try {
                    return (E) get(0L, TimeUnit.MILLISECONDS);
                } catch (TimeoutException e) {
                    throw new ExecutionException(e);
                }
            }

            @Override // java.util.concurrent.Future
            public E get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
                E e;
                while (true) {
                    synchronized (this) {
                        try {
                            E e2 = this.f44144c.get();
                            if (e2 != null) {
                                return e2;
                            }
                            if (!this.f44143b.get()) {
                                e = (E) AbstractConnPool.this.m599a(t, obj, j, timeUnit, this);
                                if (AbstractConnPool.this.f44140l <= 0 || e.m565g() + AbstractConnPool.this.f44140l > System.currentTimeMillis() || AbstractConnPool.this.mo580d((AbstractConnPool) e)) {
                                    break;
                                }
                                e.mo574a();
                                AbstractConnPool.this.m594a((AbstractConnPool) e, false);
                            } else {
                                throw new ExecutionException(AbstractConnPool.m582d());
                            }
                        } catch (IOException e3) {
                            if (this.f44143b.compareAndSet(false, true) && futureCallback != null) {
                                futureCallback.m1891a((Exception) e3);
                            }
                            throw new ExecutionException(e3);
                        }
                    }
                }
                if (this.f44143b.compareAndSet(false, true)) {
                    this.f44144c.set(e);
                    this.f44143b.set(true);
                    AbstractConnPool.this.m595a((AbstractConnPool) e);
                    if (futureCallback != null) {
                        futureCallback.m1890a((FutureCallback) e);
                    }
                    return e;
                }
                AbstractConnPool.this.m594a((AbstractConnPool) e, true);
                throw new ExecutionException(AbstractConnPool.m582d());
            }
        };
    }

    /* renamed from: c */
    public PoolStats m587c() {
        this.f44129a.lock();
        try {
            return new PoolStats(this.f44133e.size(), this.f44135g.size(), this.f44134f.size(), this.f44139k);
        } finally {
            this.f44129a.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final E m599a(T t, Object obj, long j, TimeUnit timeUnit, Future<E> future) throws IOException, InterruptedException, ExecutionException, TimeoutException {
        E e;
        Date date = j > 0 ? new Date(System.currentTimeMillis() + timeUnit.toMillis(j)) : null;
        this.f44129a.lock();
        try {
            RouteSpecificPool c = m585c((AbstractConnPool<T, C, E>) t);
            while (true) {
                boolean z = true;
                Asserts.m467a(!this.f44137i, "Connection pool shut down");
                if (!future.isCancelled()) {
                    while (true) {
                        e = (E) c.m550c(obj);
                        if (e == null) {
                            break;
                        }
                        if (e.mo573a(System.currentTimeMillis())) {
                            e.mo574a();
                        }
                        if (!e.mo564h()) {
                            break;
                        }
                        this.f44134f.remove(e);
                        c.m555a(e, false);
                    }
                    if (e != null) {
                        this.f44134f.remove(e);
                        this.f44133e.add(e);
                        m583c((AbstractConnPool<T, C, E>) e);
                        return e;
                    }
                    int a = m601a((AbstractConnPool<T, C, E>) t);
                    int max = Math.max(0, (c.m559a() + 1) - a);
                    if (max > 0) {
                        for (int i = 0; i < max; i++) {
                            PoolEntry c2 = c.m551c();
                            if (c2 == null) {
                                break;
                            }
                            c2.mo574a();
                            this.f44134f.remove(c2);
                            c.m556a((RouteSpecificPool) c2);
                        }
                    }
                    if (c.m559a() < a) {
                        int max2 = Math.max(this.f44139k - this.f44133e.size(), 0);
                        if (max2 > 0) {
                            if (this.f44134f.size() > max2 - 1 && !this.f44134f.isEmpty()) {
                                E removeLast = this.f44134f.removeLast();
                                removeLast.mo574a();
                                m585c((AbstractConnPool<T, C, E>) removeLast.m567e()).m556a((RouteSpecificPool) removeLast);
                            }
                            E e2 = (E) c.m558a((RouteSpecificPool) this.f44131c.mo577a(t));
                            this.f44133e.add(e2);
                            return e2;
                        }
                    }
                    c.m557a((Future) future);
                    this.f44135g.add(future);
                    if (date != null) {
                        z = this.f44130b.awaitUntil(date);
                    } else {
                        this.f44130b.await();
                    }
                    if (!future.isCancelled()) {
                        c.m552b((Future) future);
                        this.f44135g.remove(future);
                        if (!z && date != null && date.getTime() <= System.currentTimeMillis()) {
                            throw new TimeoutException("Timeout waiting for connection");
                        }
                    } else {
                        throw new ExecutionException(m582d());
                    }
                } else {
                    throw new ExecutionException(m582d());
                }
            }
        } finally {
            this.f44129a.unlock();
        }
    }

    @Override // org.apache.http.pool.ConnPoolControl
    /* renamed from: b */
    public int mo575b(T t) {
        Args.m475a(t, "Route");
        this.f44129a.lock();
        try {
            return m601a((AbstractConnPool<T, C, E>) t);
        } finally {
            this.f44129a.unlock();
        }
    }

    /* renamed from: c */
    public void m586c(int i) {
        this.f44140l = i;
    }

    /* renamed from: b */
    public void m592b() {
        final long currentTimeMillis = System.currentTimeMillis();
        mo593a((PoolEntryCallback) new PoolEntryCallback<T, C>() { // from class: org.apache.http.pool.AbstractConnPool.4
            @Override // org.apache.http.pool.PoolEntryCallback
            /* renamed from: a */
            public void mo563a(PoolEntry<T, C> poolEntry) {
                if (poolEntry.mo573a(currentTimeMillis)) {
                    poolEntry.mo574a();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m594a(E e, boolean z) {
        this.f44129a.lock();
        try {
            if (this.f44133e.remove(e)) {
                RouteSpecificPool c = m585c((AbstractConnPool<T, C, E>) e.m567e());
                c.m555a(e, z);
                if (!z || this.f44137i) {
                    e.mo574a();
                } else {
                    this.f44134f.addFirst(e);
                }
                m588b((AbstractConnPool<T, C, E>) e);
                Future<E> f = c.m547f();
                if (f != null) {
                    this.f44135g.remove(f);
                } else {
                    f = this.f44135g.poll();
                }
                if (f != null) {
                    this.f44130b.signalAll();
                }
            }
        } finally {
            this.f44129a.unlock();
        }
    }

    /* renamed from: a */
    public final int m601a(T t) {
        Integer num = this.f44136h.get(t);
        return num != null ? num.intValue() : this.f44138j;
    }

    /* renamed from: a */
    public void m603a(int i) {
        Args.m471b(i, "Max per route value");
        this.f44129a.lock();
        try {
            this.f44138j = i;
        } finally {
            this.f44129a.unlock();
        }
    }

    @Override // org.apache.http.pool.ConnPoolControl
    /* renamed from: a */
    public void mo576a(T t, int i) {
        Args.m475a(t, "Route");
        this.f44129a.lock();
        try {
            if (i > -1) {
                this.f44136h.put(t, Integer.valueOf(i));
            } else {
                this.f44136h.remove(t);
            }
        } finally {
            this.f44129a.unlock();
        }
    }

    /* renamed from: a */
    public void mo593a(PoolEntryCallback<T, C> poolEntryCallback) {
        this.f44129a.lock();
        try {
            Iterator<E> it = this.f44134f.iterator();
            while (it.hasNext()) {
                E next = it.next();
                poolEntryCallback.mo563a(next);
                if (next.mo564h()) {
                    m585c((AbstractConnPool<T, C, E>) next.m567e()).m556a((RouteSpecificPool<T, C, E>) next);
                    it.remove();
                }
            }
            m579e();
        } finally {
            this.f44129a.unlock();
        }
    }

    /* renamed from: a */
    public void m602a(long j, TimeUnit timeUnit) {
        Args.m475a(timeUnit, "Time unit");
        long millis = timeUnit.toMillis(j);
        if (millis < 0) {
            millis = 0;
        }
        final long currentTimeMillis = System.currentTimeMillis() - millis;
        mo593a((PoolEntryCallback) new PoolEntryCallback<T, C>() { // from class: org.apache.http.pool.AbstractConnPool.3
            @Override // org.apache.http.pool.PoolEntryCallback
            /* renamed from: a */
            public void mo563a(PoolEntry<T, C> poolEntry) {
                if (poolEntry.m565g() <= currentTimeMillis) {
                    poolEntry.mo574a();
                }
            }
        });
    }
}
