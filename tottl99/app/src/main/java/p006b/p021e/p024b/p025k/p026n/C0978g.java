package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.p026n.C0976f;

/* renamed from: b.e.b.k.n.g */
/* loaded from: classes.dex */
public class C0978g extends C0976f {

    /* renamed from: m */
    public int f5360m;

    public C0978g(AbstractC0990p abstractC0990p) {
        super(abstractC0990p);
        this.f5352e = abstractC0990p instanceof C0983l ? C0976f.EnumC0977a.HORIZONTAL_DIMENSION : C0976f.EnumC0977a.VERTICAL_DIMENSION;
    }

    @Override // p006b.p021e.p024b.p025k.p026n.C0976f
    /* renamed from: d */
    public void mo5785d(int i) {
        if (this.f5357j) {
            return;
        }
        this.f5357j = true;
        this.f5354g = i;
        for (AbstractC0974d abstractC0974d : this.f5358k) {
            abstractC0974d.mo5767a(abstractC0974d);
        }
    }
}
