package p393d.p394a.p416v;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p401r.p403b.C6941b;
import p393d.p394a.p401r.p412h.C7021a;
import p393d.p394a.p401r.p412h.C7024c;
import p393d.p394a.p401r.p412h.EnumC7027e;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.v.a */
/* loaded from: classes2.dex */
public final class C7044a<T> extends AbstractC7046b<T> {

    /* renamed from: a */
    private static final Object[] f26190a = new Object[0];

    /* renamed from: b */
    static final C7045a[] f26191b = new C7045a[0];

    /* renamed from: c */
    static final C7045a[] f26192c = new C7045a[0];

    /* renamed from: f */
    final ReadWriteLock f26195f;

    /* renamed from: g */
    final Lock f26196g;

    /* renamed from: h */
    final Lock f26197h;

    /* renamed from: j */
    long f26199j;

    /* renamed from: e */
    final AtomicReference<C7045a<T>[]> f26194e = new AtomicReference<>(f26191b);

    /* renamed from: d */
    final AtomicReference<Object> f26193d = new AtomicReference<>();

    /* renamed from: i */
    final AtomicReference<Throwable> f26198i = new AtomicReference<>();

    /* renamed from: d.a.v.a$a */
    /* loaded from: classes2.dex */
    public static final class C7045a<T> implements AbstractC6901b, C7021a.AbstractC7022a<Object> {

        /* renamed from: a */
        final AbstractC6887j<? super T> f26200a;

        /* renamed from: b */
        final C7044a<T> f26201b;

        /* renamed from: c */
        boolean f26202c;

        /* renamed from: d */
        boolean f26203d;

        /* renamed from: e */
        C7021a<Object> f26204e;

        /* renamed from: f */
        boolean f26205f;

        /* renamed from: g */
        volatile boolean f26206g;

        /* renamed from: h */
        long f26207h;

        C7045a(AbstractC6887j<? super T> abstractC6887j, C7044a<T> c7044a) {
            this.f26200a = abstractC6887j;
            this.f26201b = c7044a;
        }

        @Override // p393d.p394a.p401r.p412h.C7021a.AbstractC7022a, p393d.p394a.p400q.AbstractC6920g
        /* renamed from: a */
        public boolean mo10719a(Object obj) {
            return this.f26206g || EnumC7027e.accept(obj, this.f26200a);
        }

        /* renamed from: b */
        void mo24766b() {
            if (this.f26206g) {
                return;
            }
            synchronized (this) {
                if (this.f26206g) {
                    return;
                }
                if (this.f26202c) {
                    return;
                }
                C7044a<T> c7044a = this.f26201b;
                Lock lock = c7044a.f26196g;
                lock.lock();
                this.f26207h = c7044a.f26199j;
                Object obj = c7044a.f26193d.get();
                lock.unlock();
                this.f26203d = obj != null;
                this.f26202c = true;
                if (obj == null || mo10719a(obj)) {
                    return;
                }
                mo24767c();
            }
        }

        /* renamed from: c */
        void mo24767c() {
            C7021a<Object> c7021a;
            while (!this.f26206g) {
                synchronized (this) {
                    c7021a = this.f26204e;
                    if (c7021a == null) {
                        this.f26203d = false;
                        return;
                    }
                    this.f26204e = null;
                }
                c7021a.mo24738b(this);
            }
        }

        /* renamed from: d */
        void mo24768d(Object obj, long j) {
            if (this.f26206g) {
                return;
            }
            if (!this.f26205f) {
                synchronized (this) {
                    if (this.f26206g) {
                        return;
                    }
                    if (this.f26207h == j) {
                        return;
                    }
                    if (this.f26203d) {
                        C7021a<Object> c7021a = this.f26204e;
                        if (c7021a == null) {
                            c7021a = new C7021a<>(4);
                            this.f26204e = c7021a;
                        }
                        c7021a.mo24737a(obj);
                        return;
                    }
                    this.f26202c = true;
                    this.f26205f = true;
                }
            }
            mo10719a(obj);
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            if (!this.f26206g) {
                this.f26206g = true;
                this.f26201b.mo24763H(this);
            }
        }
    }

    C7044a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f26195f = reentrantReadWriteLock;
        this.f26196g = reentrantReadWriteLock.readLock();
        this.f26197h = reentrantReadWriteLock.writeLock();
    }

    /* renamed from: G */
    public static <T> C7044a<T> m30189G() {
        return new C7044a<>();
    }

    /* renamed from: F */
    boolean mo24762F(C7045a<T> c7045a) {
        C7045a<T>[] c7045aArr;
        C7045a<T>[] c7045aArr2;
        do {
            c7045aArr = this.f26194e.get();
            if (c7045aArr == f26192c) {
                return false;
            }
            int length = c7045aArr.length;
            c7045aArr2 = new C7045a[length + 1];
            System.arraycopy(c7045aArr, 0, c7045aArr2, 0, length);
            c7045aArr2[length] = c7045a;
        } while (!this.f26194e.compareAndSet(c7045aArr, c7045aArr2));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H */
    void mo24763H(C7045a<T> c7045a) {
        C7045a<T>[] c7045aArr;
        C7045a[] c7045aArr2;
        do {
            c7045aArr = this.f26194e.get();
            int length = c7045aArr.length;
            if (length == 0) {
                return;
            }
            int i = -1;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (c7045aArr[i2] == c7045a) {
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
                c7045aArr2 = f26191b;
            } else {
                C7045a[] c7045aArr3 = new C7045a[length - 1];
                System.arraycopy(c7045aArr, 0, c7045aArr3, 0, i);
                System.arraycopy(c7045aArr, i + 1, c7045aArr3, i, (length - i) - 1);
                c7045aArr2 = c7045aArr3;
            }
        } while (!this.f26194e.compareAndSet(c7045aArr, c7045aArr2));
    }

    /* renamed from: I */
    void mo24764I(Object obj) {
        this.f26197h.lock();
        this.f26199j++;
        this.f26193d.lazySet(obj);
        this.f26197h.unlock();
    }

    /* renamed from: J */
    C7045a<T>[] mo24765J(Object obj) {
        AtomicReference<C7045a<T>[]> atomicReference = this.f26194e;
        C7045a<T>[] c7045aArr = f26192c;
        C7045a<T>[] andSet = atomicReference.getAndSet(c7045aArr);
        if (andSet != c7045aArr) {
            mo24764I(obj);
        }
        return andSet;
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: a */
    public void mo10572a(Throwable th) {
        C6941b.m29982d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f26198i.compareAndSet(null, th)) {
            C7034a.m30179p(th);
            return;
        }
        Object error = EnumC7027e.error(th);
        for (C7045a<T> c7045a : mo24765J(error)) {
            c7045a.mo24768d(error, this.f26199j);
        }
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: b */
    public void mo10573b(AbstractC6901b abstractC6901b) {
        if (this.f26198i.get() != null) {
            abstractC6901b.dispose();
        }
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: c */
    public void mo10574c(T t) {
        C6941b.m29982d(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f26198i.get() != null) {
            return;
        }
        Object next = EnumC7027e.next(t);
        mo24764I(next);
        for (C7045a<T> c7045a : this.f26194e.get()) {
            c7045a.mo24768d(next, this.f26199j);
        }
    }

    @Override // p393d.p394a.AbstractC6887j
    public void onComplete() {
        if (!this.f26198i.compareAndSet(null, C7024c.f26158a)) {
            return;
        }
        Object complete = EnumC7027e.complete();
        for (C7045a<T> c7045a : mo24765J(complete)) {
            c7045a.mo24768d(complete, this.f26199j);
        }
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    protected void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        C7045a<T> c7045a = new C7045a<>(abstractC6887j, this);
        abstractC6887j.mo10573b(c7045a);
        if (mo24762F(c7045a)) {
            if (c7045a.f26206g) {
                mo24763H(c7045a);
                return;
            } else {
                c7045a.mo24766b();
                return;
            }
        }
        Throwable th = this.f26198i.get();
        if (th == C7024c.f26158a) {
            abstractC6887j.onComplete();
        } else {
            abstractC6887j.mo10572a(th);
        }
    }
}
