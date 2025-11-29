package p469k.p473z.p474a;

import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6932a;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p413t.C7061a;
import p469k.C7749t;

/* renamed from: k.z.a.a */
/* loaded from: classes2.dex */
final class C7760a<T> extends AbstractC6910g<T> {

    /* renamed from: a */
    private final AbstractC6910g<C7749t<T>> f30624a;

    /* renamed from: k.z.a.a$a */
    /* loaded from: classes2.dex */
    private static class C7761a<R> implements AbstractC6914j<C7749t<R>> {

        /* renamed from: a */
        private final AbstractC6914j<? super R> f30625a;

        /* renamed from: b */
        private boolean f30626b;

        C7761a(AbstractC6914j<? super R> abstractC6914j) {
            this.f30625a = abstractC6914j;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            if (!this.f30626b) {
                this.f30625a.mo216a(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            C7061a.m2274p(assertionError);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            this.f30625a.mo215b(abstractC6928b);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: d */
        public void mo214c(C7749t<R> c7749t) {
            if (c7749t.m267d()) {
                this.f30625a.mo214c(c7749t.m270a());
                return;
            }
            this.f30626b = true;
            C7766d c7766d = new C7766d(c7749t);
            try {
                this.f30625a.mo216a(c7766d);
            } catch (Throwable th) {
                C6937b.m2414b(th);
                C7061a.m2274p(new C6932a(c7766d, th));
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            if (!this.f30626b) {
                this.f30625a.onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7760a(AbstractC6910g<C7749t<T>> abstractC6910g) {
        this.f30624a = abstractC6910g;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    protected void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        this.f30624a.mo2376d(new C7761a(abstractC6914j));
    }
}
