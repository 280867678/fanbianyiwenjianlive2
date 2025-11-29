package p421f.p427u.p429e.p430a;

import p421f.p427u.AbstractC7192a;
import p421f.p427u.AbstractC7193b;
import p421f.p427u.AbstractC7195c;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.u.e.a.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7204c extends AbstractC7202a {

    /* renamed from: b */
    private transient AbstractC7192a<Object> f29165b;

    /* renamed from: c */
    private final AbstractC7195c f29166c;

    public AbstractC7204c(AbstractC7192a<Object> abstractC7192a) {
        this(abstractC7192a, abstractC7192a != null ? abstractC7192a.mo1910e() : null);
    }

    public AbstractC7204c(AbstractC7192a<Object> abstractC7192a, AbstractC7195c abstractC7195c) {
        super(abstractC7192a);
        this.f29166c = abstractC7195c;
    }

    @Override // p421f.p427u.p429e.p430a.AbstractC7202a
    /* renamed from: d */
    protected void mo1911d() {
        AbstractC7192a<?> abstractC7192a = this.f29165b;
        if (abstractC7192a != null && abstractC7192a != this) {
            AbstractC7195c.AbstractC7196a m1918c = mo1910e().m1918c(AbstractC7193b.f29161a);
            C7261l.m1865c(m1918c);
            ((AbstractC7193b) m1918c).m1920a(abstractC7192a);
        }
        this.f29165b = C7203b.f29164a;
    }

    @Override // p421f.p427u.AbstractC7192a
    /* renamed from: e */
    public AbstractC7195c mo1910e() {
        AbstractC7195c abstractC7195c = this.f29166c;
        C7261l.m1865c(abstractC7195c);
        return abstractC7195c;
    }

    /* renamed from: f */
    public final AbstractC7192a<Object> m1909f() {
        AbstractC7192a<Object> abstractC7192a = this.f29165b;
        if (abstractC7192a == null) {
            AbstractC7193b abstractC7193b = (AbstractC7193b) mo1910e().m1918c(AbstractC7193b.f29161a);
            if (abstractC7193b == null || (abstractC7192a = abstractC7193b.m1919b(this)) == null) {
                abstractC7192a = this;
            }
            this.f29165b = abstractC7192a;
        }
        return abstractC7192a;
    }
}
