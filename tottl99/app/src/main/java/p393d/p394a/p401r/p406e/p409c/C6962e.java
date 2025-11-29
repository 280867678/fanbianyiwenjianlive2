package p393d.p394a.p401r.p406e.p409c;

import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p400q.AbstractC6920g;
import p393d.p394a.p401r.p405d.AbstractC6946a;

/* renamed from: d.a.r.e.c.e */
/* loaded from: classes2.dex */
public final class C6962e<T> extends AbstractC6956a<T, T> {

    /* renamed from: b */
    final AbstractC6920g<? super T> f25988b;

    /* renamed from: d.a.r.e.c.e$a */
    /* loaded from: classes2.dex */
    static final class C6963a<T> extends AbstractC6946a<T, T> {

        /* renamed from: f */
        final AbstractC6920g<? super T> f25989f;

        C6963a(AbstractC6887j<? super T> abstractC6887j, AbstractC6920g<? super T> abstractC6920g) {
            super(abstractC6887j);
            this.f25989f = abstractC6920g;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            if (this.f25953e != 0) {
                this.f25949a.mo10574c(null);
                return;
            }
            try {
                if (!this.f25989f.mo10719a(t)) {
                    return;
                }
                this.f25949a.mo10574c(t);
            } catch (Throwable th) {
                mo24670f(th);
            }
        }

        @Override // p393d.p394a.p401r.p404c.AbstractC6945c
        public T poll() {
            T poll;
            do {
                poll = this.f25951c.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.f25989f.mo10719a(poll));
            return poll;
        }

        @Override // p393d.p394a.p401r.p404c.AbstractC6944b
        public int requestFusion(int i) {
            return mo24671g(i);
        }
    }

    public C6962e(AbstractC6885h<T> abstractC6885h, AbstractC6920g<? super T> abstractC6920g) {
        super(abstractC6885h);
        this.f25988b = abstractC6920g;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    public void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        this.f25966a.mo24598d(new C6963a(abstractC6887j, this.f25988b));
    }
}
