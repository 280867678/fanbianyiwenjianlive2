package p392d.p393a.p400r.p405e.p408c;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p399q.AbstractC6944d;
import p392d.p393a.p400r.p401a.EnumC6949b;
import p392d.p393a.p400r.p411h.C7051c;
import p392d.p393a.p412s.AbstractC7060a;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.e.c.k */
/* loaded from: classes2.dex */
public final class C6999k<T> extends AbstractC7060a<T> implements AbstractC7006m<T> {

    /* renamed from: a */
    final AbstractC6912h<T> f28861a;

    /* renamed from: b */
    final AtomicReference<C7001b<T>> f28862b;

    /* renamed from: c */
    final AbstractC6912h<T> f28863c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.k$a */
    /* loaded from: classes2.dex */
    public static final class C7000a<T> extends AtomicReference<Object> implements AbstractC6928b {

        /* renamed from: a */
        final AbstractC6914j<? super T> f28864a;

        C7000a(AbstractC6914j<? super T> abstractC6914j) {
            this.f28864a = abstractC6914j;
        }

        /* renamed from: a */
        void m2380a(C7001b<T> c7001b) {
            if (!compareAndSet(null, c7001b)) {
                c7001b.m2377f(this);
            }
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            ((C7001b) andSet).m2377f(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.k$b */
    /* loaded from: classes2.dex */
    public static final class C7001b<T> implements AbstractC6914j<T>, AbstractC6928b {

        /* renamed from: a */
        static final C7000a[] f28865a = new C7000a[0];

        /* renamed from: b */
        static final C7000a[] f28866b = new C7000a[0];

        /* renamed from: c */
        final AtomicReference<C7001b<T>> f28867c;

        /* renamed from: f */
        final AtomicReference<AbstractC6928b> f28870f = new AtomicReference<>();

        /* renamed from: d */
        final AtomicReference<C7000a<T>[]> f28868d = new AtomicReference<>(f28865a);

        /* renamed from: e */
        final AtomicBoolean f28869e = new AtomicBoolean();

        C7001b(AtomicReference<C7001b<T>> atomicReference) {
            this.f28867c = atomicReference;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            this.f28867c.compareAndSet(this, null);
            C7000a<T>[] andSet = this.f28868d.getAndSet(f28866b);
            if (andSet.length == 0) {
                C7061a.m2274p(th);
                return;
            }
            for (C7000a<T> c7000a : andSet) {
                c7000a.f28864a.mo216a(th);
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            EnumC6949b.setOnce(this.f28870f, abstractC6928b);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            for (C7000a<T> c7000a : this.f28868d.get()) {
                c7000a.f28864a.mo214c(t);
            }
        }

        /* renamed from: d */
        boolean m2379d(C7000a<T> c7000a) {
            C7000a<T>[] c7000aArr;
            C7000a<T>[] c7000aArr2;
            do {
                c7000aArr = this.f28868d.get();
                if (c7000aArr == f28866b) {
                    return false;
                }
                int length = c7000aArr.length;
                c7000aArr2 = new C7000a[length + 1];
                System.arraycopy(c7000aArr, 0, c7000aArr2, 0, length);
                c7000aArr2[length] = c7000a;
            } while (!this.f28868d.compareAndSet(c7000aArr, c7000aArr2));
            return true;
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            AtomicReference<C7000a<T>[]> atomicReference = this.f28868d;
            C7000a<T>[] c7000aArr = f28866b;
            if (atomicReference.getAndSet(c7000aArr) != c7000aArr) {
                this.f28867c.compareAndSet(this, null);
                EnumC6949b.dispose(this.f28870f);
            }
        }

        /* renamed from: e */
        public boolean m2378e() {
            return this.f28868d.get() == f28866b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: f */
        void m2377f(C7000a<T> c7000a) {
            C7000a<T>[] c7000aArr;
            C7000a[] c7000aArr2;
            do {
                c7000aArr = this.f28868d.get();
                int length = c7000aArr.length;
                if (length == 0) {
                    return;
                }
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (c7000aArr[i2].equals(c7000a)) {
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
                    c7000aArr2 = f28865a;
                } else {
                    C7000a[] c7000aArr3 = new C7000a[length - 1];
                    System.arraycopy(c7000aArr, 0, c7000aArr3, 0, i);
                    System.arraycopy(c7000aArr, i + 1, c7000aArr3, i, (length - i) - 1);
                    c7000aArr2 = c7000aArr3;
                }
            } while (!this.f28868d.compareAndSet(c7000aArr, c7000aArr2));
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            this.f28867c.compareAndSet(this, null);
            for (C7000a<T> c7000a : this.f28868d.getAndSet(f28866b)) {
                c7000a.f28864a.onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.k$c */
    /* loaded from: classes2.dex */
    public static final class C7002c<T> implements AbstractC6912h<T> {

        /* renamed from: a */
        private final AtomicReference<C7001b<T>> f28871a;

        C7002c(AtomicReference<C7001b<T>> atomicReference) {
            this.f28871a = atomicReference;
        }

        @Override // p392d.p393a.AbstractC6912h
        /* renamed from: d */
        public void mo2376d(AbstractC6914j<? super T> abstractC6914j) {
            C7000a c7000a = new C7000a(abstractC6914j);
            abstractC6914j.mo215b(c7000a);
            while (true) {
                C7001b<T> c7001b = this.f28871a.get();
                if (c7001b == null || c7001b.m2378e()) {
                    C7001b<T> c7001b2 = new C7001b<>(this.f28871a);
                    if (!this.f28871a.compareAndSet(c7001b, c7001b2)) {
                        continue;
                    } else {
                        c7001b = c7001b2;
                    }
                }
                if (c7001b.m2379d(c7000a)) {
                    c7000a.m2380a(c7001b);
                    return;
                }
            }
        }
    }

    private C6999k(AbstractC6912h<T> abstractC6912h, AbstractC6912h<T> abstractC6912h2, AtomicReference<C7001b<T>> atomicReference) {
        this.f28863c = abstractC6912h;
        this.f28861a = abstractC6912h2;
        this.f28862b = atomicReference;
    }

    /* renamed from: I */
    public static <T> AbstractC7060a<T> m2381I(AbstractC6912h<T> abstractC6912h) {
        AtomicReference atomicReference = new AtomicReference();
        return C7061a.m2275o(new C6999k(new C7002c(atomicReference), abstractC6912h, atomicReference));
    }

    @Override // p392d.p393a.p412s.AbstractC7060a
    /* renamed from: F */
    public void mo2292F(AbstractC6944d<? super AbstractC6928b> abstractC6944d) {
        C7001b<T> c7001b;
        while (true) {
            c7001b = this.f28862b.get();
            if (c7001b != null && !c7001b.m2378e()) {
                break;
            }
            C7001b<T> c7001b2 = new C7001b<>(this.f28862b);
            if (this.f28862b.compareAndSet(c7001b, c7001b2)) {
                c7001b = c7001b2;
                break;
            }
        }
        boolean z = true;
        if (c7001b.f28869e.get() || !c7001b.f28869e.compareAndSet(false, true)) {
            z = false;
        }
        try {
            abstractC6944d.mo2364a(c7001b);
            if (!z) {
                return;
            }
            this.f28861a.mo2376d(c7001b);
        } catch (Throwable th) {
            C6937b.m2414b(th);
            throw C7051c.m2303c(th);
        }
    }

    @Override // p392d.p393a.p400r.p405e.p408c.AbstractC7006m
    /* renamed from: f */
    public AbstractC6912h<T> mo2370f() {
        return this.f28861a;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    protected void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        this.f28863c.mo2376d(abstractC6914j);
    }
}
