package p475k.p479z.p480a;

import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7274a;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p418t.C7403a;
import p475k.C8115t;

/* renamed from: k.z.a.a */
/* loaded from: classes2.dex */
final class C8126a<T> extends AbstractC7252g<T> {

    /* renamed from: a */
    private final AbstractC7252g<C8115t<T>> f31496a;

    /* renamed from: k.z.a.a$a */
    /* loaded from: classes2.dex */
    private static class C8127a<R> implements AbstractC7256j<C8115t<R>> {

        /* renamed from: a */
        private final AbstractC7256j<? super R> f31497a;

        /* renamed from: b */
        private boolean f31498b;

        C8127a(AbstractC7256j<? super R> abstractC7256j) {
            this.f31497a = abstractC7256j;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            if (!this.f31498b) {
                this.f31497a.mo248a(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            C7403a.m2403p(assertionError);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            this.f31497a.mo247b(abstractC7270b);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: d */
        public void mo246c(C8115t<R> c8115t) {
            if (c8115t.m299d()) {
                this.f31497a.mo246c(c8115t.m302a());
                return;
            }
            this.f31498b = true;
            C8132d c8132d = new C8132d(c8115t);
            try {
                this.f31497a.mo248a(c8132d);
            } catch (Throwable th) {
                C7279b.m2543b(th);
                C7403a.m2403p(new C7274a(c8132d, th));
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            if (!this.f31498b) {
                this.f31497a.onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8126a(AbstractC7252g<C8115t<T>> abstractC7252g) {
        this.f31496a = abstractC7252g;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    protected void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        this.f31496a.mo2505d(new C8127a(abstractC7256j));
    }
}
