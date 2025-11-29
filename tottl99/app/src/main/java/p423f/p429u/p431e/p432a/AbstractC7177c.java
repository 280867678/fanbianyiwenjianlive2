package p423f.p429u.p431e.p432a;

import p423f.p429u.AbstractC7165a;
import p423f.p429u.AbstractC7166b;
import p423f.p429u.AbstractC7168c;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.u.e.a.c */
/* loaded from: classes2.dex */
public abstract class AbstractC7177c extends AbstractC7175a {

    /* renamed from: b */
    private transient AbstractC7165a<Object> f26316b;

    /* renamed from: c */
    private final AbstractC7168c f26317c;

    public AbstractC7177c(AbstractC7165a<Object> abstractC7165a) {
        this(abstractC7165a, abstractC7165a != null ? abstractC7165a.mo24990e() : null);
    }

    public AbstractC7177c(AbstractC7165a<Object> abstractC7165a, AbstractC7168c abstractC7168c) {
        super(abstractC7165a);
        this.f26317c = abstractC7168c;
    }

    @Override // p423f.p429u.p431e.p432a.AbstractC7175a
    /* renamed from: d */
    protected void mo24996d() {
        AbstractC7165a<?> abstractC7165a = this.f26316b;
        if (abstractC7165a != null && abstractC7165a != this) {
            AbstractC7168c.AbstractC7169a mo24993c = mo24990e().mo24993c(AbstractC7166b.f26312a);
            C7234l.m30615c(mo24993c);
            ((AbstractC7166b) mo24993c).mo24991a(abstractC7165a);
        }
        this.f26316b = C7176b.f26315a;
    }

    @Override // p423f.p429u.AbstractC7165a
    /* renamed from: e */
    public AbstractC7168c mo24990e() {
        AbstractC7168c abstractC7168c = this.f26317c;
        C7234l.m30615c(abstractC7168c);
        return abstractC7168c;
    }

    /* renamed from: f */
    public final AbstractC7165a<Object> mo24999f() {
        AbstractC7165a<Object> abstractC7165a = this.f26316b;
        if (abstractC7165a == null) {
            AbstractC7166b abstractC7166b = (AbstractC7166b) mo24990e().mo24993c(AbstractC7166b.f26312a);
            if (abstractC7166b == null || (abstractC7165a = abstractC7166b.mo24992b(this)) == null) {
                abstractC7165a = this;
            }
            this.f26316b = abstractC7165a;
        }
        return abstractC7165a;
    }
}
