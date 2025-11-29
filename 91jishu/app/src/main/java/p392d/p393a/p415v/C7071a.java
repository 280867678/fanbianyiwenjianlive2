package p392d.p393a.p415v;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p400r.p402b.C6968b;
import p392d.p393a.p400r.p411h.C7048a;
import p392d.p393a.p400r.p411h.C7051c;
import p392d.p393a.p400r.p411h.EnumC7054e;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.v.a */
/* loaded from: classes2.dex */
public final class C7071a<T> extends AbstractC7073b<T> {

    /* renamed from: a */
    private static final Object[] f29039a = new Object[0];

    /* renamed from: b */
    static final C7072a[] f29040b = new C7072a[0];

    /* renamed from: c */
    static final C7072a[] f29041c = new C7072a[0];

    /* renamed from: f */
    final ReadWriteLock f29044f;

    /* renamed from: g */
    final Lock f29045g;

    /* renamed from: h */
    final Lock f29046h;

    /* renamed from: j */
    long f29048j;

    /* renamed from: e */
    final AtomicReference<C7072a<T>[]> f29043e = new AtomicReference<>(f29040b);

    /* renamed from: d */
    final AtomicReference<Object> f29042d = new AtomicReference<>();

    /* renamed from: i */
    final AtomicReference<Throwable> f29047i = new AtomicReference<>();

    /* renamed from: d.a.v.a$a */
    /* loaded from: classes2.dex */
    public static final class C7072a<T> implements AbstractC6928b, C7048a.AbstractC7049a<Object> {

        /* renamed from: a */
        final AbstractC6914j<? super T> f29049a;

        /* renamed from: b */
        final C7071a<T> f29050b;

        /* renamed from: c */
        boolean f29051c;

        /* renamed from: d */
        boolean f29052d;

        /* renamed from: e */
        C7048a<Object> f29053e;

        /* renamed from: f */
        boolean f29054f;

        /* renamed from: g */
        volatile boolean f29055g;

        /* renamed from: h */
        long f29056h;

        C7072a(AbstractC6914j<? super T> abstractC6914j, C7071a<T> c7071a) {
            this.f29049a = abstractC6914j;
            this.f29050b = c7071a;
        }

        @Override // p392d.p393a.p400r.p411h.C7048a.AbstractC7049a, p392d.p393a.p399q.AbstractC6947g
        /* renamed from: a */
        public boolean mo2259a(Object obj) {
            return this.f29055g || EnumC7054e.accept(obj, this.f29049a);
        }

        /* renamed from: b */
        void m2258b() {
            if (this.f29055g) {
                return;
            }
            synchronized (this) {
                if (this.f29055g) {
                    return;
                }
                if (this.f29051c) {
                    return;
                }
                C7071a<T> c7071a = this.f29050b;
                Lock lock = c7071a.f29045g;
                lock.lock();
                this.f29056h = c7071a.f29048j;
                Object obj = c7071a.f29042d.get();
                lock.unlock();
                this.f29052d = obj != null;
                this.f29051c = true;
                if (obj == null || mo2259a(obj)) {
                    return;
                }
                m2257c();
            }
        }

        /* renamed from: c */
        void m2257c() {
            C7048a<Object> c7048a;
            while (!this.f29055g) {
                synchronized (this) {
                    c7048a = this.f29053e;
                    if (c7048a == null) {
                        this.f29052d = false;
                        return;
                    }
                    this.f29053e = null;
                }
                c7048a.m2308b(this);
            }
        }

        /* renamed from: d */
        void m2256d(Object obj, long j) {
            if (this.f29055g) {
                return;
            }
            if (!this.f29054f) {
                synchronized (this) {
                    if (this.f29055g) {
                        return;
                    }
                    if (this.f29056h == j) {
                        return;
                    }
                    if (this.f29052d) {
                        C7048a<Object> c7048a = this.f29053e;
                        if (c7048a == null) {
                            c7048a = new C7048a<>(4);
                            this.f29053e = c7048a;
                        }
                        c7048a.m2309a(obj);
                        return;
                    }
                    this.f29051c = true;
                    this.f29054f = true;
                }
            }
            mo2259a(obj);
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            if (!this.f29055g) {
                this.f29055g = true;
                this.f29050b.m2262H(this);
            }
        }
    }

    C7071a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f29044f = reentrantReadWriteLock;
        this.f29045g = reentrantReadWriteLock.readLock();
        this.f29046h = reentrantReadWriteLock.writeLock();
    }

    /* renamed from: G */
    public static <T> C7071a<T> m2263G() {
        return new C7071a<>();
    }

    /* renamed from: F */
    boolean m2264F(C7072a<T> c7072a) {
        C7072a<T>[] c7072aArr;
        C7072a<T>[] c7072aArr2;
        do {
            c7072aArr = this.f29043e.get();
            if (c7072aArr == f29041c) {
                return false;
            }
            int length = c7072aArr.length;
            c7072aArr2 = new C7072a[length + 1];
            System.arraycopy(c7072aArr, 0, c7072aArr2, 0, length);
            c7072aArr2[length] = c7072a;
        } while (!this.f29043e.compareAndSet(c7072aArr, c7072aArr2));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H */
    void m2262H(C7072a<T> c7072a) {
        C7072a<T>[] c7072aArr;
        C7072a[] c7072aArr2;
        do {
            c7072aArr = this.f29043e.get();
            int length = c7072aArr.length;
            if (length == 0) {
                return;
            }
            int i = -1;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (c7072aArr[i2] == c7072a) {
                    i = i2;
                    break;
                } else {
                    i2++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                c7072aArr2 = f29040b;
            } else {
                C7072a[] c7072aArr3 = new C7072a[length - 1];
                System.arraycopy(c7072aArr, 0, c7072aArr3, 0, i);
                System.arraycopy(c7072aArr, i + 1, c7072aArr3, i, (length - i) - 1);
                c7072aArr2 = c7072aArr3;
            }
        } while (!this.f29043e.compareAndSet(c7072aArr, c7072aArr2));
    }

    /* renamed from: I */
    void m2261I(Object obj) {
        this.f29046h.lock();
        this.f29048j++;
        this.f29042d.lazySet(obj);
        this.f29046h.unlock();
    }

    /* renamed from: J */
    C7072a<T>[] m2260J(Object obj) {
        AtomicReference<C7072a<T>[]> atomicReference = this.f29043e;
        C7072a<T>[] c7072aArr = f29041c;
        C7072a<T>[] andSet = atomicReference.getAndSet(c7072aArr);
        if (andSet != c7072aArr) {
            m2261I(obj);
        }
        return andSet;
    }

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: a */
    public void mo216a(Throwable th) {
        C6968b.m2399d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f29047i.compareAndSet(null, th)) {
            C7061a.m2274p(th);
            return;
        }
        Object error = EnumC7054e.error(th);
        for (C7072a<T> c7072a : m2260J(error)) {
            c7072a.m2256d(error, this.f29048j);
        }
    }

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: b */
    public void mo215b(AbstractC6928b abstractC6928b) {
        if (this.f29047i.get() != null) {
            abstractC6928b.dispose();
        }
    }

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: c */
    public void mo214c(T t) {
        C6968b.m2399d(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f29047i.get() != null) {
            return;
        }
        Object next = EnumC7054e.next(t);
        m2261I(next);
        for (C7072a<T> c7072a : this.f29043e.get()) {
            c7072a.m2256d(next, this.f29048j);
        }
    }

    @Override // p392d.p393a.AbstractC6914j
    public void onComplete() {
        if (!this.f29047i.compareAndSet(null, C7051c.f29007a)) {
            return;
        }
        Object complete = EnumC7054e.complete();
        for (C7072a<T> c7072a : m2260J(complete)) {
            c7072a.m2256d(complete, this.f29048j);
        }
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    protected void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        C7072a<T> c7072a = new C7072a<>(abstractC6914j, this);
        abstractC6914j.mo215b(c7072a);
        if (m2264F(c7072a)) {
            if (c7072a.f29055g) {
                m2262H(c7072a);
                return;
            } else {
                c7072a.m2258b();
                return;
            }
        }
        Throwable th = this.f29047i.get();
        if (th == C7051c.f29007a) {
            abstractC6914j.onComplete();
        } else {
            abstractC6914j.mo216a(th);
        }
    }
}
