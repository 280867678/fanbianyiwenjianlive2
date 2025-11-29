package p392d.p393a.p400r.p405e.p408c;

import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p400r.p401a.EnumC6949b;
import p392d.p393a.p400r.p401a.EnumC6950c;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.e.c.s */
/* loaded from: classes2.dex */
public final class C7017s<T> extends AbstractC6983a<T, T> {

    /* renamed from: b */
    final long f28908b;

    /* renamed from: d.a.r.e.c.s$a */
    /* loaded from: classes2.dex */
    static final class C7018a<T> implements AbstractC6914j<T>, AbstractC6928b {

        /* renamed from: a */
        final AbstractC6914j<? super T> f28909a;

        /* renamed from: b */
        boolean f28910b;

        /* renamed from: c */
        AbstractC6928b f28911c;

        /* renamed from: d */
        long f28912d;

        C7018a(AbstractC6914j<? super T> abstractC6914j, long j) {
            this.f28909a = abstractC6914j;
            this.f28912d = j;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            if (this.f28910b) {
                C7061a.m2274p(th);
                return;
            }
            this.f28910b = true;
            this.f28911c.dispose();
            this.f28909a.mo216a(th);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            if (EnumC6949b.validate(this.f28911c, abstractC6928b)) {
                this.f28911c = abstractC6928b;
                if (this.f28912d != 0) {
                    this.f28909a.mo215b(this);
                    return;
                }
                this.f28910b = true;
                abstractC6928b.dispose();
                EnumC6950c.complete(this.f28909a);
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            if (!this.f28910b) {
                long j = this.f28912d;
                long j2 = j - 1;
                this.f28912d = j2;
                if (j <= 0) {
                    return;
                }
                boolean z = j2 == 0;
                this.f28909a.mo214c(t);
                if (!z) {
                    return;
                }
                onComplete();
            }
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            this.f28911c.dispose();
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            if (!this.f28910b) {
                this.f28910b = true;
                this.f28911c.dispose();
                this.f28909a.onComplete();
            }
        }
    }

    public C7017s(AbstractC6912h<T> abstractC6912h, long j) {
        super(abstractC6912h);
        this.f28908b = j;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    protected void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        this.f28815a.mo2376d(new C7018a(abstractC6914j, this.f28908b));
    }
}
