package p393d.p394a.p401r.p406e.p409c;

import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p401r.p402a.EnumC6922b;

/* renamed from: d.a.r.e.c.q */
/* loaded from: classes2.dex */
public final class C6985q<T> extends AbstractC6956a<T, T> {

    /* renamed from: b */
    final long f26050b;

    /* renamed from: d.a.r.e.c.q$a */
    /* loaded from: classes2.dex */
    static final class C6986a<T> implements AbstractC6887j<T>, AbstractC6901b {

        /* renamed from: a */
        final AbstractC6887j<? super T> f26051a;

        /* renamed from: b */
        long f26052b;

        /* renamed from: c */
        AbstractC6901b f26053c;

        C6986a(AbstractC6887j<? super T> abstractC6887j, long j) {
            this.f26051a = abstractC6887j;
            this.f26052b = j;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            this.f26051a.mo10572a(th);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            if (EnumC6922b.validate(this.f26053c, abstractC6901b)) {
                this.f26053c = abstractC6901b;
                this.f26051a.mo10573b(this);
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            long j = this.f26052b;
            if (j != 0) {
                this.f26052b = j - 1;
            } else {
                this.f26051a.mo10574c(t);
            }
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            this.f26053c.dispose();
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            this.f26051a.onComplete();
        }
    }

    public C6985q(AbstractC6885h<T> abstractC6885h, long j) {
        super(abstractC6885h);
        this.f26050b = j;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    public void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        this.f25966a.mo24598d(new C6986a(abstractC6887j, this.f26050b));
    }
}
