package p393d.p394a.p401r.p406e.p409c;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p400q.AbstractC6917d;
import p393d.p394a.p401r.p402a.AbstractC6925e;
import p393d.p394a.p401r.p402a.EnumC6922b;
import p393d.p394a.p401r.p412h.C7024c;
import p393d.p394a.p413s.AbstractC7033a;

/* renamed from: d.a.r.e.c.l */
/* loaded from: classes2.dex */
public final class C6976l<T> extends AbstractC7033a<T> implements AbstractC6925e {

    /* renamed from: a */
    final AbstractC6885h<T> f26023a;

    /* renamed from: b */
    final AtomicReference<C6978b<T>> f26024b = new AtomicReference<>();

    /* renamed from: d.a.r.e.c.l$a */
    /* loaded from: classes2.dex */
    public static final class C6977a<T> extends AtomicReference<C6978b<T>> implements AbstractC6901b {

        /* renamed from: a */
        final AbstractC6887j<? super T> f26025a;

        C6977a(AbstractC6887j<? super T> abstractC6887j, C6978b<T> c6978b) {
            this.f26025a = abstractC6887j;
            lazySet(c6978b);
        }

        /* renamed from: a */
        public boolean mo24692a() {
            return get() == null;
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            C6978b<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.mo24695f(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.e.c.l$b */
    /* loaded from: classes2.dex */
    public static final class C6978b<T> extends AtomicReference<C6977a<T>[]> implements AbstractC6887j<T>, AbstractC6901b {

        /* renamed from: a */
        static final C6977a[] f26026a = new C6977a[0];

        /* renamed from: b */
        static final C6977a[] f26027b = new C6977a[0];

        /* renamed from: d */
        final AtomicReference<C6978b<T>> f26029d;

        /* renamed from: f */
        Throwable f26031f;

        /* renamed from: c */
        final AtomicBoolean f26028c = new AtomicBoolean();

        /* renamed from: e */
        final AtomicReference<AbstractC6901b> f26030e = new AtomicReference<>();

        C6978b(AtomicReference<C6978b<T>> atomicReference) {
            this.f26029d = atomicReference;
            lazySet(f26026a);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            this.f26031f = th;
            this.f26030e.lazySet(EnumC6922b.DISPOSED);
            for (C6977a<T> c6977a : getAndSet(f26027b)) {
                c6977a.f26025a.mo10572a(th);
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            EnumC6922b.setOnce(this.f26030e, abstractC6901b);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            for (C6977a<T> c6977a : get()) {
                c6977a.f26025a.mo10574c(t);
            }
        }

        /* renamed from: d */
        public boolean mo24693d(C6977a<T> c6977a) {
            C6977a<T>[] c6977aArr;
            C6977a[] c6977aArr2;
            do {
                c6977aArr = get();
                if (c6977aArr == f26027b) {
                    return false;
                }
                int length = c6977aArr.length;
                c6977aArr2 = new C6977a[length + 1];
                System.arraycopy(c6977aArr, 0, c6977aArr2, 0, length);
                c6977aArr2[length] = c6977a;
            } while (!compareAndSet(c6977aArr, c6977aArr2));
            return true;
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            getAndSet(f26027b);
            this.f26029d.compareAndSet(this, null);
            EnumC6922b.dispose(this.f26030e);
        }

        /* renamed from: e */
        public boolean mo24694e() {
            return get() == f26027b;
        }

        /* renamed from: f */
        public void mo24695f(C6977a<T> c6977a) {
            C6977a<T>[] c6977aArr;
            C6977a[] c6977aArr2;
            do {
                c6977aArr = get();
                int length = c6977aArr.length;
                if (length == 0) {
                    return;
                }
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (c6977aArr[i2] == c6977a) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i < 0) {
                    return;
                }
                c6977aArr2 = f26026a;
                if (length != 1) {
                    c6977aArr2 = new C6977a[length - 1];
                    System.arraycopy(c6977aArr, 0, c6977aArr2, 0, i);
                    System.arraycopy(c6977aArr, i + 1, c6977aArr2, i, (length - i) - 1);
                }
            } while (!compareAndSet(c6977aArr, c6977aArr2));
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            this.f26030e.lazySet(EnumC6922b.DISPOSED);
            for (C6977a<T> c6977a : getAndSet(f26027b)) {
                c6977a.f26025a.onComplete();
            }
        }
    }

    public C6976l(AbstractC6885h<T> abstractC6885h) {
        this.f26023a = abstractC6885h;
    }

    @Override // p393d.p394a.p413s.AbstractC7033a
    /* renamed from: F */
    public void mo24686F(AbstractC6917d<? super AbstractC6901b> abstractC6917d) {
        C6978b<T> c6978b;
        while (true) {
            c6978b = this.f26024b.get();
            if (c6978b != null && !c6978b.mo24694e()) {
                break;
            }
            C6978b<T> c6978b2 = new C6978b<>(this.f26024b);
            if (this.f26024b.compareAndSet(c6978b, c6978b2)) {
                c6978b = c6978b2;
                break;
            }
        }
        boolean z = true;
        if (c6978b.f26028c.get() || !c6978b.f26028c.compareAndSet(false, true)) {
            z = false;
        }
        try {
            abstractC6917d.mo6760a(c6978b);
            if (!z) {
                return;
            }
            this.f26023a.mo24598d(c6978b);
        } catch (Throwable th) {
            C6910b.m29955b(th);
            throw C7024c.m30150c(th);
        }
    }

    @Override // p393d.p394a.p401r.p402a.AbstractC6925e
    /* renamed from: e */
    public void mo24655e(AbstractC6901b abstractC6901b) {
        this.f26024b.compareAndSet((C6978b) abstractC6901b, null);
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    protected void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        C6978b<T> c6978b;
        while (true) {
            c6978b = this.f26024b.get();
            if (c6978b != null) {
                break;
            }
            C6978b<T> c6978b2 = new C6978b<>(this.f26024b);
            if (this.f26024b.compareAndSet(c6978b, c6978b2)) {
                c6978b = c6978b2;
                break;
            }
        }
        C6977a<T> c6977a = new C6977a<>(abstractC6887j, c6978b);
        abstractC6887j.mo10573b(c6977a);
        if (c6978b.mo24693d(c6977a)) {
            if (!c6977a.mo24692a()) {
                return;
            }
            c6978b.mo24695f(c6977a);
            return;
        }
        Throwable th = c6978b.f26031f;
        if (th != null) {
            abstractC6887j.mo10572a(th);
        } else {
            abstractC6887j.onComplete();
        }
    }
}
