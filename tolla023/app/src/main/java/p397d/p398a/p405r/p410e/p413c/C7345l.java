package p397d.p398a.p405r.p410e.p413c;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p404q.AbstractC7286d;
import p397d.p398a.p405r.p406a.AbstractC7294e;
import p397d.p398a.p405r.p406a.EnumC7291b;
import p397d.p398a.p405r.p416h.C7393c;
import p397d.p398a.p417s.AbstractC7402a;

/* renamed from: d.a.r.e.c.l */
/* loaded from: classes2.dex */
public final class C7345l<T> extends AbstractC7402a<T> implements AbstractC7294e {

    /* renamed from: a */
    final AbstractC7254h<T> f29630a;

    /* renamed from: b */
    final AtomicReference<C7347b<T>> f29631b = new AtomicReference<>();

    /* renamed from: d.a.r.e.c.l$a */
    /* loaded from: classes2.dex */
    public static final class C7346a<T> extends AtomicReference<C7347b<T>> implements AbstractC7270b {

        /* renamed from: a */
        final AbstractC7256j<? super T> f29632a;

        C7346a(AbstractC7256j<? super T> abstractC7256j, C7347b<T> c7347b) {
            this.f29632a = abstractC7256j;
            lazySet(c7347b);
        }

        /* renamed from: a */
        public boolean m2503a() {
            return get() == null;
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            C7347b<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m2500f(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.l$b */
    /* loaded from: classes2.dex */
    public static final class C7347b<T> extends AtomicReference<C7346a<T>[]> implements AbstractC7256j<T>, AbstractC7270b {

        /* renamed from: a */
        static final C7346a[] f29633a = new C7346a[0];

        /* renamed from: b */
        static final C7346a[] f29634b = new C7346a[0];

        /* renamed from: d */
        final AtomicReference<C7347b<T>> f29636d;

        /* renamed from: f */
        Throwable f29638f;

        /* renamed from: c */
        final AtomicBoolean f29635c = new AtomicBoolean();

        /* renamed from: e */
        final AtomicReference<AbstractC7270b> f29637e = new AtomicReference<>();

        C7347b(AtomicReference<C7347b<T>> atomicReference) {
            this.f29636d = atomicReference;
            lazySet(f29633a);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            this.f29638f = th;
            this.f29637e.lazySet(EnumC7291b.DISPOSED);
            for (C7346a<T> c7346a : getAndSet(f29634b)) {
                c7346a.f29632a.mo248a(th);
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            EnumC7291b.setOnce(this.f29637e, abstractC7270b);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            for (C7346a<T> c7346a : get()) {
                c7346a.f29632a.mo246c(t);
            }
        }

        /* renamed from: d */
        public boolean m2502d(C7346a<T> c7346a) {
            C7346a<T>[] c7346aArr;
            C7346a[] c7346aArr2;
            do {
                c7346aArr = get();
                if (c7346aArr == f29634b) {
                    return false;
                }
                int length = c7346aArr.length;
                c7346aArr2 = new C7346a[length + 1];
                System.arraycopy(c7346aArr, 0, c7346aArr2, 0, length);
                c7346aArr2[length] = c7346a;
            } while (!compareAndSet(c7346aArr, c7346aArr2));
            return true;
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            getAndSet(f29634b);
            this.f29636d.compareAndSet(this, null);
            EnumC7291b.dispose(this.f29637e);
        }

        /* renamed from: e */
        public boolean m2501e() {
            return get() == f29634b;
        }

        /* renamed from: f */
        public void m2500f(C7346a<T> c7346a) {
            C7346a<T>[] c7346aArr;
            C7346a[] c7346aArr2;
            do {
                c7346aArr = get();
                int length = c7346aArr.length;
                if (length == 0) {
                    return;
                }
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (c7346aArr[i2] == c7346a) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i < 0) {
                    return;
                }
                c7346aArr2 = f29633a;
                if (length != 1) {
                    c7346aArr2 = new C7346a[length - 1];
                    System.arraycopy(c7346aArr, 0, c7346aArr2, 0, i);
                    System.arraycopy(c7346aArr, i + 1, c7346aArr2, i, (length - i) - 1);
                }
            } while (!compareAndSet(c7346aArr, c7346aArr2));
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            this.f29637e.lazySet(EnumC7291b.DISPOSED);
            for (C7346a<T> c7346a : getAndSet(f29634b)) {
                c7346a.f29632a.onComplete();
            }
        }
    }

    public C7345l(AbstractC7254h<T> abstractC7254h) {
        this.f29630a = abstractC7254h;
    }

    @Override // p397d.p398a.p417s.AbstractC7402a
    /* renamed from: F */
    public void mo2421F(AbstractC7286d<? super AbstractC7270b> abstractC7286d) {
        C7347b<T> c7347b;
        while (true) {
            c7347b = this.f29631b.get();
            if (c7347b != null && !c7347b.m2501e()) {
                break;
            }
            C7347b<T> c7347b2 = new C7347b<>(this.f29631b);
            if (this.f29631b.compareAndSet(c7347b, c7347b2)) {
                c7347b = c7347b2;
                break;
            }
        }
        boolean z = true;
        if (c7347b.f29635c.get() || !c7347b.f29635c.compareAndSet(false, true)) {
            z = false;
        }
        try {
            abstractC7286d.mo2493a(c7347b);
            if (!z) {
                return;
            }
            this.f29630a.mo2505d(c7347b);
        } catch (Throwable th) {
            C7279b.m2543b(th);
            throw C7393c.m2432c(th);
        }
    }

    @Override // p397d.p398a.p405r.p406a.AbstractC7294e
    /* renamed from: e */
    public void mo2504e(AbstractC7270b abstractC7270b) {
        this.f29631b.compareAndSet((C7347b) abstractC7270b, null);
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    protected void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        C7347b<T> c7347b;
        while (true) {
            c7347b = this.f29631b.get();
            if (c7347b != null) {
                break;
            }
            C7347b<T> c7347b2 = new C7347b<>(this.f29631b);
            if (this.f29631b.compareAndSet(c7347b, c7347b2)) {
                c7347b = c7347b2;
                break;
            }
        }
        C7346a<T> c7346a = new C7346a<>(abstractC7256j, c7347b);
        abstractC7256j.mo247b(c7346a);
        if (c7347b.m2502d(c7346a)) {
            if (!c7346a.m2503a()) {
                return;
            }
            c7347b.m2500f(c7346a);
            return;
        }
        Throwable th = c7347b.f29638f;
        if (th != null) {
            abstractC7256j.mo248a(th);
        } else {
            abstractC7256j.onComplete();
        }
    }
}
