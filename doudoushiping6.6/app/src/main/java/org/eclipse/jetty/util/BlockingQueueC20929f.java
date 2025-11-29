package org.eclipse.jetty.util;

import java.util.AbstractList;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: org.eclipse.jetty.util.f */
/* loaded from: classes.dex */
public class BlockingQueueC20929f<E> extends AbstractList<E> implements BlockingQueue<E> {

    /* renamed from: a */
    public final int f65152a;

    /* renamed from: b */
    public final int f65153b;

    /* renamed from: c */
    private final int f65154c;

    /* renamed from: d */
    private final AtomicInteger f65155d;

    /* renamed from: e */
    private final int f65156e;

    /* renamed from: f */
    private volatile int f65157f;

    /* renamed from: g */
    private Object[] f65158g;

    /* renamed from: h */
    private final ReentrantLock f65159h;

    /* renamed from: i */
    private final Condition f65160i;

    /* renamed from: j */
    private int f65161j;

    /* renamed from: k */
    private long f65162k;

    /* renamed from: l */
    private long f65163l;

    /* renamed from: m */
    private long f65164m;

    /* renamed from: n */
    private long f65165n;

    /* renamed from: o */
    private long f65166o;

    /* renamed from: p */
    private long f65167p;

    /* renamed from: q */
    private long f65168q;

    /* renamed from: r */
    private long f65169r;

    /* renamed from: s */
    private final ReentrantLock f65170s;

    /* renamed from: t */
    private int f65171t;

    public BlockingQueueC20929f() {
        this.f65152a = 128;
        this.f65153b = 64;
        this.f65155d = new AtomicInteger();
        this.f65159h = new ReentrantLock();
        this.f65160i = this.f65159h.newCondition();
        this.f65170s = new ReentrantLock();
        this.f65158g = new Object[128];
        this.f65156e = 64;
        this.f65157f = this.f65158g.length;
        this.f65154c = Integer.MAX_VALUE;
    }

    public BlockingQueueC20929f(int i) {
        this.f65152a = 128;
        this.f65153b = 64;
        this.f65155d = new AtomicInteger();
        this.f65159h = new ReentrantLock();
        this.f65160i = this.f65159h.newCondition();
        this.f65170s = new ReentrantLock();
        this.f65158g = new Object[i];
        this.f65157f = this.f65158g.length;
        this.f65156e = -1;
        this.f65154c = i;
    }

    public BlockingQueueC20929f(int i, int i2) {
        this.f65152a = 128;
        this.f65153b = 64;
        this.f65155d = new AtomicInteger();
        this.f65159h = new ReentrantLock();
        this.f65160i = this.f65159h.newCondition();
        this.f65170s = new ReentrantLock();
        this.f65158g = new Object[i];
        this.f65157f = this.f65158g.length;
        this.f65156e = i2;
        this.f65154c = Integer.MAX_VALUE;
    }

    public BlockingQueueC20929f(int i, int i2, int i3) {
        this.f65152a = 128;
        this.f65153b = 64;
        this.f65155d = new AtomicInteger();
        this.f65159h = new ReentrantLock();
        this.f65160i = this.f65159h.newCondition();
        this.f65170s = new ReentrantLock();
        if (i <= i3) {
            this.f65158g = new Object[i];
            this.f65157f = this.f65158g.length;
            this.f65156e = i2;
            this.f65154c = i3;
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public int m3314a() {
        return this.f65157f;
    }

    /* renamed from: b */
    public int m3313b() {
        return this.f65154c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.concurrent.BlockingQueue, java.util.Queue
    public boolean add(E e) {
        return offer(e);
    }

    @Override // java.util.Queue
    public E element() {
        E peek = peek();
        if (peek != null) {
            return peek;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Queue
    public E peek() {
        E e = null;
        if (this.f65155d.get() == 0) {
            return null;
        }
        this.f65159h.lock();
        try {
            if (this.f65155d.get() > 0) {
                e = (E) this.f65158g[this.f65161j];
            }
            return e;
        } finally {
            this.f65159h.unlock();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.util.concurrent.BlockingQueue, java.util.Queue
    public boolean offer(E e) {
        if (e != null) {
            this.f65170s.lock();
            try {
                boolean z = false;
                if (this.f65155d.get() < this.f65154c) {
                    if (this.f65155d.get() == this.f65157f) {
                        this.f65159h.lock();
                        if (!m3311d()) {
                            this.f65159h.unlock();
                        } else {
                            this.f65159h.unlock();
                        }
                    }
                    this.f65158g[this.f65171t] = e;
                    this.f65171t = (this.f65171t + 1) % this.f65157f;
                    if (this.f65155d.getAndIncrement() == 0) {
                        z = true;
                    }
                    if (z) {
                        this.f65159h.lock();
                        try {
                            this.f65160i.signal();
                            this.f65159h.unlock();
                        } catch (Throwable th) {
                            this.f65159h.unlock();
                            throw th;
                        }
                    }
                    return true;
                }
                return false;
            } finally {
                this.f65170s.unlock();
            }
        } else {
            throw new NullPointerException();
        }
    }

    @Override // java.util.Queue
    public E poll() {
        E e = null;
        if (this.f65155d.get() == 0) {
            return null;
        }
        this.f65159h.lock();
        try {
            if (this.f65155d.get() > 0) {
                int i = this.f65161j;
                e = (E) this.f65158g[i];
                this.f65158g[i] = null;
                this.f65161j = (i + 1) % this.f65157f;
                if (this.f65155d.decrementAndGet() > 0) {
                    this.f65160i.signal();
                }
            }
            return e;
        } finally {
            this.f65159h.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        this.f65159h.lockInterruptibly();
        while (this.f65155d.get() == 0) {
            try {
                try {
                    this.f65160i.await();
                } catch (InterruptedException e) {
                    this.f65160i.signal();
                    throw e;
                }
            } finally {
                this.f65159h.unlock();
            }
        }
        int i = this.f65161j;
        E e2 = (E) this.f65158g[i];
        this.f65158g[i] = null;
        this.f65161j = (i + 1) % this.f65157f;
        if (this.f65155d.decrementAndGet() > 0) {
            this.f65160i.signal();
        }
        return e2;
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        this.f65159h.lockInterruptibly();
        while (this.f65155d.get() == 0) {
            try {
                try {
                    if (nanos <= 0) {
                        return null;
                    }
                    nanos = this.f65160i.awaitNanos(nanos);
                } catch (InterruptedException e) {
                    this.f65160i.signal();
                    throw e;
                }
            } finally {
                this.f65159h.unlock();
            }
        }
        E e2 = (E) this.f65158g[this.f65161j];
        this.f65158g[this.f65161j] = null;
        this.f65161j = (this.f65161j + 1) % this.f65157f;
        if (this.f65155d.decrementAndGet() > 0) {
            this.f65160i.signal();
        }
        return e2;
    }

    @Override // java.util.Queue
    public E remove() {
        E poll = poll();
        if (poll != null) {
            return poll;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f65170s.lock();
        try {
            this.f65159h.lock();
            this.f65161j = 0;
            this.f65171t = 0;
            this.f65155d.set(0);
            this.f65159h.unlock();
        } finally {
            this.f65170s.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f65155d.get() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f65155d.get();
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        this.f65170s.lock();
        try {
            this.f65159h.lock();
            if (i < 0 || i >= this.f65155d.get()) {
                throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f65155d + ")");
            }
            int i2 = this.f65161j + i;
            if (i2 >= this.f65157f) {
                i2 -= this.f65157f;
            }
            E e = (E) this.f65158g[i2];
            this.f65159h.unlock();
            return e;
        } finally {
            this.f65170s.unlock();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i) {
        this.f65170s.lock();
        try {
            this.f65159h.lock();
            if (i < 0 || i >= this.f65155d.get()) {
                throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f65155d + ")");
            }
            int i2 = this.f65161j + i;
            if (i2 >= this.f65157f) {
                i2 -= this.f65157f;
            }
            E e = (E) this.f65158g[i2];
            if (i2 < this.f65171t) {
                System.arraycopy(this.f65158g, i2 + 1, this.f65158g, i2, this.f65171t - i2);
                this.f65171t--;
                this.f65155d.decrementAndGet();
            } else {
                System.arraycopy(this.f65158g, i2 + 1, this.f65158g, i2, (this.f65157f - i2) - 1);
                if (this.f65171t > 0) {
                    this.f65158g[this.f65157f] = this.f65158g[0];
                    System.arraycopy(this.f65158g, 1, this.f65158g, 0, this.f65171t - 1);
                    this.f65171t--;
                } else {
                    this.f65171t = this.f65157f - 1;
                }
                this.f65155d.decrementAndGet();
            }
            this.f65159h.unlock();
            return e;
        } finally {
            this.f65170s.unlock();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        if (e != null) {
            this.f65170s.lock();
            try {
                this.f65159h.lock();
                if (i < 0 || i >= this.f65155d.get()) {
                    throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f65155d + ")");
                }
                int i2 = this.f65161j + i;
                if (i2 >= this.f65157f) {
                    i2 -= this.f65157f;
                }
                E e2 = (E) this.f65158g[i2];
                this.f65158g[i2] = e;
                this.f65159h.unlock();
                return e2;
            } finally {
                this.f65170s.unlock();
            }
        } else {
            throw new NullPointerException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        if (e != null) {
            this.f65170s.lock();
            try {
                this.f65159h.lock();
                if (i < 0 || i > this.f65155d.get()) {
                    throw new IndexOutOfBoundsException("!(0<" + i + "<=" + this.f65155d + ")");
                }
                if (i == this.f65155d.get()) {
                    add(e);
                } else {
                    if (this.f65171t == this.f65161j && !m3311d()) {
                        throw new IllegalStateException("full");
                    }
                    int i2 = this.f65161j + i;
                    if (i2 >= this.f65157f) {
                        i2 -= this.f65157f;
                    }
                    this.f65155d.incrementAndGet();
                    this.f65171t = (this.f65171t + 1) % this.f65157f;
                    if (i2 < this.f65171t) {
                        System.arraycopy(this.f65158g, i2, this.f65158g, i2 + 1, this.f65171t - i2);
                        this.f65158g[i2] = e;
                    } else {
                        if (this.f65171t > 0) {
                            System.arraycopy(this.f65158g, 0, this.f65158g, 1, this.f65171t);
                            this.f65158g[0] = this.f65158g[this.f65157f - 1];
                        }
                        System.arraycopy(this.f65158g, i2, this.f65158g, i2 + 1, (this.f65157f - i2) - 1);
                        this.f65158g[i2] = e;
                    }
                }
                this.f65159h.unlock();
            } finally {
                this.f65170s.unlock();
            }
        } else {
            throw new NullPointerException();
        }
    }

    /* renamed from: d */
    private boolean m3311d() {
        int i;
        if (this.f65156e <= 0) {
            return false;
        }
        this.f65170s.lock();
        try {
            this.f65159h.lock();
            int i2 = this.f65161j;
            int i3 = this.f65171t;
            Object[] objArr = new Object[this.f65157f + this.f65156e];
            if (i2 < i3) {
                i = i3 - i2;
                System.arraycopy(this.f65158g, i2, objArr, 0, i);
            } else {
                if (i2 <= i3 && this.f65155d.get() <= 0) {
                    i = 0;
                }
                i = (this.f65157f + i3) - i2;
                int i4 = this.f65157f - i2;
                System.arraycopy(this.f65158g, i2, objArr, 0, i4);
                System.arraycopy(this.f65158g, 0, objArr, i4, i3);
            }
            this.f65158g = objArr;
            this.f65157f = this.f65158g.length;
            this.f65161j = 0;
            this.f65171t = i;
            this.f65159h.unlock();
            return true;
        } finally {
            this.f65170s.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E e, long j, TimeUnit timeUnit) throws InterruptedException {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e) throws InterruptedException {
        if (!add(e)) {
            throw new IllegalStateException("full");
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        this.f65170s.lock();
        try {
            this.f65159h.lock();
            int a = m3314a() - size();
            this.f65159h.unlock();
            return a;
        } finally {
            this.f65170s.unlock();
        }
    }

    /* renamed from: c */
    long m3312c() {
        long j = this.f65162k;
        this.f65162k = j + 1;
        long j2 = this.f65163l;
        this.f65163l = j2 + 1;
        long j3 = j + j2;
        long j4 = this.f65164m;
        this.f65164m = j4 + 1;
        long j5 = j3 + j4;
        long j6 = this.f65165n;
        this.f65165n = j6 + 1;
        long j7 = j5 + j6;
        long j8 = this.f65166o;
        this.f65166o = j8 + 1;
        long j9 = j7 + j8;
        long j10 = this.f65167p;
        this.f65167p = j10 + 1;
        long j11 = j9 + j10;
        long j12 = this.f65168q;
        this.f65168q = j12 + 1;
        long j13 = j11 + j12;
        long j14 = this.f65169r;
        this.f65169r = 1 + j14;
        return j13 + j14;
    }
}
