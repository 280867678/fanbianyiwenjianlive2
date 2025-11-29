package p006b.p021e.p024b.p025k.p026n;

import p006b.p021e.p024b.p025k.C0976a;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.p026n.C1002f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.e.b.k.n.k */
/* loaded from: classes.dex */
public class C1008k extends AbstractC1016p {
    public C1008k(C0982e c0982e) {
        super(c0982e);
    }

    /* renamed from: q */
    private void m23105q(C1002f c1002f) {
        this.f5388h.f5349k.add(c1002f);
        c1002f.f5350l.add(this.f5388h);
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p, p006b.p021e.p024b.p025k.p026n.AbstractC1000d
    /* renamed from: a */
    public void mo23087a(AbstractC1000d abstractC1000d) {
        C0976a c0976a = (C0976a) this.f5382b;
        int m23413i1 = c0976a.m23413i1();
        int i = 0;
        int i2 = -1;
        for (C1002f c1002f : this.f5388h.f5350l) {
            int i3 = c1002f.f5345g;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (m23413i1 == 0 || m23413i1 == 2) {
            this.f5388h.mo23120d(i2 + c0976a.m23412j1());
        } else {
            this.f5388h.mo23120d(i + c0976a.m23412j1());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: d */
    public void mo23084d() {
        AbstractC1016p abstractC1016p;
        C0982e c0982e = this.f5382b;
        if (c0982e instanceof C0976a) {
            this.f5388h.f5340b = true;
            C0976a c0976a = (C0976a) c0982e;
            int m23413i1 = c0976a.m23413i1();
            boolean m23414h1 = c0976a.m23414h1();
            int i = 0;
            if (m23413i1 == 0) {
                this.f5388h.f5343e = C1002f.EnumC1003a.LEFT;
                while (i < c0976a.f5296O0) {
                    C0982e c0982e2 = c0976a.f5295N0[i];
                    if (m23414h1 || c0982e2.m23342T() != 8) {
                        C1002f c1002f = c0982e2.f5171f.f5388h;
                        c1002f.f5349k.add(this.f5388h);
                        this.f5388h.f5350l.add(c1002f);
                    }
                    i++;
                }
            } else if (m23413i1 != 1) {
                if (m23413i1 == 2) {
                    this.f5388h.f5343e = C1002f.EnumC1003a.TOP;
                    while (i < c0976a.f5296O0) {
                        C0982e c0982e3 = c0976a.f5295N0[i];
                        if (m23414h1 || c0982e3.m23342T() != 8) {
                            C1002f c1002f2 = c0982e3.f5173g.f5388h;
                            c1002f2.f5349k.add(this.f5388h);
                            this.f5388h.f5350l.add(c1002f2);
                        }
                        i++;
                    }
                } else if (m23413i1 != 3) {
                    return;
                } else {
                    this.f5388h.f5343e = C1002f.EnumC1003a.BOTTOM;
                    while (i < c0976a.f5296O0) {
                        C0982e c0982e4 = c0976a.f5295N0[i];
                        if (m23414h1 || c0982e4.m23342T() != 8) {
                            C1002f c1002f3 = c0982e4.f5173g.f5389i;
                            c1002f3.f5349k.add(this.f5388h);
                            this.f5388h.f5350l.add(c1002f3);
                        }
                        i++;
                    }
                }
                m23105q(this.f5382b.f5173g.f5388h);
                abstractC1016p = this.f5382b.f5173g;
                m23105q(abstractC1016p.f5389i);
            } else {
                this.f5388h.f5343e = C1002f.EnumC1003a.RIGHT;
                while (i < c0976a.f5296O0) {
                    C0982e c0982e5 = c0976a.f5295N0[i];
                    if (m23414h1 || c0982e5.m23342T() != 8) {
                        C1002f c1002f4 = c0982e5.f5171f.f5389i;
                        c1002f4.f5349k.add(this.f5388h);
                        this.f5388h.f5350l.add(c1002f4);
                    }
                    i++;
                }
            }
            m23105q(this.f5382b.f5171f.f5388h);
            abstractC1016p = this.f5382b.f5171f;
            m23105q(abstractC1016p.f5389i);
        }
    }

    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: e */
    public void mo23083e() {
        C0982e c0982e = this.f5382b;
        if (c0982e instanceof C0976a) {
            int m23413i1 = ((C0976a) c0982e).m23413i1();
            if (m23413i1 == 0 || m23413i1 == 1) {
                this.f5382b.m23329Z0(this.f5388h.f5345g);
            } else {
                this.f5382b.m23327a1(this.f5388h.f5345g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: f */
    public void mo23082f() {
        this.f5383c = null;
        this.f5388h.m23121c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p006b.p021e.p024b.p025k.p026n.AbstractC1016p
    /* renamed from: m */
    public boolean mo23075m() {
        return false;
    }
}
