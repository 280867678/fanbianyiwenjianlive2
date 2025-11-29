package p392d.p393a.p400r.p405e.p408c;

import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p400r.p401a.EnumC6949b;

/* renamed from: d.a.r.e.c.q */
/* loaded from: classes2.dex */
public final class C7012q<T> extends AbstractC6983a<T, T> {

    /* renamed from: b */
    final long f28899b;

    /* renamed from: d.a.r.e.c.q$a */
    /* loaded from: classes2.dex */
    static final class C7013a<T> implements AbstractC6914j<T>, AbstractC6928b {

        /* renamed from: a */
        final AbstractC6914j<? super T> f28900a;

        /* renamed from: b */
        long f28901b;

        /* renamed from: c */
        AbstractC6928b f28902c;

        C7013a(AbstractC6914j<? super T> abstractC6914j, long j) {
            this.f28900a = abstractC6914j;
            this.f28901b = j;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            this.f28900a.mo216a(th);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            if (EnumC6949b.validate(this.f28902c, abstractC6928b)) {
                this.f28902c = abstractC6928b;
                this.f28900a.mo215b(this);
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            long j = this.f28901b;
            if (j != 0) {
                this.f28901b = j - 1;
            } else {
                this.f28900a.mo214c(t);
            }
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            this.f28902c.dispose();
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            this.f28900a.onComplete();
        }
    }

    public C7012q(AbstractC6912h<T> abstractC6912h, long j) {
        super(abstractC6912h);
        this.f28899b = j;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    public void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        this.f28815a.mo2376d(new C7013a(abstractC6914j, this.f28899b));
    }
}
