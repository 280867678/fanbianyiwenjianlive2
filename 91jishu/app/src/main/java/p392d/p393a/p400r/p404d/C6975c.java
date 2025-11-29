package p392d.p393a.p400r.p404d;

import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p399q.AbstractC6941a;
import p392d.p393a.p399q.AbstractC6944d;
import p392d.p393a.p400r.p401a.EnumC6949b;
import p392d.p393a.p400r.p401a.EnumC6950c;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.d.c */
/* loaded from: classes2.dex */
public final class C6975c<T> implements AbstractC6914j<T>, AbstractC6928b {

    /* renamed from: a */
    final AbstractC6914j<? super T> f28803a;

    /* renamed from: b */
    final AbstractC6944d<? super AbstractC6928b> f28804b;

    /* renamed from: c */
    final AbstractC6941a f28805c;

    /* renamed from: d */
    AbstractC6928b f28806d;

    public C6975c(AbstractC6914j<? super T> abstractC6914j, AbstractC6944d<? super AbstractC6928b> abstractC6944d, AbstractC6941a abstractC6941a) {
        this.f28803a = abstractC6914j;
        this.f28804b = abstractC6944d;
        this.f28805c = abstractC6941a;
    }

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: a */
    public void mo216a(Throwable th) {
        AbstractC6928b abstractC6928b = this.f28806d;
        EnumC6949b enumC6949b = EnumC6949b.DISPOSED;
        if (abstractC6928b == enumC6949b) {
            C7061a.m2274p(th);
            return;
        }
        this.f28806d = enumC6949b;
        this.f28803a.mo216a(th);
    }

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: b */
    public void mo215b(AbstractC6928b abstractC6928b) {
        try {
            this.f28804b.mo2364a(abstractC6928b);
            if (!EnumC6949b.validate(this.f28806d, abstractC6928b)) {
                return;
            }
            this.f28806d = abstractC6928b;
            this.f28803a.mo215b(this);
        } catch (Throwable th) {
            C6937b.m2414b(th);
            abstractC6928b.dispose();
            this.f28806d = EnumC6949b.DISPOSED;
            EnumC6950c.error(th, this.f28803a);
        }
    }

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: c */
    public void mo214c(T t) {
        this.f28803a.mo214c(t);
    }

    @Override // p392d.p393a.p397o.AbstractC6928b
    public void dispose() {
        AbstractC6928b abstractC6928b = this.f28806d;
        EnumC6949b enumC6949b = EnumC6949b.DISPOSED;
        if (abstractC6928b != enumC6949b) {
            this.f28806d = enumC6949b;
            try {
                this.f28805c.run();
            } catch (Throwable th) {
                C6937b.m2414b(th);
                C7061a.m2274p(th);
            }
            abstractC6928b.dispose();
        }
    }

    @Override // p392d.p393a.AbstractC6914j
    public void onComplete() {
        AbstractC6928b abstractC6928b = this.f28806d;
        EnumC6949b enumC6949b = EnumC6949b.DISPOSED;
        if (abstractC6928b != enumC6949b) {
            this.f28806d = enumC6949b;
            this.f28803a.onComplete();
        }
    }
}
