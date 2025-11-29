package p393d.p394a.p401r.p405d;

import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p400q.AbstractC6914a;
import p393d.p394a.p400q.AbstractC6917d;
import p393d.p394a.p401r.p402a.EnumC6922b;
import p393d.p394a.p401r.p402a.EnumC6923c;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.d.c */
/* loaded from: classes2.dex */
public final class C6948c<T> implements AbstractC6887j<T>, AbstractC6901b {

    /* renamed from: a */
    final AbstractC6887j<? super T> f25954a;

    /* renamed from: b */
    final AbstractC6917d<? super AbstractC6901b> f25955b;

    /* renamed from: c */
    final AbstractC6914a f25956c;

    /* renamed from: d */
    AbstractC6901b f25957d;

    public C6948c(AbstractC6887j<? super T> abstractC6887j, AbstractC6917d<? super AbstractC6901b> abstractC6917d, AbstractC6914a abstractC6914a) {
        this.f25954a = abstractC6887j;
        this.f25955b = abstractC6917d;
        this.f25956c = abstractC6914a;
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: a */
    public void mo10572a(Throwable th) {
        AbstractC6901b abstractC6901b = this.f25957d;
        EnumC6922b enumC6922b = EnumC6922b.DISPOSED;
        if (abstractC6901b == enumC6922b) {
            C7034a.m30179p(th);
            return;
        }
        this.f25957d = enumC6922b;
        this.f25954a.mo10572a(th);
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: b */
    public void mo10573b(AbstractC6901b abstractC6901b) {
        try {
            this.f25955b.mo6760a(abstractC6901b);
            if (!EnumC6922b.validate(this.f25957d, abstractC6901b)) {
                return;
            }
            this.f25957d = abstractC6901b;
            this.f25954a.mo10573b(this);
        } catch (Throwable th) {
            C6910b.m29955b(th);
            abstractC6901b.dispose();
            this.f25957d = EnumC6922b.DISPOSED;
            EnumC6923c.error(th, this.f25954a);
        }
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: c */
    public void mo10574c(T t) {
        this.f25954a.mo10574c(t);
    }

    @Override // p393d.p394a.p398o.AbstractC6901b
    public void dispose() {
        AbstractC6901b abstractC6901b = this.f25957d;
        EnumC6922b enumC6922b = EnumC6922b.DISPOSED;
        if (abstractC6901b != enumC6922b) {
            this.f25957d = enumC6922b;
            try {
                this.f25956c.run();
            } catch (Throwable th) {
                C6910b.m29955b(th);
                C7034a.m30179p(th);
            }
            abstractC6901b.dispose();
        }
    }

    @Override // p393d.p394a.AbstractC6887j
    public void onComplete() {
        AbstractC6901b abstractC6901b = this.f25957d;
        EnumC6922b enumC6922b = EnumC6922b.DISPOSED;
        if (abstractC6901b != enumC6922b) {
            this.f25957d = enumC6922b;
            this.f25954a.onComplete();
        }
    }
}
