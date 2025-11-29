package p397d.p398a.p405r.p410e.p413c;

import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7274a;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p404q.AbstractC7287e;
import p397d.p398a.p405r.p406a.EnumC7291b;

/* renamed from: d.a.r.e.c.j */
/* loaded from: classes2.dex */
public final class C7339j<T> extends AbstractC7325a<T, T> {

    /* renamed from: b */
    final AbstractC7287e<? super Throwable, ? extends T> f29615b;

    /* renamed from: d.a.r.e.c.j$a */
    /* loaded from: classes2.dex */
    static final class C7340a<T> implements AbstractC7256j<T>, AbstractC7270b {

        /* renamed from: a */
        final AbstractC7256j<? super T> f29616a;

        /* renamed from: b */
        final AbstractC7287e<? super Throwable, ? extends T> f29617b;

        /* renamed from: c */
        AbstractC7270b f29618c;

        C7340a(AbstractC7256j<? super T> abstractC7256j, AbstractC7287e<? super Throwable, ? extends T> abstractC7287e) {
            this.f29616a = abstractC7256j;
            this.f29617b = abstractC7287e;
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            try {
                T apply = this.f29617b.apply(th);
                if (apply != null) {
                    this.f29616a.mo246c(apply);
                    this.f29616a.onComplete();
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                nullPointerException.initCause(th);
                this.f29616a.mo248a(nullPointerException);
            } catch (Throwable th2) {
                C7279b.m2543b(th2);
                this.f29616a.mo248a(new C7274a(th, th2));
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: b */
        public void mo247b(AbstractC7270b abstractC7270b) {
            if (EnumC7291b.validate(this.f29618c, abstractC7270b)) {
                this.f29618c = abstractC7270b;
                this.f29616a.mo247b(this);
            }
        }

        @Override // p397d.p398a.AbstractC7256j
        /* renamed from: c */
        public void mo246c(T t) {
            this.f29616a.mo246c(t);
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            this.f29618c.dispose();
        }

        @Override // p397d.p398a.AbstractC7256j
        public void onComplete() {
            this.f29616a.onComplete();
        }
    }

    public C7339j(AbstractC7254h<T> abstractC7254h, AbstractC7287e<? super Throwable, ? extends T> abstractC7287e) {
        super(abstractC7254h);
        this.f29615b = abstractC7287e;
    }

    @Override // p397d.p398a.AbstractC7252g
    /* renamed from: z */
    public void mo249z(AbstractC7256j<? super T> abstractC7256j) {
        this.f29573a.mo2505d(new C7340a(abstractC7256j, this.f29615b));
    }
}
