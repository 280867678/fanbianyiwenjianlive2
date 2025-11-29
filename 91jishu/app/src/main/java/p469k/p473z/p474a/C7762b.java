package p469k.p473z.p474a;

import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6932a;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p413t.C7061a;
import p469k.AbstractC7686d;
import p469k.AbstractC7689f;
import p469k.C7749t;

/* renamed from: k.z.a.b */
/* loaded from: classes2.dex */
final class C7762b<T> extends AbstractC6910g<C7749t<T>> {

    /* renamed from: a */
    private final AbstractC7686d<T> f30627a;

    /* renamed from: k.z.a.b$a */
    /* loaded from: classes2.dex */
    private static final class C7763a<T> implements AbstractC6928b, AbstractC7689f<T> {

        /* renamed from: a */
        private final AbstractC7686d<?> f30628a;

        /* renamed from: b */
        private final AbstractC6914j<? super C7749t<T>> f30629b;

        /* renamed from: c */
        private volatile boolean f30630c;

        /* renamed from: d */
        boolean f30631d = false;

        C7763a(AbstractC7686d<?> abstractC7686d, AbstractC6914j<? super C7749t<T>> abstractC6914j) {
            this.f30628a = abstractC7686d;
            this.f30629b = abstractC6914j;
        }

        @Override // p469k.AbstractC7689f
        /* renamed from: a */
        public void mo223a(AbstractC7686d<T> abstractC7686d, Throwable th) {
            if (abstractC7686d.mo332T()) {
                return;
            }
            try {
                this.f30629b.mo216a(th);
            } catch (Throwable th2) {
                C6937b.m2414b(th2);
                C7061a.m2274p(new C6932a(th, th2));
            }
        }

        @Override // p469k.AbstractC7689f
        /* renamed from: b */
        public void mo222b(AbstractC7686d<T> abstractC7686d, C7749t<T> c7749t) {
            if (this.f30630c) {
                return;
            }
            try {
                this.f30629b.mo214c(c7749t);
                if (this.f30630c) {
                    return;
                }
                this.f30631d = true;
                this.f30629b.onComplete();
            } catch (Throwable th) {
                C6937b.m2414b(th);
                if (this.f30631d) {
                    C7061a.m2274p(th);
                } else if (this.f30630c) {
                } else {
                    try {
                        this.f30629b.mo216a(th);
                    } catch (Throwable th2) {
                        C6937b.m2414b(th2);
                        C7061a.m2274p(new C6932a(th, th2));
                    }
                }
            }
        }

        /* renamed from: c */
        public boolean m221c() {
            return this.f30630c;
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            this.f30630c = true;
            this.f30628a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7762b(AbstractC7686d<T> abstractC7686d) {
        this.f30627a = abstractC7686d;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    protected void mo217z(AbstractC6914j<? super C7749t<T>> abstractC6914j) {
        AbstractC7686d<T> mo330W = this.f30627a.mo330W();
        C7763a c7763a = new C7763a(mo330W, abstractC6914j);
        abstractC6914j.mo215b(c7763a);
        if (!c7763a.m221c()) {
            mo330W.mo325l(c7763a);
        }
    }
}
