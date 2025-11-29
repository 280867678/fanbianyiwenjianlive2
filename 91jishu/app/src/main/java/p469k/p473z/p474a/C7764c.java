package p469k.p473z.p474a;

import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6932a;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p413t.C7061a;
import p469k.AbstractC7686d;
import p469k.C7749t;

/* renamed from: k.z.a.c */
/* loaded from: classes2.dex */
final class C7764c<T> extends AbstractC6910g<C7749t<T>> {

    /* renamed from: a */
    private final AbstractC7686d<T> f30632a;

    /* renamed from: k.z.a.c$a */
    /* loaded from: classes2.dex */
    private static final class C7765a implements AbstractC6928b {

        /* renamed from: a */
        private final AbstractC7686d<?> f30633a;

        /* renamed from: b */
        private volatile boolean f30634b;

        C7765a(AbstractC7686d<?> abstractC7686d) {
            this.f30633a = abstractC7686d;
        }

        /* renamed from: a */
        public boolean m220a() {
            return this.f30634b;
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            this.f30634b = true;
            this.f30633a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7764c(AbstractC7686d<T> abstractC7686d) {
        this.f30632a = abstractC7686d;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    protected void mo217z(AbstractC6914j<? super C7749t<T>> abstractC6914j) {
        boolean z;
        AbstractC7686d<T> mo330W = this.f30632a.mo330W();
        C7765a c7765a = new C7765a(mo330W);
        abstractC6914j.mo215b(c7765a);
        if (c7765a.m220a()) {
            return;
        }
        try {
            C7749t<T> mo331U = mo330W.mo331U();
            if (!c7765a.m220a()) {
                abstractC6914j.mo214c(mo331U);
            }
            if (c7765a.m220a()) {
                return;
            }
            try {
                abstractC6914j.onComplete();
            } catch (Throwable th) {
                th = th;
                z = true;
                C6937b.m2414b(th);
                if (z) {
                    C7061a.m2274p(th);
                } else if (c7765a.m220a()) {
                } else {
                    try {
                        abstractC6914j.mo216a(th);
                    } catch (Throwable th2) {
                        C6937b.m2414b(th2);
                        C7061a.m2274p(new C6932a(th, th2));
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }
}
