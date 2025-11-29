package p392d.p393a.p400r.p405e.p408c;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p399q.AbstractC6945e;
import p392d.p393a.p400r.p401a.EnumC6949b;
import p392d.p393a.p400r.p401a.EnumC6950c;
import p392d.p393a.p400r.p402b.C6968b;
import p392d.p393a.p400r.p409f.C7022a;
import p392d.p393a.p400r.p411h.C7050b;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.e.c.b */
/* loaded from: classes2.dex */
public final class C6984b<T, R> extends AbstractC6910g<R> {

    /* renamed from: a */
    final AbstractC6912h<? extends T>[] f28816a;

    /* renamed from: b */
    final Iterable<? extends AbstractC6912h<? extends T>> f28817b;

    /* renamed from: c */
    final AbstractC6945e<? super Object[], ? extends R> f28818c;

    /* renamed from: d */
    final int f28819d;

    /* renamed from: e */
    final boolean f28820e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.b$a */
    /* loaded from: classes2.dex */
    public static final class C6985a<T, R> extends AtomicReference<AbstractC6928b> implements AbstractC6914j<T> {

        /* renamed from: a */
        final C6986b<T, R> f28821a;

        /* renamed from: b */
        final int f28822b;

        C6985a(C6986b<T, R> c6986b, int i) {
            this.f28821a = c6986b;
            this.f28822b = i;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            this.f28821a.m2388e(this.f28822b, th);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            EnumC6949b.setOnce(this, abstractC6928b);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            this.f28821a.m2387f(this.f28822b, t);
        }

        /* renamed from: d */
        public void m2393d() {
            EnumC6949b.dispose(this);
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            this.f28821a.m2389d(this.f28822b);
        }
    }

    /* renamed from: d.a.r.e.c.b$b */
    /* loaded from: classes2.dex */
    static final class C6986b<T, R> extends AtomicInteger implements AbstractC6928b {

        /* renamed from: a */
        final AbstractC6914j<? super R> f28823a;

        /* renamed from: b */
        final AbstractC6945e<? super Object[], ? extends R> f28824b;

        /* renamed from: c */
        final C6985a<T, R>[] f28825c;

        /* renamed from: d */
        Object[] f28826d;

        /* renamed from: e */
        final C7022a<Object[]> f28827e;

        /* renamed from: f */
        final boolean f28828f;

        /* renamed from: g */
        volatile boolean f28829g;

        /* renamed from: h */
        volatile boolean f28830h;

        /* renamed from: i */
        final C7050b f28831i = new C7050b();

        /* renamed from: j */
        int f28832j;

        /* renamed from: k */
        int f28833k;

        C6986b(AbstractC6914j<? super R> abstractC6914j, AbstractC6945e<? super Object[], ? extends R> abstractC6945e, int i, int i2, boolean z) {
            this.f28823a = abstractC6914j;
            this.f28824b = abstractC6945e;
            this.f28828f = z;
            this.f28826d = new Object[i];
            C6985a<T, R>[] c6985aArr = new C6985a[i];
            for (int i3 = 0; i3 < i; i3++) {
                c6985aArr[i3] = new C6985a<>(this, i3);
            }
            this.f28825c = c6985aArr;
            this.f28827e = new C7022a<>(i2);
        }

        /* renamed from: a */
        void m2392a() {
            for (C6985a<T, R> c6985a : this.f28825c) {
                c6985a.m2393d();
            }
        }

        /* renamed from: b */
        void m2391b(C7022a<?> c7022a) {
            synchronized (this) {
                this.f28826d = null;
            }
            c7022a.clear();
        }

        /* renamed from: c */
        void m2390c() {
            if (getAndIncrement() != 0) {
                return;
            }
            C7022a<Object[]> c7022a = this.f28827e;
            AbstractC6914j<? super R> abstractC6914j = this.f28823a;
            boolean z = this.f28828f;
            int i = 1;
            while (!this.f28829g) {
                if (z || this.f28831i.get() == null) {
                    boolean z2 = this.f28830h;
                    Object[] poll = c7022a.poll();
                    boolean z3 = poll == null;
                    if (z2 && z3) {
                        m2391b(c7022a);
                        Throwable m2306b = this.f28831i.m2306b();
                        if (m2306b == null) {
                            abstractC6914j.onComplete();
                            return;
                        } else {
                            abstractC6914j.mo216a(m2306b);
                            return;
                        }
                    } else if (z3) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        try {
                            abstractC6914j.mo214c((Object) C6968b.m2399d(this.f28824b.apply(poll), "The combiner returned a null value"));
                        } catch (Throwable th) {
                            C6937b.m2414b(th);
                            this.f28831i.m2307a(th);
                        }
                    }
                }
                m2392a();
                m2391b(c7022a);
                abstractC6914j.mo216a(this.f28831i.m2306b());
                return;
            }
            m2391b(c7022a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
            if (r2 == r0.length) goto L19;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void m2389d(int i) {
            synchronized (this) {
                Object[] objArr = this.f28826d;
                if (objArr == null) {
                    return;
                }
                boolean z = objArr[i] == null;
                if (!z) {
                    int i2 = this.f28833k + 1;
                    this.f28833k = i2;
                }
                this.f28830h = true;
                if (z) {
                    m2392a();
                }
                m2390c();
            }
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            if (!this.f28829g) {
                this.f28829g = true;
                m2392a();
                if (getAndIncrement() != 0) {
                    return;
                }
                m2391b(this.f28827e);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
            if (r1 == r4.length) goto L20;
         */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void m2388e(int i, Throwable th) {
            if (!this.f28831i.m2307a(th)) {
                C7061a.m2274p(th);
                return;
            }
            boolean z = true;
            if (this.f28828f) {
                synchronized (this) {
                    Object[] objArr = this.f28826d;
                    if (objArr == null) {
                        return;
                    }
                    boolean z2 = objArr[i] == null;
                    if (!z2) {
                        int i2 = this.f28833k + 1;
                        this.f28833k = i2;
                    }
                    this.f28830h = true;
                    z = z2;
                }
            }
            if (z) {
                m2392a();
            }
            m2390c();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: f */
        void m2387f(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.f28826d;
                if (objArr == null) {
                    return;
                }
                Object obj = objArr[i];
                int i2 = this.f28832j;
                if (obj == null) {
                    i2++;
                    this.f28832j = i2;
                }
                objArr[i] = t;
                if (i2 == objArr.length) {
                    this.f28827e.offer(objArr.clone());
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    return;
                }
                m2390c();
            }
        }

        /* renamed from: g */
        public void m2386g(AbstractC6912h<? extends T>[] abstractC6912hArr) {
            C6985a<T, R>[] c6985aArr = this.f28825c;
            int length = c6985aArr.length;
            this.f28823a.mo215b(this);
            for (int i = 0; i < length && !this.f28830h && !this.f28829g; i++) {
                abstractC6912hArr[i].mo2376d(c6985aArr[i]);
            }
        }
    }

    public C6984b(AbstractC6912h<? extends T>[] abstractC6912hArr, Iterable<? extends AbstractC6912h<? extends T>> iterable, AbstractC6945e<? super Object[], ? extends R> abstractC6945e, int i, boolean z) {
        this.f28816a = abstractC6912hArr;
        this.f28817b = iterable;
        this.f28818c = abstractC6945e;
        this.f28819d = i;
        this.f28820e = z;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    public void mo217z(AbstractC6914j<? super R> abstractC6914j) {
        int length;
        AbstractC6912h<? extends T>[] abstractC6912hArr = this.f28816a;
        if (abstractC6912hArr == null) {
            abstractC6912hArr = new AbstractC6910g[8];
            length = 0;
            for (AbstractC6912h<? extends T> abstractC6912h : this.f28817b) {
                if (length == abstractC6912hArr.length) {
                    AbstractC6912h<? extends T>[] abstractC6912hArr2 = new AbstractC6912h[(length >> 2) + length];
                    System.arraycopy(abstractC6912hArr, 0, abstractC6912hArr2, 0, length);
                    abstractC6912hArr = abstractC6912hArr2;
                }
                abstractC6912hArr[length] = abstractC6912h;
                length++;
            }
        } else {
            length = abstractC6912hArr.length;
        }
        int i = length;
        if (i == 0) {
            EnumC6950c.complete(abstractC6914j);
        } else {
            new C6986b(abstractC6914j, this.f28818c, i, this.f28819d, this.f28820e).m2386g(abstractC6912hArr);
        }
    }
}
