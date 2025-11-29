package p475k.p479z.p480a;

import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7274a;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p418t.C7403a;
import p475k.AbstractC8052d;
import p475k.C8115t;

/* renamed from: k.z.a.c */
/* loaded from: classes2.dex */
final class C8130c<T> extends AbstractC7252g<C8115t<T>> {

    /* renamed from: a */
    private final AbstractC8052d<T> f31504a;

    /* renamed from: k.z.a.c$a */
    /* loaded from: classes2.dex */
    private static final class C8131a implements AbstractC7270b {

        /* renamed from: a */
        private final AbstractC8052d<?> f31505a;

        /* renamed from: b */
        private volatile boolean f31506b;

        C8131a(AbstractC8052d<?> abstractC8052d) {
            this.f31505a = abstractC8052d;
        }

        /* renamed from: a */
        public boolean m252a() {
            return this.f31506b;
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            this.f31506b = true;
            this.f31505a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8130c(AbstractC8052d<T> abstractC8052d) {
        this.f31504a = abstractC8052d;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    protected void mo249z(AbstractC7256j<? super C8115t<T>> abstractC7256j) {
        boolean z;
        AbstractC8052d<T> mo362W = this.f31504a.mo362W();
        C8131a c8131a = new C8131a(mo362W);
        abstractC7256j.mo247b(c8131a);
        if (c8131a.m252a()) {
            return;
        }
        try {
            C8115t<T> mo363U = mo362W.mo363U();
            if (!c8131a.m252a()) {
                abstractC7256j.mo246c(mo363U);
            }
            if (c8131a.m252a()) {
                return;
            }
            try {
                abstractC7256j.onComplete();
            } catch (Throwable th) {
                th = th;
                z = true;
                C7279b.m2543b(th);
                if (z) {
                    C7403a.m2403p(th);
                } else if (c8131a.m252a()) {
                } else {
                    try {
                        abstractC7256j.mo248a(th);
                    } catch (Throwable th2) {
                        C7279b.m2543b(th2);
                        C7403a.m2403p(new C7274a(th, th2));
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }
}
