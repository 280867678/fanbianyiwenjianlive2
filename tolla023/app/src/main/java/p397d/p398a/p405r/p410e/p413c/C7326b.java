package p397d.p398a.p405r.p410e.p413c;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p404q.AbstractC7287e;
import p397d.p398a.p405r.p406a.EnumC7291b;
import p397d.p398a.p405r.p406a.EnumC7292c;
import p397d.p398a.p405r.p407b.C7310b;
import p397d.p398a.p405r.p414f.C7364a;
import p397d.p398a.p405r.p416h.C7392b;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.e.c.b */
/* loaded from: classes2.dex */
public final class C7326b<T, R> extends AbstractC7252g<R> {

    /* renamed from: a */
    final AbstractC7254h<? extends T>[] f29574a;

    /* renamed from: b */
    final Iterable<? extends AbstractC7254h<? extends T>> f29575b;

    /* renamed from: c */
    final AbstractC7287e<? super Object[], ? extends R> f29576c;

    /* renamed from: d */
    final int f29577d;

    /* renamed from: e */
    final boolean f29578e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.b$a */
    /* loaded from: classes2.dex */
    public static final class C7327a<T, R> extends AtomicReference<AbstractC7270b> implements AbstractC7256j<T> {

        /* renamed from: a */
        final C7328b<T, R> f29579a;

        /* renamed from: b */
        final int f29580b;

        C7327a(C7328b<T, R> c7328b, int i) {
            this.f29579a = c7328b;
            this.f29580b = i;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            this.f29579a.m2517e(this.f29580b, th);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            EnumC7291b.setOnce(this, abstractC7270b);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            this.f29579a.m2516f(this.f29580b, t);
        }

        /* renamed from: d */
        public void m2522d() {
            EnumC7291b.dispose(this);
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            this.f29579a.m2518d(this.f29580b);
        }
    }

    /* renamed from: d.a.r.e.c.b$b */
    /* loaded from: classes2.dex */
    static final class C7328b<T, R> extends AtomicInteger implements AbstractC7270b {

        /* renamed from: a */
        final AbstractC7256j<? super R> f29581a;

        /* renamed from: b */
        final AbstractC7287e<? super Object[], ? extends R> f29582b;

        /* renamed from: c */
        final C7327a<T, R>[] f29583c;

        /* renamed from: d */
        Object[] f29584d;

        /* renamed from: e */
        final C7364a<Object[]> f29585e;

        /* renamed from: f */
        final boolean f29586f;

        /* renamed from: g */
        volatile boolean f29587g;

        /* renamed from: h */
        volatile boolean f29588h;

        /* renamed from: i */
        final C7392b f29589i = new C7392b();

        /* renamed from: j */
        int f29590j;

        /* renamed from: k */
        int f29591k;

        C7328b(AbstractC7256j<? super R> abstractC7256j, AbstractC7287e<? super Object[], ? extends R> abstractC7287e, int i, int i2, boolean z) {
            this.f29581a = abstractC7256j;
            this.f29582b = abstractC7287e;
            this.f29586f = z;
            this.f29584d = new Object[i];
            C7327a<T, R>[] c7327aArr = new C7327a[i];
            for (int i3 = 0; i3 < i; i3++) {
                c7327aArr[i3] = new C7327a<>(this, i3);
            }
            this.f29583c = c7327aArr;
            this.f29585e = new C7364a<>(i2);
        }

        /* renamed from: a */
        void m2521a() {
            for (C7327a<T, R> c7327a : this.f29583c) {
                c7327a.m2522d();
            }
        }

        /* renamed from: b */
        void m2520b(C7364a<?> c7364a) {
            synchronized (this) {
                this.f29584d = null;
            }
            c7364a.clear();
        }

        /* renamed from: c */
        void m2519c() {
            if (getAndIncrement() != 0) {
                return;
            }
            C7364a<Object[]> c7364a = this.f29585e;
            AbstractC7256j<? super R> abstractC7256j = this.f29581a;
            boolean z = this.f29586f;
            int i = 1;
            while (!this.f29587g) {
                if (z || this.f29589i.get() == null) {
                    boolean z2 = this.f29588h;
                    Object[] poll = c7364a.poll();
                    boolean z3 = poll == null;
                    if (z2 && z3) {
                        m2520b(c7364a);
                        Throwable m2435b = this.f29589i.m2435b();
                        if (m2435b == null) {
                            abstractC7256j.onComplete();
                            return;
                        } else {
                            abstractC7256j.mo248a(m2435b);
                            return;
                        }
                    } else if (z3) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        try {
                            abstractC7256j.mo246c((Object) C7310b.m2528d(this.f29582b.apply(poll), "The combiner returned a null value"));
                        } catch (Throwable th) {
                            C7279b.m2543b(th);
                            this.f29589i.m2436a(th);
                        }
                    }
                }
                m2521a();
                m2520b(c7364a);
                abstractC7256j.mo248a(this.f29589i.m2435b());
                return;
            }
            m2520b(c7364a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
            if (r2 == r0.length) goto L19;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void m2518d(int i) {
            synchronized (this) {
                Object[] objArr = this.f29584d;
                if (objArr == null) {
                    return;
                }
                boolean z = objArr[i] == null;
                if (!z) {
                    int i2 = this.f29591k + 1;
                    this.f29591k = i2;
                }
                this.f29588h = true;
                if (z) {
                    m2521a();
                }
                m2519c();
            }
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            if (!this.f29587g) {
                this.f29587g = true;
                m2521a();
                if (getAndIncrement() != 0) {
                    return;
                }
                m2520b(this.f29585e);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
            if (r1 == r4.length) goto L20;
         */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void m2517e(int i, Throwable th) {
            if (!this.f29589i.m2436a(th)) {
                C7403a.m2403p(th);
                return;
            }
            boolean z = true;
            if (this.f29586f) {
                synchronized (this) {
                    Object[] objArr = this.f29584d;
                    if (objArr == null) {
                        return;
                    }
                    boolean z2 = objArr[i] == null;
                    if (!z2) {
                        int i2 = this.f29591k + 1;
                        this.f29591k = i2;
                    }
                    this.f29588h = true;
                    z = z2;
                }
            }
            if (z) {
                m2521a();
            }
            m2519c();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: f */
        void m2516f(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.f29584d;
                if (objArr == null) {
                    return;
                }
                Object obj = objArr[i];
                int i2 = this.f29590j;
                if (obj == null) {
                    i2++;
                    this.f29590j = i2;
                }
                objArr[i] = t;
                if (i2 == objArr.length) {
                    this.f29585e.offer(objArr.clone());
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    return;
                }
                m2519c();
            }
        }

        /* renamed from: g */
        public void m2515g(AbstractC7254h<? extends T>[] abstractC7254hArr) {
            C7327a<T, R>[] c7327aArr = this.f29583c;
            int length = c7327aArr.length;
            this.f29581a.mo247b(this);
            for (int i = 0; i < length && !this.f29588h && !this.f29587g; i++) {
                abstractC7254hArr[i].mo2505d(c7327aArr[i]);
            }
        }
    }

    public C7326b(AbstractC7254h<? extends T>[] abstractC7254hArr, Iterable<? extends AbstractC7254h<? extends T>> iterable, AbstractC7287e<? super Object[], ? extends R> abstractC7287e, int i, boolean z) {
        this.f29574a = abstractC7254hArr;
        this.f29575b = iterable;
        this.f29576c = abstractC7287e;
        this.f29577d = i;
        this.f29578e = z;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    public void mo249z(AbstractC7256j<? super R> abstractC7256j) {
        int length;
        AbstractC7254h<? extends T>[] abstractC7254hArr = this.f29574a;
        if (abstractC7254hArr == null) {
            abstractC7254hArr = new AbstractC7252g[8];
            length = 0;
            for (AbstractC7254h<? extends T> abstractC7254h : this.f29575b) {
                if (length == abstractC7254hArr.length) {
                    AbstractC7254h<? extends T>[] abstractC7254hArr2 = new AbstractC7254h[(length >> 2) + length];
                    System.arraycopy(abstractC7254hArr, 0, abstractC7254hArr2, 0, length);
                    abstractC7254hArr = abstractC7254hArr2;
                }
                abstractC7254hArr[length] = abstractC7254h;
                length++;
            }
        } else {
            length = abstractC7254hArr.length;
        }
        int i = length;
        if (i == 0) {
            EnumC7292c.complete(abstractC7256j);
        } else {
            new C7328b(abstractC7256j, this.f29576c, i, this.f29577d, this.f29578e).m2515g(abstractC7254hArr);
        }
    }
}
