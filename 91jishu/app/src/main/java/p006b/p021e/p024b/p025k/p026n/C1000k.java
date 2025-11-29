package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.C0968a;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.p026n.C0994f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.b.k.n.k */
/* loaded from: classes.dex */
public class C1000k extends AbstractC1008p {
    public C1000k(C0974e c0974e) {
        super(c0974e);
    }

    /* renamed from: q */
    private void m22060q(C0994f c0994f) {
        this.f5403h.f5364k.add(c0994f);
        c0994f.f5365l.add(this.f5403h);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p, p006b.p021e.p024b.p025k.p026n.AbstractC0992d
    /* renamed from: a */
    public void mo22042a(AbstractC0992d abstractC0992d) {
        C0968a c0968a = (C0968a) this.f5397b;
        int m22368i1 = c0968a.m22368i1();
        int i = 0;
        int i2 = -1;
        for (C0994f c0994f : this.f5403h.f5365l) {
            int i3 = c0994f.f5360g;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (m22368i1 == 0 || m22368i1 == 2) {
            this.f5403h.mo22075d(i2 + c0968a.m22367j1());
        } else {
            this.f5403h.mo22075d(i + c0968a.m22367j1());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: d */
    public void mo22039d() {
        AbstractC1008p abstractC1008p;
        C0974e c0974e = this.f5397b;
        if (c0974e instanceof C0968a) {
            this.f5403h.f5355b = true;
            C0968a c0968a = (C0968a) c0974e;
            int m22368i1 = c0968a.m22368i1();
            boolean m22369h1 = c0968a.m22369h1();
            int i = 0;
            if (m22368i1 == 0) {
                this.f5403h.f5358e = C0994f.EnumC0995a.LEFT;
                while (i < c0968a.f5311O0) {
                    C0974e c0974e2 = c0968a.f5310N0[i];
                    if (m22369h1 || c0974e2.m22297T() != 8) {
                        C0994f c0994f = c0974e2.f5186f.f5403h;
                        c0994f.f5364k.add(this.f5403h);
                        this.f5403h.f5365l.add(c0994f);
                    }
                    i++;
                }
            } else if (m22368i1 != 1) {
                if (m22368i1 == 2) {
                    this.f5403h.f5358e = C0994f.EnumC0995a.TOP;
                    while (i < c0968a.f5311O0) {
                        C0974e c0974e3 = c0968a.f5310N0[i];
                        if (m22369h1 || c0974e3.m22297T() != 8) {
                            C0994f c0994f2 = c0974e3.f5188g.f5403h;
                            c0994f2.f5364k.add(this.f5403h);
                            this.f5403h.f5365l.add(c0994f2);
                        }
                        i++;
                    }
                } else if (m22368i1 != 3) {
                    return;
                } else {
                    this.f5403h.f5358e = C0994f.EnumC0995a.BOTTOM;
                    while (i < c0968a.f5311O0) {
                        C0974e c0974e4 = c0968a.f5310N0[i];
                        if (m22369h1 || c0974e4.m22297T() != 8) {
                            C0994f c0994f3 = c0974e4.f5188g.f5404i;
                            c0994f3.f5364k.add(this.f5403h);
                            this.f5403h.f5365l.add(c0994f3);
                        }
                        i++;
                    }
                }
                m22060q(this.f5397b.f5188g.f5403h);
                abstractC1008p = this.f5397b.f5188g;
                m22060q(abstractC1008p.f5404i);
            } else {
                this.f5403h.f5358e = C0994f.EnumC0995a.RIGHT;
                while (i < c0968a.f5311O0) {
                    C0974e c0974e5 = c0968a.f5310N0[i];
                    if (m22369h1 || c0974e5.m22297T() != 8) {
                        C0994f c0994f4 = c0974e5.f5186f.f5404i;
                        c0994f4.f5364k.add(this.f5403h);
                        this.f5403h.f5365l.add(c0994f4);
                    }
                    i++;
                }
            }
            m22060q(this.f5397b.f5186f.f5403h);
            abstractC1008p = this.f5397b.f5186f;
            m22060q(abstractC1008p.f5404i);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: e */
    public void mo22038e() {
        C0974e c0974e = this.f5397b;
        if (c0974e instanceof C0968a) {
            int m22368i1 = ((C0968a) c0974e).m22368i1();
            if (m22368i1 == 0 || m22368i1 == 1) {
                this.f5397b.m22284Z0(this.f5403h.f5360g);
            } else {
                this.f5397b.m22282a1(this.f5403h.f5360g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: f */
    public void mo22037f() {
        this.f5398c = null;
        this.f5403h.m22076c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1008p
    /* renamed from: m */
    public boolean mo22030m() {
        return false;
    }
}
