package p469k.p473z.p474a;

import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6932a;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p413t.C7061a;
import p469k.C7749t;

/* renamed from: k.z.a.f */
/* loaded from: classes2.dex */
final class C7768f<T> extends AbstractC6910g<C7767e<T>> {

    /* renamed from: a */
    private final AbstractC6910g<C7749t<T>> f30637a;

    /* renamed from: k.z.a.f$a */
    /* loaded from: classes2.dex */
    private static class C7769a<R> implements AbstractC6914j<C7749t<R>> {

        /* renamed from: a */
        private final AbstractC6914j<? super C7767e<R>> f30638a;

        C7769a(AbstractC6914j<? super C7767e<R>> abstractC6914j) {
            this.f30638a = abstractC6914j;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            try {
                this.f30638a.mo214c(C7767e.m219a(th));
                this.f30638a.onComplete();
            } catch (Throwable th2) {
                try {
                    this.f30638a.mo216a(th2);
                } catch (Throwable th3) {
                    C6937b.m2414b(th3);
                    C7061a.m2274p(new C6932a(th2, th3));
                }
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            this.f30638a.mo215b(abstractC6928b);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: d */
        public void mo214c(C7749t<R> c7749t) {
            this.f30638a.mo214c(C7767e.m218b(c7749t));
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            this.f30638a.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7768f(AbstractC6910g<C7749t<T>> abstractC6910g) {
        this.f30637a = abstractC6910g;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    protected void mo217z(AbstractC6914j<? super C7767e<T>> abstractC6914j) {
        this.f30637a.mo2376d(new C7769a(abstractC6914j));
    }
}
