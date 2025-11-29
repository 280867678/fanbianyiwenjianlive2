package p475k.p479z.p480a;

import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7274a;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p418t.C7403a;
import p475k.C8115t;

/* renamed from: k.z.a.f */
/* loaded from: classes2.dex */
final class C8134f<T> extends AbstractC7252g<C8133e<T>> {

    /* renamed from: a */
    private final AbstractC7252g<C8115t<T>> f31509a;

    /* renamed from: k.z.a.f$a */
    /* loaded from: classes2.dex */
    private static class C8135a<R> implements AbstractC7256j<C8115t<R>> {

        /* renamed from: a */
        private final AbstractC7256j<? super C8133e<R>> f31510a;

        C8135a(AbstractC7256j<? super C8133e<R>> abstractC7256j) {
            this.f31510a = abstractC7256j;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            try {
                this.f31510a.mo246c(C8133e.m251a(th));
                this.f31510a.onComplete();
            } catch (Throwable th2) {
                try {
                    this.f31510a.mo248a(th2);
                } catch (Throwable th3) {
                    C7279b.m2543b(th3);
                    C7403a.m2403p(new C7274a(th2, th3));
                }
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            this.f31510a.mo247b(abstractC7270b);
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: d */
        public void mo246c(C8115t<R> c8115t) {
            this.f31510a.mo246c(C8133e.m250b(c8115t));
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            this.f31510a.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8134f(AbstractC7252g<C8115t<T>> abstractC7252g) {
        this.f31509a = abstractC7252g;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    protected void mo249z(AbstractC7256j<? super C8133e<T>> abstractC7256j) {
        this.f31509a.mo2505d(new C8135a(abstractC7256j));
    }
}
