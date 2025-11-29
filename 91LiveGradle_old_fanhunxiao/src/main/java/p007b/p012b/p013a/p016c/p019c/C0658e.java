package p007b.p012b.p013a.p016c.p019c;

import p007b.p012b.p013a.AbstractC0705l;
import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p014a.AbstractC0606c;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.c.c.e */
public class C0658e extends C0668o {

    /* renamed from: n */
    public final /* synthetic */ C0660g f236n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0658e(C0660g gVar, AbstractC0705l lVar, AbstractC0666m mVar) {
        super(lVar, mVar);
        this.f236n = gVar;
    }

    @Override // p007b.p012b.p013a.p016c.p019c.C0668o
    /* renamed from: b */
    public void mo11353b(Exception exc) {
        super.mo11353b(exc);
        if (exc != null) {
            this.f236n.f238C.mo11373a(new AbstractC0606c.C0607a());
            this.f236n.f238C.mo11408a(new AbstractC0603a.C0604a());
            this.f236n.f238C.close();
        }
    }

    @Override // p007b.p012b.p013a.p016c.p019c.C0668o
    /* renamed from: f */
    public void mo11354f() {
        this.f236n.f244v = true;
        super.mo11354f();
        this.f266d.mo11408a((AbstractC0603a) null);
        this.f236n.f239D.f249a.mo11370c(mo11394d(), this.f236n.f246x);
        this.f236n.mo11359o();
    }
}
