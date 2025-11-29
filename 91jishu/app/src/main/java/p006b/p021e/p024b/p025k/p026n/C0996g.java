package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.p026n.C0994f;

/* renamed from: b.e.b.k.n.g */
/* loaded from: classes.dex */
public class C0996g extends C0994f {

    /* renamed from: m */
    public int f5366m;

    public C0996g(AbstractC1008p abstractC1008p) {
        super(abstractC1008p);
        this.f5358e = abstractC1008p instanceof C1001l ? C0994f.EnumC0995a.HORIZONTAL_DIMENSION : C0994f.EnumC0995a.VERTICAL_DIMENSION;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.C0994f
    /* renamed from: d */
    public void mo22075d(int i) {
        if (this.f5363j) {
            return;
        }
        this.f5363j = true;
        this.f5360g = i;
        for (AbstractC0992d abstractC0992d : this.f5364k) {
            abstractC0992d.mo22042a(abstractC0992d);
        }
    }
}
