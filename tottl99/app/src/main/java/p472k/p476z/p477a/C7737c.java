package p472k.p476z.p477a;

import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6905a;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p414t.C7034a;
import p472k.AbstractC7659d;
import p472k.C7722t;

/* renamed from: k.z.a.c */
/* loaded from: classes2.dex */
final class C7737c<T> extends AbstractC6883g<C7722t<T>> {

    /* renamed from: a */
    private final AbstractC7659d<T> f27783a;

    /* renamed from: k.z.a.c$a */
    /* loaded from: classes2.dex */
    private static final class C7738a implements AbstractC6901b {

        /* renamed from: a */
        private final AbstractC7659d<?> f27784a;

        /* renamed from: b */
        private volatile boolean f27785b;

        C7738a(AbstractC7659d<?> abstractC7659d) {
            this.f27784a = abstractC7659d;
        }

        /* renamed from: a */
        public boolean mo26389a() {
            return this.f27785b;
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            this.f27785b = true;
            this.f27784a.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7737c(AbstractC7659d<T> abstractC7659d) {
        this.f27783a = abstractC7659d;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    protected void mo24613z(AbstractC6887j<? super C7722t<T>> abstractC6887j) {
        boolean z;
        AbstractC7659d<T> mo26285W = this.f27783a.mo26285W();
        C7738a c7738a = new C7738a(mo26285W);
        abstractC6887j.mo10573b(c7738a);
        if (c7738a.mo26389a()) {
            return;
        }
        try {
            C7722t<T> mo26284U = mo26285W.mo26284U();
            if (!c7738a.mo26389a()) {
                abstractC6887j.mo10574c(mo26284U);
            }
            if (c7738a.mo26389a()) {
                return;
            }
            try {
                abstractC6887j.onComplete();
            } catch (Throwable th) {
                th = th;
                z = true;
                C6910b.m29955b(th);
                if (z) {
                    C7034a.m30179p(th);
                } else if (c7738a.mo26389a()) {
                } else {
                    try {
                        abstractC6887j.mo10572a(th);
                    } catch (Throwable th2) {
                        C6910b.m29955b(th2);
                        C7034a.m30179p(new C6905a(th, th2));
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }
}
