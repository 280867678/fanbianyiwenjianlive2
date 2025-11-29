package p397d.p398a.p405r.p410e.p413c;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p404q.AbstractC7286d;
import p397d.p398a.p405r.p406a.EnumC7291b;
import p397d.p398a.p405r.p416h.C7393c;
import p397d.p398a.p417s.AbstractC7402a;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.e.c.k */
/* loaded from: classes2.dex */
public final class C7341k<T> extends AbstractC7402a<T> implements AbstractC7348m<T> {

    /* renamed from: a */
    final AbstractC7254h<T> f29619a;

    /* renamed from: b */
    final AtomicReference<C7343b<T>> f29620b;

    /* renamed from: c */
    final AbstractC7254h<T> f29621c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.k$a */
    /* loaded from: classes2.dex */
    public static final class C7342a<T> extends AtomicReference<Object> implements AbstractC7270b {

        /* renamed from: a */
        final AbstractC7256j<? super T> f29622a;

        C7342a(AbstractC7256j<? super T> abstractC7256j) {
            this.f29622a = abstractC7256j;
        }

        /* renamed from: a */
        void m2509a(C7343b<T> c7343b) {
            if (!compareAndSet(null, c7343b)) {
                c7343b.m2506f(this);
            }
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            ((C7343b) andSet).m2506f(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.k$b */
    /* loaded from: classes2.dex */
    public static final class C7343b<T> implements AbstractC7256j<T>, AbstractC7270b {

        /* renamed from: a */
        static final C7342a[] f29623a = new C7342a[0];

        /* renamed from: b */
        static final C7342a[] f29624b = new C7342a[0];

        /* renamed from: c */
        final AtomicReference<C7343b<T>> f29625c;

        /* renamed from: f */
        final AtomicReference<AbstractC7270b> f29628f = new AtomicReference<>();

        /* renamed from: d */
        final AtomicReference<C7342a<T>[]> f29626d = new AtomicReference<>(f29623a);

        /* renamed from: e */
        final AtomicBoolean f29627e = new AtomicBoolean();

        C7343b(AtomicReference<C7343b<T>> atomicReference) {
            this.f29625c = atomicReference;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            this.f29625c.compareAndSet(this, null);
            C7342a<T>[] andSet = this.f29626d.getAndSet(f29624b);
            if (andSet.length == 0) {
                C7403a.m2403p(th);
                return;
            }
            for (C7342a<T> c7342a : andSet) {
                c7342a.f29622a.mo248a(th);
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            EnumC7291b.setOnce(this.f29628f, abstractC7270b);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            for (C7342a<T> c7342a : this.f29626d.get()) {
                c7342a.f29622a.mo246c(t);
            }
        }

        /* renamed from: d */
        boolean m2508d(C7342a<T> c7342a) {
            C7342a<T>[] c7342aArr;
            C7342a<T>[] c7342aArr2;
            do {
                c7342aArr = this.f29626d.get();
                if (c7342aArr == f29624b) {
                    return false;
                }
                int length = c7342aArr.length;
                c7342aArr2 = new C7342a[length + 1];
                System.arraycopy(c7342aArr, 0, c7342aArr2, 0, length);
                c7342aArr2[length] = c7342a;
            } while (!this.f29626d.compareAndSet(c7342aArr, c7342aArr2));
            return true;
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            AtomicReference<C7342a<T>[]> atomicReference = this.f29626d;
            C7342a<T>[] c7342aArr = f29624b;
            if (atomicReference.getAndSet(c7342aArr) != c7342aArr) {
                this.f29625c.compareAndSet(this, null);
                EnumC7291b.dispose(this.f29628f);
            }
        }

        /* renamed from: e */
        public boolean m2507e() {
            return this.f29626d.get() == f29624b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: f */
        void m2506f(C7342a<T> c7342a) {
            C7342a<T>[] c7342aArr;
            C7342a[] c7342aArr2;
            do {
                c7342aArr = this.f29626d.get();
                int length = c7342aArr.length;
                if (length == 0) {
                    return;
                }
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (c7342aArr[i2].equals(c7342a)) {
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
                    c7342aArr2 = f29623a;
                } else {
                    C7342a[] c7342aArr3 = new C7342a[length - 1];
                    System.arraycopy(c7342aArr, 0, c7342aArr3, 0, i);
                    System.arraycopy(c7342aArr, i + 1, c7342aArr3, i, (length - i) - 1);
                    c7342aArr2 = c7342aArr3;
                }
            } while (!this.f29626d.compareAndSet(c7342aArr, c7342aArr2));
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            this.f29625c.compareAndSet(this, null);
            for (C7342a<T> c7342a : this.f29626d.getAndSet(f29624b)) {
                c7342a.f29622a.onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.k$c */
    /* loaded from: classes2.dex */
    public static final class C7344c<T> implements AbstractC7254h<T> {

        /* renamed from: a */
        private final AtomicReference<C7343b<T>> f29629a;

        C7344c(AtomicReference<C7343b<T>> atomicReference) {
            this.f29629a = atomicReference;
        }

        @Override // p397d.p398a.AbstractC7254h
        /* renamed from: d */
        public void mo2505d(AbstractC7256j<? super T> abstractC7256j) {
            C7342a c7342a = new C7342a(abstractC7256j);
            abstractC7256j.mo247b(c7342a);
            while (true) {
                C7343b<T> c7343b = this.f29629a.get();
                if (c7343b == null || c7343b.m2507e()) {
                    C7343b<T> c7343b2 = new C7343b<>(this.f29629a);
                    if (!this.f29629a.compareAndSet(c7343b, c7343b2)) {
                        continue;
                    } else {
                        c7343b = c7343b2;
                    }
                }
                if (c7343b.m2508d(c7342a)) {
                    c7342a.m2509a(c7343b);
                    return;
                }
            }
        }
    }

    private C7341k(AbstractC7254h<T> abstractC7254h, AbstractC7254h<T> abstractC7254h2, AtomicReference<C7343b<T>> atomicReference) {
        this.f29621c = abstractC7254h;
        this.f29619a = abstractC7254h2;
        this.f29620b = atomicReference;
    }

    /* renamed from: I */
    public static <T> AbstractC7402a<T> m2510I(AbstractC7254h<T> abstractC7254h) {
        AtomicReference atomicReference = new AtomicReference();
        return C7403a.m2404o(new C7341k(new C7344c(atomicReference), abstractC7254h, atomicReference));
    }

    @Override // p397d.p398a.p417s.AbstractC7402a
    /* renamed from: F */
    public void mo2421F(AbstractC7286d<? super AbstractC7270b> abstractC7286d) {
        C7343b<T> c7343b;
        while (true) {
            c7343b = this.f29620b.get();
            if (c7343b != null && !c7343b.m2507e()) {
                break;
            }
            C7343b<T> c7343b2 = new C7343b<>(this.f29620b);
            if (this.f29620b.compareAndSet(c7343b, c7343b2)) {
                c7343b = c7343b2;
                break;
            }
        }
        boolean z = true;
        if (c7343b.f29627e.get() || !c7343b.f29627e.compareAndSet(false, true)) {
            z = false;
        }
        try {
            abstractC7286d.mo2493a(c7343b);
            if (!z) {
                return;
            }
            this.f29619a.mo2505d(c7343b);
        } catch (Throwable th) {
            C7279b.m2543b(th);
            throw C7393c.m2432c(th);
        }
    }

    @Override // p397d.p398a.p405r.p410e.p413c.AbstractC7348m
    /* renamed from: f */
    public AbstractC7254h<T> mo2499f() {
        return this.f29619a;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    protected void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        this.f29621c.mo2505d(abstractC7256j);
    }
}
