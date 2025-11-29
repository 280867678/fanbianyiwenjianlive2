package p397d.p398a.p420v;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p405r.p407b.C7310b;
import p397d.p398a.p405r.p416h.C7390a;
import p397d.p398a.p405r.p416h.C7393c;
import p397d.p398a.p405r.p416h.EnumC7396e;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.v.a */
/* loaded from: classes2.dex */
public final class C7413a<T> extends AbstractC7415b<T> {

    /* renamed from: a */
    private static final Object[] f29797a = new Object[0];

    /* renamed from: b */
    static final C7414a[] f29798b = new C7414a[0];

    /* renamed from: c */
    static final C7414a[] f29799c = new C7414a[0];

    /* renamed from: f */
    final ReadWriteLock f29802f;

    /* renamed from: g */
    final Lock f29803g;

    /* renamed from: h */
    final Lock f29804h;

    /* renamed from: j */
    long f29806j;

    /* renamed from: e */
    final AtomicReference<C7414a<T>[]> f29801e = new AtomicReference<>(f29798b);

    /* renamed from: d */
    final AtomicReference<Object> f29800d = new AtomicReference<>();

    /* renamed from: i */
    final AtomicReference<Throwable> f29805i = new AtomicReference<>();

    /* renamed from: d.a.v.a$a */
    /* loaded from: classes2.dex */
    public static final class C7414a<T> implements AbstractC7270b, C7390a.AbstractC7391a<Object> {

        /* renamed from: a */
        final AbstractC7256j<? super T> f29807a;

        /* renamed from: b */
        final C7413a<T> f29808b;

        /* renamed from: c */
        boolean f29809c;

        /* renamed from: d */
        boolean f29810d;

        /* renamed from: e */
        C7390a<Object> f29811e;

        /* renamed from: f */
        boolean f29812f;

        /* renamed from: g */
        volatile boolean f29813g;

        /* renamed from: h */
        long f29814h;

        C7414a(AbstractC7256j<? super T> abstractC7256j, C7413a<T> c7413a) {
            this.f29807a = abstractC7256j;
            this.f29808b = c7413a;
        }

        @Override // p397d.p398a.p405r.p416h.C7390a.AbstractC7391a, p397d.p398a.p404q.AbstractC7289g
        /* renamed from: a */
        public boolean mo2388a(Object obj) {
            return this.f29813g || EnumC7396e.accept(obj, this.f29807a);
        }

        /* renamed from: b */
        void m2387b() {
            if (this.f29813g) {
                return;
            }
            synchronized (this) {
                if (this.f29813g) {
                    return;
                }
                if (this.f29809c) {
                    return;
                }
                C7413a<T> c7413a = this.f29808b;
                Lock lock = c7413a.f29803g;
                lock.lock();
                this.f29814h = c7413a.f29806j;
                Object obj = c7413a.f29800d.get();
                lock.unlock();
                this.f29810d = obj != null;
                this.f29809c = true;
                if (obj == null || mo2388a(obj)) {
                    return;
                }
                m2386c();
            }
        }

        /* renamed from: c */
        void m2386c() {
            C7390a<Object> c7390a;
            while (!this.f29813g) {
                synchronized (this) {
                    c7390a = this.f29811e;
                    if (c7390a == null) {
                        this.f29810d = false;
                        return;
                    }
                    this.f29811e = null;
                }
                c7390a.m2437b(this);
            }
        }

        /* renamed from: d */
        void m2385d(Object obj, long j) {
            if (this.f29813g) {
                return;
            }
            if (!this.f29812f) {
                synchronized (this) {
                    if (this.f29813g) {
                        return;
                    }
                    if (this.f29814h == j) {
                        return;
                    }
                    if (this.f29810d) {
                        C7390a<Object> c7390a = this.f29811e;
                        if (c7390a == null) {
                            c7390a = new C7390a<>(4);
                            this.f29811e = c7390a;
                        }
                        c7390a.m2438a(obj);
                        return;
                    }
                    this.f29809c = true;
                    this.f29812f = true;
                }
            }
            mo2388a(obj);
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            if (!this.f29813g) {
                this.f29813g = true;
                this.f29808b.m2391H(this);
            }
        }
    }

    C7413a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f29802f = reentrantReadWriteLock;
        this.f29803g = reentrantReadWriteLock.readLock();
        this.f29804h = reentrantReadWriteLock.writeLock();
    }

    /* renamed from: G */
    public static <T> C7413a<T> m2392G() {
        return new C7413a<>();
    }

    /* renamed from: F */
    boolean m2393F(C7414a<T> c7414a) {
        C7414a<T>[] c7414aArr;
        C7414a<T>[] c7414aArr2;
        do {
            c7414aArr = this.f29801e.get();
            if (c7414aArr == f29799c) {
                return false;
            }
            int length = c7414aArr.length;
            c7414aArr2 = new C7414a[length + 1];
            System.arraycopy(c7414aArr, 0, c7414aArr2, 0, length);
            c7414aArr2[length] = c7414a;
        } while (!this.f29801e.compareAndSet(c7414aArr, c7414aArr2));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H */
    void m2391H(C7414a<T> c7414a) {
        C7414a<T>[] c7414aArr;
        C7414a[] c7414aArr2;
        do {
            c7414aArr = this.f29801e.get();
            int length = c7414aArr.length;
            if (length == 0) {
                return;
            }
            int i = -1;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (c7414aArr[i2] == c7414a) {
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
                c7414aArr2 = f29798b;
            } else {
                C7414a[] c7414aArr3 = new C7414a[length - 1];
                System.arraycopy(c7414aArr, 0, c7414aArr3, 0, i);
                System.arraycopy(c7414aArr, i + 1, c7414aArr3, i, (length - i) - 1);
                c7414aArr2 = c7414aArr3;
            }
        } while (!this.f29801e.compareAndSet(c7414aArr, c7414aArr2));
    }

    /* renamed from: I */
    void m2390I(Object obj) {
        this.f29804h.lock();
        this.f29806j++;
        this.f29800d.lazySet(obj);
        this.f29804h.unlock();
    }

    /* renamed from: J */
    C7414a<T>[] m2389J(Object obj) {
        AtomicReference<C7414a<T>[]> atomicReference = this.f29801e;
        C7414a<T>[] c7414aArr = f29799c;
        C7414a<T>[] andSet = atomicReference.getAndSet(c7414aArr);
        if (andSet != c7414aArr) {
            m2390I(obj);
        }
        return andSet;
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: a */
    public void mo248a(Throwable th) {
        C7310b.m2528d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f29805i.compareAndSet(null, th)) {
            C7403a.m2403p(th);
            return;
        }
        Object error = EnumC7396e.error(th);
        for (C7414a<T> c7414a : m2389J(error)) {
            c7414a.m2385d(error, this.f29806j);
        }
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: b */
    public void mo247b(AbstractC7270b abstractC7270b) {
        if (this.f29805i.get() != null) {
            abstractC7270b.dispose();
        }
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: c */
    public void mo246c(T t) {
        C7310b.m2528d(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f29805i.get() != null) {
            return;
        }
        Object next = EnumC7396e.next(t);
        m2390I(next);
        for (C7414a<T> c7414a : this.f29801e.get()) {
            c7414a.m2385d(next, this.f29806j);
        }
    }

    @Override // p397d.p398a.AbstractC7256j
    public void onComplete() {
        if (!this.f29805i.compareAndSet(null, C7393c.f29765a)) {
            return;
        }
        Object complete = EnumC7396e.complete();
        for (C7414a<T> c7414a : m2389J(complete)) {
            c7414a.m2385d(complete, this.f29806j);
        }
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    protected void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        C7414a<T> c7414a = new C7414a<>(abstractC7256j, this);
        abstractC7256j.mo247b(c7414a);
        if (m2393F(c7414a)) {
            if (c7414a.f29813g) {
                m2391H(c7414a);
                return;
            } else {
                c7414a.m2387b();
                return;
            }
        }
        Throwable th = this.f29805i.get();
        if (th == C7393c.f29765a) {
            abstractC7256j.onComplete();
        } else {
            abstractC7256j.mo248a(th);
        }
    }
}
