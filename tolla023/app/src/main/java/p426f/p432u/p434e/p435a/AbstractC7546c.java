package p426f.p432u.p434e.p435a;

import p426f.p432u.AbstractC7534a;
import p426f.p432u.AbstractC7535b;
import p426f.p432u.AbstractC7537c;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.u.e.a.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7546c extends AbstractC7544a {

    /* renamed from: b */
    private transient AbstractC7534a<Object> f29923b;

    /* renamed from: c */
    private final AbstractC7537c f29924c;

    public AbstractC7546c(AbstractC7534a<Object> abstractC7534a) {
        this(abstractC7534a, abstractC7534a != null ? abstractC7534a.mo2027e() : null);
    }

    public AbstractC7546c(AbstractC7534a<Object> abstractC7534a, AbstractC7537c abstractC7537c) {
        super(abstractC7534a);
        this.f29924c = abstractC7537c;
    }

    @Override // p426f.p432u.p434e.p435a.AbstractC7544a
    /* renamed from: d */
    protected void mo2028d() {
        AbstractC7534a<?> abstractC7534a = this.f29923b;
        if (abstractC7534a != null && abstractC7534a != this) {
            AbstractC7537c.AbstractC7538a m2035c = mo2027e().m2035c(AbstractC7535b.f29919a);
            C7603l.m1982c(m2035c);
            ((AbstractC7535b) m2035c).m2037a(abstractC7534a);
        }
        this.f29923b = C7545b.f29922a;
    }

    @Override // p426f.p432u.AbstractC7534a
    /* renamed from: e */
    public AbstractC7537c mo2027e() {
        AbstractC7537c abstractC7537c = this.f29924c;
        C7603l.m1982c(abstractC7537c);
        return abstractC7537c;
    }

    /* renamed from: f */
    public final AbstractC7534a<Object> m2026f() {
        AbstractC7534a<Object> abstractC7534a = this.f29923b;
        if (abstractC7534a == null) {
            AbstractC7535b abstractC7535b = (AbstractC7535b) mo2027e().m2035c(AbstractC7535b.f29919a);
            if (abstractC7535b == null || (abstractC7534a = abstractC7535b.m2036b(this)) == null) {
                abstractC7534a = this;
            }
            this.f29923b = abstractC7534a;
        }
        return abstractC7534a;
    }
}
