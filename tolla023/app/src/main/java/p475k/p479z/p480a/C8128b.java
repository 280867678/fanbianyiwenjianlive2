package p475k.p479z.p480a;

import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7274a;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p418t.C7403a;
import p475k.AbstractC8052d;
import p475k.AbstractC8055f;
import p475k.C8115t;

/* renamed from: k.z.a.b */
/* loaded from: classes2.dex */
final class C8128b<T> extends AbstractC7252g<C8115t<T>> {

    /* renamed from: a */
    private final AbstractC8052d<T> f31499a;

    /* renamed from: k.z.a.b$a */
    /* loaded from: classes2.dex */
    private static final class C8129a<T> implements AbstractC7270b, AbstractC8055f<T> {

        /* renamed from: a */
        private final AbstractC8052d<?> f31500a;

        /* renamed from: b */
        private final AbstractC7256j<? super C8115t<T>> f31501b;

        /* renamed from: c */
        private volatile boolean f31502c;

        /* renamed from: d */
        boolean f31503d = false;

        C8129a(AbstractC8052d<?> abstractC8052d, AbstractC7256j<? super C8115t<T>> abstractC7256j) {
            this.f31500a = abstractC8052d;
            this.f31501b = abstractC7256j;
        }

        @Override // p475k.AbstractC8055f
        /* renamed from: a */
        public void mo255a(AbstractC8052d<T> abstractC8052d, Throwable th) {
            if (abstractC8052d.mo364T()) {
                return;
            }
            try {
                this.f31501b.mo248a(th);
            } catch (Throwable th2) {
                C7279b.m2543b(th2);
                C7403a.m2403p(new C7274a(th, th2));
            }
        }

        @Override // p475k.AbstractC8055f
        /* renamed from: b */
        public void mo254b(AbstractC8052d<T> abstractC8052d, C8115t<T> c8115t) {
            if (this.f31502c) {
                return;
            }
            try {
                this.f31501b.mo246c(c8115t);
                if (this.f31502c) {
                    return;
                }
                this.f31503d = true;
                this.f31501b.onComplete();
            } catch (Throwable th) {
                C7279b.m2543b(th);
                if (this.f31503d) {
                    C7403a.m2403p(th);
                } else if (this.f31502c) {
                } else {
                    try {
                        this.f31501b.mo248a(th);
                    } catch (Throwable th2) {
                        C7279b.m2543b(th2);
                        C7403a.m2403p(new C7274a(th, th2));
                    }
                }
            }
        }

        /* renamed from: c */
        public boolean m253c() {
            return this.f31502c;
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            this.f31502c = true;
            this.f31500a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8128b(AbstractC8052d<T> abstractC8052d) {
        this.f31499a = abstractC8052d;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    protected void mo249z(AbstractC7256j<? super C8115t<T>> abstractC7256j) {
        AbstractC8052d<T> mo362W = this.f31499a.mo362W();
        C8129a c8129a = new C8129a(mo362W, abstractC7256j);
        abstractC7256j.mo247b(c8129a);
        if (!c8129a.m253c()) {
            mo362W.mo357n(c8129a);
        }
    }
}
