package p392d.p393a.p400r.p405e.p408c;

import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6932a;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p399q.AbstractC6945e;
import p392d.p393a.p400r.p401a.EnumC6949b;

/* renamed from: d.a.r.e.c.j */
/* loaded from: classes2.dex */
public final class C6997j<T> extends AbstractC6983a<T, T> {

    /* renamed from: b */
    final AbstractC6945e<? super Throwable, ? extends T> f28857b;

    /* renamed from: d.a.r.e.c.j$a */
    /* loaded from: classes2.dex */
    static final class C6998a<T> implements AbstractC6914j<T>, AbstractC6928b {

        /* renamed from: a */
        final AbstractC6914j<? super T> f28858a;

        /* renamed from: b */
        final AbstractC6945e<? super Throwable, ? extends T> f28859b;

        /* renamed from: c */
        AbstractC6928b f28860c;

        C6998a(AbstractC6914j<? super T> abstractC6914j, AbstractC6945e<? super Throwable, ? extends T> abstractC6945e) {
            this.f28858a = abstractC6914j;
            this.f28859b = abstractC6945e;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            try {
                T apply = this.f28859b.apply(th);
                if (apply != null) {
                    this.f28858a.mo214c(apply);
                    this.f28858a.onComplete();
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                nullPointerException.initCause(th);
                this.f28858a.mo216a(nullPointerException);
            } catch (Throwable th2) {
                C6937b.m2414b(th2);
                this.f28858a.mo216a(new C6932a(th, th2));
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            if (EnumC6949b.validate(this.f28860c, abstractC6928b)) {
                this.f28860c = abstractC6928b;
                this.f28858a.mo215b(this);
            }
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            this.f28858a.mo214c(t);
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            this.f28860c.dispose();
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            this.f28858a.onComplete();
        }
    }

    public C6997j(AbstractC6912h<T> abstractC6912h, AbstractC6945e<? super Throwable, ? extends T> abstractC6945e) {
        super(abstractC6912h);
        this.f28857b = abstractC6945e;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    public void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        this.f28815a.mo2376d(new C6998a(abstractC6914j, this.f28857b));
    }
}
