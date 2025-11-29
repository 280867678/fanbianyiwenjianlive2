package p397d.p398a.p405r.p409d;

import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p404q.AbstractC7283a;
import p397d.p398a.p404q.AbstractC7286d;
import p397d.p398a.p405r.p406a.EnumC7291b;
import p397d.p398a.p405r.p406a.EnumC7292c;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.d.c */
/* loaded from: classes2.dex */
public final class C7317c<T> implements AbstractC7256j<T>, AbstractC7270b {

    /* renamed from: a */
    final AbstractC7256j<? super T> f29561a;

    /* renamed from: b */
    final AbstractC7286d<? super AbstractC7270b> f29562b;

    /* renamed from: c */
    final AbstractC7283a f29563c;

    /* renamed from: d */
    AbstractC7270b f29564d;

    public C7317c(AbstractC7256j<? super T> abstractC7256j, AbstractC7286d<? super AbstractC7270b> abstractC7286d, AbstractC7283a abstractC7283a) {
        this.f29561a = abstractC7256j;
        this.f29562b = abstractC7286d;
        this.f29563c = abstractC7283a;
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: a */
    public void mo248a(Throwable th) {
        AbstractC7270b abstractC7270b = this.f29564d;
        EnumC7291b enumC7291b = EnumC7291b.DISPOSED;
        if (abstractC7270b == enumC7291b) {
            C7403a.m2403p(th);
            return;
        }
        this.f29564d = enumC7291b;
        this.f29561a.mo248a(th);
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: b */
    public void mo247b(AbstractC7270b abstractC7270b) {
        try {
            this.f29562b.mo2493a(abstractC7270b);
            if (!EnumC7291b.validate(this.f29564d, abstractC7270b)) {
                return;
            }
            this.f29564d = abstractC7270b;
            this.f29561a.mo247b(this);
        } catch (Throwable th) {
            C7279b.m2543b(th);
            abstractC7270b.dispose();
            this.f29564d = EnumC7291b.DISPOSED;
            EnumC7292c.error(th, this.f29561a);
        }
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: c */
    public void mo246c(T t) {
        this.f29561a.mo246c(t);
    }

    @Override // p397d.p398a.p402o.AbstractC7270b
    public void dispose() {
        AbstractC7270b abstractC7270b = this.f29564d;
        EnumC7291b enumC7291b = EnumC7291b.DISPOSED;
        if (abstractC7270b != enumC7291b) {
            this.f29564d = enumC7291b;
            try {
                this.f29563c.run();
            } catch (Throwable th) {
                C7279b.m2543b(th);
                C7403a.m2403p(th);
            }
            abstractC7270b.dispose();
        }
    }

    @Override // p397d.p398a.AbstractC7256j
    public void onComplete() {
        AbstractC7270b abstractC7270b = this.f29564d;
        EnumC7291b enumC7291b = EnumC7291b.DISPOSED;
        if (abstractC7270b != enumC7291b) {
            this.f29564d = enumC7291b;
            this.f29561a.onComplete();
        }
    }
}
