package p393d.p394a.p401r.p406e.p409c;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p400q.AbstractC6918e;
import p393d.p394a.p401r.p402a.EnumC6922b;
import p393d.p394a.p401r.p402a.EnumC6923c;
import p393d.p394a.p401r.p403b.C6941b;
import p393d.p394a.p401r.p410f.C6995a;
import p393d.p394a.p401r.p412h.C7023b;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.e.c.b */
/* loaded from: classes2.dex */
public final class C6957b<T, R> extends AbstractC6883g<R> {

    /* renamed from: a */
    final AbstractC6885h<? extends T>[] f25967a;

    /* renamed from: b */
    final Iterable<? extends AbstractC6885h<? extends T>> f25968b;

    /* renamed from: c */
    final AbstractC6918e<? super Object[], ? extends R> f25969c;

    /* renamed from: d */
    final int f25970d;

    /* renamed from: e */
    final boolean f25971e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.b$a */
    /* loaded from: classes2.dex */
    public static final class C6958a<T, R> extends AtomicReference<AbstractC6901b> implements AbstractC6887j<T> {

        /* renamed from: a */
        final C6959b<T, R> f25972a;

        /* renamed from: b */
        final int f25973b;

        C6958a(C6959b<T, R> c6959b, int i) {
            this.f25972a = c6959b;
            this.f25973b = i;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            this.f25972a.mo24677e(this.f25973b, th);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            EnumC6922b.setOnce(this, abstractC6901b);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            this.f25972a.mo24678f(this.f25973b, t);
        }

        /* renamed from: d */
        public void mo24672d() {
            EnumC6922b.dispose(this);
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            this.f25972a.mo24676d(this.f25973b);
        }
    }

    /* renamed from: d.a.r.e.c.b$b */
    /* loaded from: classes2.dex */
    static final class C6959b<T, R> extends AtomicInteger implements AbstractC6901b {

        /* renamed from: a */
        final AbstractC6887j<? super R> f25974a;

        /* renamed from: b */
        final AbstractC6918e<? super Object[], ? extends R> f25975b;

        /* renamed from: c */
        final C6958a<T, R>[] f25976c;

        /* renamed from: d */
        Object[] f25977d;

        /* renamed from: e */
        final C6995a<Object[]> f25978e;

        /* renamed from: f */
        final boolean f25979f;

        /* renamed from: g */
        volatile boolean f25980g;

        /* renamed from: h */
        volatile boolean f25981h;

        /* renamed from: i */
        final C7023b f25982i = new C7023b();

        /* renamed from: j */
        int f25983j;

        /* renamed from: k */
        int f25984k;

        C6959b(AbstractC6887j<? super R> abstractC6887j, AbstractC6918e<? super Object[], ? extends R> abstractC6918e, int i, int i2, boolean z) {
            this.f25974a = abstractC6887j;
            this.f25975b = abstractC6918e;
            this.f25979f = z;
            this.f25977d = new Object[i];
            C6958a<T, R>[] c6958aArr = new C6958a[i];
            for (int i3 = 0; i3 < i; i3++) {
                c6958aArr[i3] = new C6958a<>(this, i3);
            }
            this.f25976c = c6958aArr;
            this.f25978e = new C6995a<>(i2);
        }

        /* renamed from: a */
        void mo24673a() {
            for (C6958a<T, R> c6958a : this.f25976c) {
                c6958a.mo24672d();
            }
        }

        /* renamed from: b */
        void mo24674b(C6995a<?> c6995a) {
            synchronized (this) {
                this.f25977d = null;
            }
            c6995a.clear();
        }

        /* renamed from: c */
        void mo24675c() {
            if (getAndIncrement() != 0) {
                return;
            }
            C6995a<Object[]> c6995a = this.f25978e;
            AbstractC6887j<? super R> abstractC6887j = this.f25974a;
            boolean z = this.f25979f;
            int i = 1;
            while (!this.f25980g) {
                if (z || this.f25982i.get() == null) {
                    boolean z2 = this.f25981h;
                    Object[] poll = c6995a.poll();
                    boolean z3 = poll == null;
                    if (z2 && z3) {
                        mo24674b(c6995a);
                        Throwable mo24740b = this.f25982i.mo24740b();
                        if (mo24740b == null) {
                            abstractC6887j.onComplete();
                            return;
                        } else {
                            abstractC6887j.mo10572a(mo24740b);
                            return;
                        }
                    } else if (z3) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        try {
                            abstractC6887j.mo10574c((Object) C6941b.m29982d(this.f25975b.apply(poll), "The combiner returned a null value"));
                        } catch (Throwable th) {
                            C6910b.m29955b(th);
                            this.f25982i.mo24739a(th);
                        }
                    }
                }
                mo24673a();
                mo24674b(c6995a);
                abstractC6887j.mo10572a(this.f25982i.mo24740b());
                return;
            }
            mo24674b(c6995a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
            if (r2 == r0.length) goto L19;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void mo24676d(int i) {
            synchronized (this) {
                Object[] objArr = this.f25977d;
                if (objArr == null) {
                    return;
                }
                boolean z = objArr[i] == null;
                if (!z) {
                    int i2 = this.f25984k + 1;
                    this.f25984k = i2;
                }
                this.f25981h = true;
                if (z) {
                    mo24673a();
                }
                mo24675c();
            }
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            if (!this.f25980g) {
                this.f25980g = true;
                mo24673a();
                if (getAndIncrement() != 0) {
                    return;
                }
                mo24674b(this.f25978e);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
            if (r1 == r4.length) goto L20;
         */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void mo24677e(int i, Throwable th) {
            if (!this.f25982i.mo24739a(th)) {
                C7034a.m30179p(th);
                return;
            }
            boolean z = true;
            if (this.f25979f) {
                synchronized (this) {
                    Object[] objArr = this.f25977d;
                    if (objArr == null) {
                        return;
                    }
                    boolean z2 = objArr[i] == null;
                    if (!z2) {
                        int i2 = this.f25984k + 1;
                        this.f25984k = i2;
                    }
                    this.f25981h = true;
                    z = z2;
                }
            }
            if (z) {
                mo24673a();
            }
            mo24675c();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: f */
        void mo24678f(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.f25977d;
                if (objArr == null) {
                    return;
                }
                Object obj = objArr[i];
                int i2 = this.f25983j;
                if (obj == null) {
                    i2++;
                    this.f25983j = i2;
                }
                objArr[i] = t;
                if (i2 == objArr.length) {
                    this.f25978e.offer(objArr.clone());
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    return;
                }
                mo24675c();
            }
        }

        /* renamed from: g */
        public void mo24679g(AbstractC6885h<? extends T>[] abstractC6885hArr) {
            C6958a<T, R>[] c6958aArr = this.f25976c;
            int length = c6958aArr.length;
            this.f25974a.mo10573b(this);
            for (int i = 0; i < length && !this.f25981h && !this.f25980g; i++) {
                abstractC6885hArr[i].mo24598d(c6958aArr[i]);
            }
        }
    }

    public C6957b(AbstractC6885h<? extends T>[] abstractC6885hArr, Iterable<? extends AbstractC6885h<? extends T>> iterable, AbstractC6918e<? super Object[], ? extends R> abstractC6918e, int i, boolean z) {
        this.f25967a = abstractC6885hArr;
        this.f25968b = iterable;
        this.f25969c = abstractC6918e;
        this.f25970d = i;
        this.f25971e = z;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    public void mo24613z(AbstractC6887j<? super R> abstractC6887j) {
        int length;
        AbstractC6885h<? extends T>[] abstractC6885hArr = this.f25967a;
        if (abstractC6885hArr == null) {
            abstractC6885hArr = new AbstractC6883g[8];
            length = 0;
            for (AbstractC6885h<? extends T> abstractC6885h : this.f25968b) {
                if (length == abstractC6885hArr.length) {
                    AbstractC6885h<? extends T>[] abstractC6885hArr2 = new AbstractC6885h[(length >> 2) + length];
                    System.arraycopy(abstractC6885hArr, 0, abstractC6885hArr2, 0, length);
                    abstractC6885hArr = abstractC6885hArr2;
                }
                abstractC6885hArr[length] = abstractC6885h;
                length++;
            }
        } else {
            length = abstractC6885hArr.length;
        }
        int i = length;
        if (i == 0) {
            EnumC6923c.complete(abstractC6887j);
        } else {
            new C6959b(abstractC6887j, this.f25969c, i, this.f25970d, this.f25971e).mo24679g(abstractC6885hArr);
        }
    }
}
