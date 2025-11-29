package p392d.p393a.p400r.p405e.p408c;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p399q.AbstractC6944d;
import p392d.p393a.p400r.p401a.AbstractC6952e;
import p392d.p393a.p400r.p401a.EnumC6949b;
import p392d.p393a.p400r.p411h.C7051c;
import p392d.p393a.p412s.AbstractC7060a;

/* renamed from: d.a.r.e.c.l */
/* loaded from: classes2.dex */
public final class C7003l<T> extends AbstractC7060a<T> implements AbstractC6952e {

    /* renamed from: a */
    final AbstractC6912h<T> f28872a;

    /* renamed from: b */
    final AtomicReference<C7005b<T>> f28873b = new AtomicReference<>();

    /* renamed from: d.a.r.e.c.l$a */
    /* loaded from: classes2.dex */
    public static final class C7004a<T> extends AtomicReference<C7005b<T>> implements AbstractC6928b {

        /* renamed from: a */
        final AbstractC6914j<? super T> f28874a;

        C7004a(AbstractC6914j<? super T> abstractC6914j, C7005b<T> c7005b) {
            this.f28874a = abstractC6914j;
            lazySet(c7005b);
        }

        /* renamed from: a */
        public boolean m2374a() {
            return get() == null;
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            C7005b<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m2371f(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.l$b */
    /* loaded from: classes2.dex */
    public static final class C7005b<T> extends AtomicReference<C7004a<T>[]> implements AbstractC6914j<T>, AbstractC6928b {

        /* renamed from: a */
        static final C7004a[] f28875a = new C7004a[0];

        /* renamed from: b */
        static final C7004a[] f28876b = new C7004a[0];

        /* renamed from: d */
        final AtomicReference<C7005b<T>> f28878d;

        /* renamed from: f */
        Throwable f28880f;

        /* renamed from: c */
        final AtomicBoolean f28877c = new AtomicBoolean();

        /* renamed from: e */
        final AtomicReference<AbstractC6928b> f28879e = new AtomicReference<>();

        C7005b(AtomicReference<C7005b<T>> atomicReference) {
            this.f28878d = atomicReference;
            lazySet(f28875a);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            this.f28880f = th;
            this.f28879e.lazySet(EnumC6949b.DISPOSED);
            for (C7004a<T> c7004a : getAndSet(f28876b)) {
                c7004a.f28874a.mo216a(th);
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            EnumC6949b.setOnce(this.f28879e, abstractC6928b);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            for (C7004a<T> c7004a : get()) {
                c7004a.f28874a.mo214c(t);
            }
        }

        /* renamed from: d */
        public boolean m2373d(C7004a<T> c7004a) {
            C7004a<T>[] c7004aArr;
            C7004a[] c7004aArr2;
            do {
                c7004aArr = get();
                if (c7004aArr == f28876b) {
                    return false;
                }
                int length = c7004aArr.length;
                c7004aArr2 = new C7004a[length + 1];
                System.arraycopy(c7004aArr, 0, c7004aArr2, 0, length);
                c7004aArr2[length] = c7004a;
            } while (!compareAndSet(c7004aArr, c7004aArr2));
            return true;
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            getAndSet(f28876b);
            this.f28878d.compareAndSet(this, null);
            EnumC6949b.dispose(this.f28879e);
        }

        /* renamed from: e */
        public boolean m2372e() {
            return get() == f28876b;
        }

        /* renamed from: f */
        public void m2371f(C7004a<T> c7004a) {
            C7004a<T>[] c7004aArr;
            C7004a[] c7004aArr2;
            do {
                c7004aArr = get();
                int length = c7004aArr.length;
                if (length == 0) {
                    return;
                }
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (c7004aArr[i2] == c7004a) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i < 0) {
                    return;
                }
                c7004aArr2 = f28875a;
                if (length != 1) {
                    c7004aArr2 = new C7004a[length - 1];
                    System.arraycopy(c7004aArr, 0, c7004aArr2, 0, i);
                    System.arraycopy(c7004aArr, i + 1, c7004aArr2, i, (length - i) - 1);
                }
            } while (!compareAndSet(c7004aArr, c7004aArr2));
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            this.f28879e.lazySet(EnumC6949b.DISPOSED);
            for (C7004a<T> c7004a : getAndSet(f28876b)) {
                c7004a.f28874a.onComplete();
            }
        }
    }

    public C7003l(AbstractC6912h<T> abstractC6912h) {
        this.f28872a = abstractC6912h;
    }

    @Override // p392d.p393a.p412s.AbstractC7060a
    /* renamed from: F */
    public void mo2292F(AbstractC6944d<? super AbstractC6928b> abstractC6944d) {
        C7005b<T> c7005b;
        while (true) {
            c7005b = this.f28873b.get();
            if (c7005b != null && !c7005b.m2372e()) {
                break;
            }
            C7005b<T> c7005b2 = new C7005b<>(this.f28873b);
            if (this.f28873b.compareAndSet(c7005b, c7005b2)) {
                c7005b = c7005b2;
                break;
            }
        }
        boolean z = true;
        if (c7005b.f28877c.get() || !c7005b.f28877c.compareAndSet(false, true)) {
            z = false;
        }
        try {
            abstractC6944d.mo2364a(c7005b);
            if (!z) {
                return;
            }
            this.f28872a.mo2376d(c7005b);
        } catch (Throwable th) {
            C6937b.m2414b(th);
            throw C7051c.m2303c(th);
        }
    }

    @Override // p392d.p393a.p400r.p401a.AbstractC6952e
    /* renamed from: e */
    public void mo2375e(AbstractC6928b abstractC6928b) {
        this.f28873b.compareAndSet((C7005b) abstractC6928b, null);
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    protected void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        C7005b<T> c7005b;
        while (true) {
            c7005b = this.f28873b.get();
            if (c7005b != null) {
                break;
            }
            C7005b<T> c7005b2 = new C7005b<>(this.f28873b);
            if (this.f28873b.compareAndSet(c7005b, c7005b2)) {
                c7005b = c7005b2;
                break;
            }
        }
        C7004a<T> c7004a = new C7004a<>(abstractC6914j, c7005b);
        abstractC6914j.mo215b(c7004a);
        if (c7005b.m2373d(c7004a)) {
            if (!c7004a.m2374a()) {
                return;
            }
            c7005b.m2371f(c7004a);
            return;
        }
        Throwable th = c7005b.f28880f;
        if (th != null) {
            abstractC6914j.mo216a(th);
        } else {
            abstractC6914j.onComplete();
        }
    }
}
