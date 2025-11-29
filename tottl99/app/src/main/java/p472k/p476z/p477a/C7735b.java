package p472k.p476z.p477a;

import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6905a;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p414t.C7034a;
import p472k.AbstractC7659d;
import p472k.AbstractC7662f;
import p472k.C7722t;

/* renamed from: k.z.a.b */
/* loaded from: classes2.dex */
final class C7735b<T> extends AbstractC6883g<C7722t<T>> {

    /* renamed from: a */
    private final AbstractC7659d<T> f27778a;

    /* renamed from: k.z.a.b$a */
    /* loaded from: classes2.dex */
    private static final class C7736a<T> implements AbstractC6901b, AbstractC7662f<T> {

        /* renamed from: a */
        private final AbstractC7659d<?> f27779a;

        /* renamed from: b */
        private final AbstractC6887j<? super C7722t<T>> f27780b;

        /* renamed from: c */
        private volatile boolean f27781c;

        /* renamed from: d */
        boolean f27782d = false;

        C7736a(AbstractC7659d<?> abstractC7659d, AbstractC6887j<? super C7722t<T>> abstractC6887j) {
            this.f27779a = abstractC7659d;
            this.f27780b = abstractC6887j;
        }

        @Override // p472k.AbstractC7662f
        /* renamed from: a */
        public void mo26291a(AbstractC7659d<T> abstractC7659d, Throwable th) {
            if (abstractC7659d.mo26283T()) {
                return;
            }
            try {
                this.f27780b.mo10572a(th);
            } catch (Throwable th2) {
                C6910b.m29955b(th2);
                C7034a.m30179p(new C6905a(th, th2));
            }
        }

        @Override // p472k.AbstractC7662f
        /* renamed from: b */
        public void mo26292b(AbstractC7659d<T> abstractC7659d, C7722t<T> c7722t) {
            if (this.f27781c) {
                return;
            }
            try {
                this.f27780b.mo10574c(c7722t);
                if (this.f27781c) {
                    return;
                }
                this.f27782d = true;
                this.f27780b.onComplete();
            } catch (Throwable th) {
                C6910b.m29955b(th);
                if (this.f27782d) {
                    C7034a.m30179p(th);
                } else if (this.f27781c) {
                } else {
                    try {
                        this.f27780b.mo10572a(th);
                    } catch (Throwable th2) {
                        C6910b.m29955b(th2);
                        C7034a.m30179p(new C6905a(th, th2));
                    }
                }
            }
        }

        /* renamed from: c */
        public boolean mo26388c() {
            return this.f27781c;
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            this.f27781c = true;
            this.f27779a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7735b(AbstractC7659d<T> abstractC7659d) {
        this.f27778a = abstractC7659d;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    protected void mo24613z(AbstractC6887j<? super C7722t<T>> abstractC6887j) {
        AbstractC7659d<T> mo26285W = this.f27778a.mo26285W();
        C7736a c7736a = new C7736a(mo26285W, abstractC6887j);
        abstractC6887j.mo10573b(c7736a);
        if (!c7736a.mo26388c()) {
            mo26285W.mo26287l(c7736a);
        }
    }
}
