package p472k.p476z.p477a;

import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6905a;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p414t.C7034a;
import p472k.C7722t;

/* renamed from: k.z.a.f */
/* loaded from: classes2.dex */
final class C7741f<T> extends AbstractC6883g<C7740e<T>> {

    /* renamed from: a */
    private final AbstractC6883g<C7722t<T>> f27788a;

    /* renamed from: k.z.a.f$a */
    /* loaded from: classes2.dex */
    private static class C7742a<R> implements AbstractC6887j<C7722t<R>> {

        /* renamed from: a */
        private final AbstractC6887j<? super C7740e<R>> f27789a;

        C7742a(AbstractC6887j<? super C7740e<R>> abstractC6887j) {
            this.f27789a = abstractC6887j;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            try {
                this.f27789a.mo10574c(C7740e.m32639a(th));
                this.f27789a.onComplete();
            } catch (Throwable th2) {
                try {
                    this.f27789a.mo10572a(th2);
                } catch (Throwable th3) {
                    C6910b.m29955b(th3);
                    C7034a.m30179p(new C6905a(th2, th3));
                }
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            this.f27789a.mo10573b(abstractC6901b);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: d */
        public void mo10574c(C7722t<R> c7722t) {
            this.f27789a.mo10574c(C7740e.m32640b(c7722t));
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            this.f27789a.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7741f(AbstractC6883g<C7722t<T>> abstractC6883g) {
        this.f27788a = abstractC6883g;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    protected void mo24613z(AbstractC6887j<? super C7740e<T>> abstractC6887j) {
        this.f27788a.mo24598d(new C7742a(abstractC6887j));
    }
}
