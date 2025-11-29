package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.p026n.C1002f;

/* renamed from: b.e.b.k.n.g */
/* loaded from: classes.dex */
public class C1004g extends C1002f {

    /* renamed from: m */
    public int f5351m;

    public C1004g(AbstractC1016p abstractC1016p) {
        super(abstractC1016p);
        this.f5343e = abstractC1016p instanceof C1009l ? C1002f.EnumC1003a.HORIZONTAL_DIMENSION : C1002f.EnumC1003a.VERTICAL_DIMENSION;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.C1002f
    /* renamed from: d */
    public void mo23120d(int i) {
        if (this.f5348j) {
            return;
        }
        this.f5348j = true;
        this.f5345g = i;
        for (AbstractC1000d abstractC1000d : this.f5349k) {
            abstractC1000d.mo23087a(abstractC1000d);
        }
    }
}
