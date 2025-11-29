package p472k.p476z.p477a;

import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6905a;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p414t.C7034a;
import p472k.C7722t;

/* renamed from: k.z.a.a */
/* loaded from: classes2.dex */
final class C7733a<T> extends AbstractC6883g<T> {

    /* renamed from: a */
    private final AbstractC6883g<C7722t<T>> f27775a;

    /* renamed from: k.z.a.a$a */
    /* loaded from: classes2.dex */
    private static class C7734a<R> implements AbstractC6887j<C7722t<R>> {

        /* renamed from: a */
        private final AbstractC6887j<? super R> f27776a;

        /* renamed from: b */
        private boolean f27777b;

        C7734a(AbstractC6887j<? super R> abstractC6887j) {
            this.f27776a = abstractC6887j;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            if (!this.f27777b) {
                this.f27776a.mo10572a(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            C7034a.m30179p(assertionError);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            this.f27776a.mo10573b(abstractC6901b);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: d */
        public void mo10574c(C7722t<R> c7722t) {
            if (c7722t.mo26348d()) {
                this.f27776a.mo10574c(c7722t.mo26346a());
                return;
            }
            this.f27777b = true;
            C7739d c7739d = new C7739d(c7722t);
            try {
                this.f27776a.mo10572a(c7739d);
            } catch (Throwable th) {
                C6910b.m29955b(th);
                C7034a.m30179p(new C6905a(c7739d, th));
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            if (!this.f27777b) {
                this.f27776a.onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7733a(AbstractC6883g<C7722t<T>> abstractC6883g) {
        this.f27775a = abstractC6883g;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    protected void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        this.f27775a.mo24598d(new C7734a(abstractC6887j));
    }
}
