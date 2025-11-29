package p007b.p012b.p013a.p016c.p019c;

import p007b.p012b.p013a.AbstractC0704k;
import p007b.p012b.p013a.AbstractC0705l;
import p007b.p012b.p013a.p014a.AbstractC0608d;

/* access modifiers changed from: package-private */
/* renamed from: b.b.a.c.c.h */
public class C0661h implements AbstractC0608d {

    /* renamed from: a */
    public final /* synthetic */ C0662i f249a;

    public C0661h(C0662i iVar) {
        this.f249a = iVar;
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0608d
    /* renamed from: a */
    public void mo11273a(AbstractC0704k kVar) {
        this.f249a.f251g.add(kVar);
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0608d
    /* renamed from: a */
    public void mo11274a(AbstractC0705l lVar) {
        new C0660g(this, lVar).mo11374b(lVar);
        lVar.mo11375d();
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0603a
    /* renamed from: a */
    public void mo11271a(Exception exc) {
        C0662i.m216a(this.f249a, exc);
    }
}
