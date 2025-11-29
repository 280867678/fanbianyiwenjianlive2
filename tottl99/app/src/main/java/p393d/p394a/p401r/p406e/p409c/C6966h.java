package p393d.p394a.p401r.p406e.p409c;

import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p400q.AbstractC6918e;
import p393d.p394a.p401r.p403b.C6941b;
import p393d.p394a.p401r.p405d.AbstractC6946a;

/* renamed from: d.a.r.e.c.h */
/* loaded from: classes2.dex */
public final class C6966h<T, U> extends AbstractC6956a<T, U> {

    /* renamed from: b */
    final AbstractC6918e<? super T, ? extends U> f25992b;

    /* renamed from: d.a.r.e.c.h$a */
    /* loaded from: classes2.dex */
    static final class C6967a<T, U> extends AbstractC6946a<T, U> {

        /* renamed from: f */
        final AbstractC6918e<? super T, ? extends U> f25993f;

        C6967a(AbstractC6887j<? super U> abstractC6887j, AbstractC6918e<? super T, ? extends U> abstractC6918e) {
            super(abstractC6887j);
            this.f25993f = abstractC6918e;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            if (this.f25952d) {
                return;
            }
            if (this.f25953e != 0) {
                this.f25949a.mo10574c(null);
                return;
            }
            try {
                this.f25949a.mo10574c(C6941b.m29982d(this.f25993f.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                mo24670f(th);
            }
        }

        @Override // p393d.p394a.p401r.p404c.AbstractC6945c
        public U poll() {
            T poll = this.f25951c.poll();
            if (poll != null) {
                return (U) C6941b.m29982d(this.f25993f.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }

        @Override // p393d.p394a.p401r.p404c.AbstractC6944b
        public int requestFusion(int i) {
            return mo24671g(i);
        }
    }

    public C6966h(AbstractC6885h<T> abstractC6885h, AbstractC6918e<? super T, ? extends U> abstractC6918e) {
        super(abstractC6885h);
        this.f25992b = abstractC6918e;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    public void mo24613z(AbstractC6887j<? super U> abstractC6887j) {
        this.f25966a.mo24598d(new C6967a(abstractC6887j, this.f25992b));
    }
}
