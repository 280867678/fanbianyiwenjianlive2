package p393d.p394a.p401r.p406e.p409c;

import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p401r.p402a.EnumC6922b;
import p393d.p394a.p401r.p402a.EnumC6923c;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.e.c.s */
/* loaded from: classes2.dex */
public final class C6990s<T> extends AbstractC6956a<T, T> {

    /* renamed from: b */
    final long f26059b;

    /* renamed from: d.a.r.e.c.s$a */
    /* loaded from: classes2.dex */
    static final class C6991a<T> implements AbstractC6887j<T>, AbstractC6901b {

        /* renamed from: a */
        final AbstractC6887j<? super T> f26060a;

        /* renamed from: b */
        boolean f26061b;

        /* renamed from: c */
        AbstractC6901b f26062c;

        /* renamed from: d */
        long f26063d;

        C6991a(AbstractC6887j<? super T> abstractC6887j, long j) {
            this.f26060a = abstractC6887j;
            this.f26063d = j;
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            if (this.f26061b) {
                C7034a.m30179p(th);
                return;
            }
            this.f26061b = true;
            this.f26062c.dispose();
            this.f26060a.mo10572a(th);
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: b */
        public void mo10573b(AbstractC6901b abstractC6901b) {
            if (EnumC6922b.validate(this.f26062c, abstractC6901b)) {
                this.f26062c = abstractC6901b;
                if (this.f26063d != 0) {
                    this.f26060a.mo10573b(this);
                    return;
                }
                this.f26061b = true;
                abstractC6901b.dispose();
                EnumC6923c.complete(this.f26060a);
            }
        }

        @Override // p393d.p394a.AbstractC6887j
        /* renamed from: c */
        public void mo10574c(T t) {
            if (!this.f26061b) {
                long j = this.f26063d;
                long j2 = j - 1;
                this.f26063d = j2;
                if (j <= 0) {
                    return;
                }
                boolean z = j2 == 0;
                this.f26060a.mo10574c(t);
                if (!z) {
                    return;
                }
                onComplete();
            }
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            this.f26062c.dispose();
        }

        @Override // p393d.p394a.AbstractC6887j
        public void onComplete() {
            if (!this.f26061b) {
                this.f26061b = true;
                this.f26062c.dispose();
                this.f26060a.onComplete();
            }
        }
    }

    public C6990s(AbstractC6885h<T> abstractC6885h, long j) {
        super(abstractC6885h);
        this.f26059b = j;
    }

    @Override // p393d.p394a.AbstractC6883g
    /* renamed from: z */
    protected void mo24613z(AbstractC6887j<? super T> abstractC6887j) {
        this.f25966a.mo24598d(new C6991a(abstractC6887j, this.f26059b));
    }
}
