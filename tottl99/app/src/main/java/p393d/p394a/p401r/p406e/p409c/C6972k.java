package p393d.p394a.p401r.p406e.p409c;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p400q.AbstractC6917d;
import p393d.p394a.p401r.p402a.EnumC6922b;
import p393d.p394a.p401r.p412h.C7024c;
import p393d.p394a.p413s.AbstractC7033a;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.e.c.k */
/* loaded from: classes2.dex */
public final class C6972k<T> extends AbstractC7033a<T> implements AbstractC6979m<T> {

    /* renamed from: a */
    final AbstractC6885h<T> f26012a;

    /* renamed from: b */
    final AtomicReference<C6974b<T>> f26013b;

    /* renamed from: c */
    final AbstractC6885h<T> f26014c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.k$a */
    /* loaded from: classes2.dex */
    public static final class C6973a<T> extends AtomicReference<Object> implements AbstractC6901b {

        /* renamed from: a */
        final AbstractC6887j<? super T> f26015a;

        C6973a(AbstractC6887j<? super T> abstractC6887j) {
            this.f26015a = abstractC6887j;
        }

        /* renamed from: a */
        void mo24688a(C6974b<T> c6974b) {
            if (!compareAndSet(null, c6974b)) {
                c6974b.mo24691f(this);
            }
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            ((C6974b) andSet).mo24691f(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.k$b */
    /* loaded from: classes2.dex */
    public static final class C6974b<T> implements AbstractC6887j<T>, AbstractC6901b {

        /* renamed from: a */
        static final C6973a[] f26016a = new C6973a[0];

        /* renamed from: b */
        static final C6973a[] f26017b = new C6973a[0];

        /* renamed from: c */
        final AtomicReference<C6974b<T>> f26018c;

        /* renamed from: f */
        final AtomicReference<AbstractC6901b> f26021f = new AtomicReference<>();

        /* renamed from: d */
        final AtomicReference<C6973a<T>[]> f26019d = new AtomicReference<>(f26016a);

        /* renamed from: e */
        final AtomicBoolean f26020e = new AtomicBoolean();

        C6974b(AtomicReference<C6974b<T>> atomicReference) {
            this.f26018c = atomicReference;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            this.f26018c.compareAndSet(this, null);
            C6973a<T>[] andSet = this.f26019d.getAndSet(f26017b);
            if (andSet.length == 0) {
                C7034a.m30179p(th);
                return;
            }
            for (C6973a<T> c6973a : andSet) {
                c6973a.f26015a.mo10572a(th);
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            EnumC6922b.setOnce(this.f26021f, abstractC6901b);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            for (C6973a<T> c6973a : this.f26019d.get()) {
                c6973a.f26015a.mo10574c(t);
            }
        }

        /* renamed from: d */
        boolean mo24689d(C6973a<T> c6973a) {
            C6973a<T>[] c6973aArr;
            C6973a<T>[] c6973aArr2;
            do {
                c6973aArr = this.f26019d.get();
                if (c6973aArr == f26017b) {
                    return false;
                }
                int length = c6973aArr.length;
                c6973aArr2 = new C6973a[length + 1];
                System.arraycopy(c6973aArr, 0, c6973aArr2, 0, length);
                c6973aArr2[length] = c6973a;
            } while (!this.f26019d.compareAndSet(c6973aArr, c6973aArr2));
            return true;
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            AtomicReference<C6973a<T>[]> atomicReference = this.f26019d;
            C6973a<T>[] c6973aArr = f26017b;
            if (atomicReference.getAndSet(c6973aArr) != c6973aArr) {
                this.f26018c.compareAndSet(this, null);
                EnumC6922b.dispose(this.f26021f);
            }
        }

        /* renamed from: e */
        public boolean mo24690e() {
            return this.f26019d.get() == f26017b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: f */
        void mo24691f(C6973a<T> c6973a) {
            C6973a<T>[] c6973aArr;
            C6973a[] c6973aArr2;
            do {
                c6973aArr = this.f26019d.get();
                int length = c6973aArr.length;
                if (length == 0) {
                    return;
                }
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (c6973aArr[i2].equals(c6973a)) {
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
                    c6973aArr2 = f26016a;
                } else {
                    C6973a[] c6973aArr3 = new C6973a[length - 1];
                    System.arraycopy(c6973aArr, 0, c6973aArr3, 0, i);
                    System.arraycopy(c6973aArr, i + 1, c6973aArr3, i, (length - i) - 1);
                    c6973aArr2 = c6973aArr3;
                }
            } while (!this.f26019d.compareAndSet(c6973aArr, c6973aArr2));
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            this.f26018c.compareAndSet(this, null);
            for (C6973a<T> c6973a : this.f26019d.getAndSet(f26017b)) {
                c6973a.f26015a.onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.k$c */
    /* loaded from: classes2.dex */
    public static final class C6975c<T> implements AbstractC6885h<T> {

        /* renamed from: a */
        private final AtomicReference<C6974b<T>> f26022a;

        C6975c(AtomicReference<C6974b<T>> atomicReference) {
            this.f26022a = atomicReference;
        }

        @Override // p393d.p394a.AbstractC6885h
        /* renamed from: d */
        public void mo24598d(AbstractC6887j<? super T> abstractC6887j) {
            C6973a c6973a = new C6973a(abstractC6887j);
            abstractC6887j.mo10573b(c6973a);
            while (true) {
                C6974b<T> c6974b = this.f26022a.get();
                if (c6974b == null || c6974b.mo24690e()) {
                    C6974b<T> c6974b2 = new C6974b<>(this.f26022a);
                    if (!this.f26022a.compareAndSet(c6974b, c6974b2)) {
                        continue;
                    } else {
                        c6974b = c6974b2;
                    }
                }
                if (c6974b.mo24689d(c6973a)) {
                    c6973a.mo24688a(c6974b);
                    return;
                }
            }
        }
    }

    private C6972k(AbstractC6885h<T> abstractC6885h, AbstractC6885h<T> abstractC6885h2, AtomicReference<C6974b<T>> atomicReference) {
        this.f26014c = abstractC6885h;
        this.f26012a = abstractC6885h2;
        this.f26013b = atomicReference;
    }

    /* renamed from: I */
    public static <T> AbstractC7033a<T> m30025I(AbstractC6885h<T> abstractC6885h) {
        AtomicReference atomicReference = new AtomicReference();
        return C7034a.m30178o(new C6972k(new C6975c(atomicReference), abstractC6885h, atomicReference));
    }

    @Override // p393d.p394a.p413s.AbstractC7033a
    /* renamed from: F */
    public void mo24686F(AbstractC6917d<? super AbstractC6901b> abstractC6917d) {
        C6974b<T> c6974b;
        while (true) {
            c6974b = this.f26013b.get();
            if (c6974b != null && !c6974b.mo24690e()) {
                break;
            }
            C6974b<T> c6974b2 = new C6974b<>(this.f26013b);
            if (this.f26013b.compareAndSet(c6974b, c6974b2)) {
                c6974b = c6974b2;
                break;
            }
        }
        boolean z = true;
        if (c6974b.f26020e.get() || !c6974b.f26020e.compareAndSet(false, true)) {
            z = false;
        }
        try {
            abstractC6917d.mo6760a(c6974b);
            if (!z) {
                return;
            }
            this.f26012a.mo24598d(c6974b);
        } catch (Throwable th) {
            C6910b.m29955b(th);
            throw C7024c.m30150c(th);
        }
    }

    @Override // p393d.p394a.p401r.p406e.p409c.AbstractC6979m
    /* renamed from: f */
    public AbstractC6885h<T> mo24687f() {
        return this.f26012a;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    protected void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        this.f26014c.mo24598d(abstractC6887j);
    }
}
