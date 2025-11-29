package p007b.p012b.p013a.p016c.p017a;

import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.C0718w;
import p007b.p012b.p013a.p014a.AbstractC0606c;
import p007b.p012b.p013a.p016c.C0642b;
import p007b.p012b.p013a.p016c.p017a.C0632f;

/* renamed from: b.b.a.c.a.e */
class C0631e implements C0718w.AbstractC0719a {

    /* renamed from: a */
    public final /* synthetic */ C0642b f194a;

    /* renamed from: b */
    public final /* synthetic */ C0632f f195b;

    public C0631e(C0632f fVar, C0642b bVar) {
        this.f195b = fVar;
        this.f194a = bVar;
    }

    @Override // p007b.p012b.p013a.C0718w.AbstractC0719a
    /* renamed from: a */
    public void mo11316a(String str) {
        if (!"\r".equals(str)) {
            this.f194a.mo11328a(str);
            return;
        }
        this.f195b.mo11321n();
        C0632f fVar = this.f195b;
        fVar.f196k = null;
        fVar.mo11373a((AbstractC0606c) null);
        C0634g gVar = new C0634g(this.f194a);
        C0632f.AbstractC0633a aVar = this.f195b.f200p;
        if (aVar != null) {
            aVar.mo11323a(gVar);
        }
        if (this.f195b.mo11377g() == null) {
            C0632f fVar2 = this.f195b;
            fVar2.f199n = gVar;
            fVar2.f198m = new C0707n();
            this.f195b.mo11373a(new C0630d(this));
        }
    }
}
